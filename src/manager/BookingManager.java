package manager;

import model.Booking;
import model.Customer;
import model.Room;
import persistence.RoomNotAvailableException;
import persistence.BookingDataHandler;
import strategy.BillingStrategy;

import java.io.IOException;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * Manages all booking operations in the hotel reservation system.
 * Thread-safe implementation with synchronized methods.
 * Uses Java Streams for report generation.
 * 
 * @author Hotel Reservation System
 * @version 1.0
 */
public class BookingManager {
    
    private Map<Integer, Booking> bookings;
    private AtomicInteger bookingIdCounter;
    private BookingDataHandler dataHandler;
    private BillingStrategy billingStrategy;
    
    /**
     * Default constructor
     */
    public BookingManager() {
        this.bookings = new ConcurrentHashMap<>();
        this.bookingIdCounter = new AtomicInteger(1);
        this.dataHandler = new BookingDataHandler();
        loadBookingsFromFile();
    }
    
    /**
     * Constructor with custom billing strategy
     * 
     * @param billingStrategy billing strategy to use
     */
    public BookingManager(BillingStrategy billingStrategy) {
        this.bookings = new ConcurrentHashMap<>();
        this.bookingIdCounter = new AtomicInteger(1);
        this.dataHandler = new BookingDataHandler();
        this.billingStrategy = billingStrategy;
        loadBookingsFromFile();
    }
    
    /**
     * Book a room for a customer (Thread-safe)
     * 
     * @param customer customer making the booking
     * @param room room to be booked
     * @param checkInDate check-in date
     * @param checkOutDate check-out date
     * @return the created Booking object
     * @throws RoomNotAvailableException if room is not available
     */
    public synchronized Booking bookRoom(Customer customer, Room room, 
                                        LocalDate checkInDate, LocalDate checkOutDate) 
            throws RoomNotAvailableException {
        
        // Validation
        if (customer == null || room == null || checkInDate == null || checkOutDate == null) {
            throw new IllegalArgumentException("Customer, room, and dates cannot be null");
        }
        
        if (!room.isAvailable()) {
            throw new RoomNotAvailableException(room.getRoomId());
        }
        
        if (checkOutDate.isBefore(checkInDate) || checkOutDate.isEqual(checkInDate)) {
            throw new IllegalArgumentException("Check-out date must be after check-in date");
        }
        
        if (checkInDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Check-in date cannot be in the past");
        }
        
        // Calculate billing amount
        double totalAmount = 0.0;
        if (billingStrategy != null) {
            totalAmount = billingStrategy.calculateBill(room, checkInDate, checkOutDate);
        } else {
            // Default calculation if no strategy set
            long nights = java.time.temporal.ChronoUnit.DAYS.between(checkInDate, checkOutDate);
            totalAmount = room.getPrice() * nights;
        }
        
        // Create booking
        int bookingId = bookingIdCounter.getAndIncrement();
        Booking booking = new Booking(bookingId, customer, room, checkInDate, checkOutDate, totalAmount);
        
        // Mark room as unavailable
        room.setAvailable(false);
        
        // Store booking
        bookings.put(bookingId, booking);
        
        // Save to file
        saveBookingsToFile();
        
        System.out.println("Booking created successfully: " + booking);
        return booking;
    }
    
    /**
     * Cancel a booking by ID (Thread-safe)
     * 
     * @param bookingId ID of the booking to cancel
     * @return true if cancelled successfully, false otherwise
     */
    public synchronized boolean cancelBooking(int bookingId) {
        Booking booking = bookings.get(bookingId);
        
        if (booking == null) {
            System.out.println("Booking not found with ID: " + bookingId);
            return false;
        }
        
        if ("CANCELLED".equals(booking.getStatus())) {
            System.out.println("Booking already cancelled: " + bookingId);
            return false;
        }
        
        // Update booking status
        booking.setStatus("CANCELLED");
        
        // Make room available again
        booking.getRoom().setAvailable(true);
        
        // Save changes
        saveBookingsToFile();
        
        System.out.println("Booking cancelled successfully: " + bookingId);
        return true;
    }
    
    /**
     * Get a booking by ID
     * 
     * @param bookingId ID of the booking
     * @return Booking object or null if not found
     */
    public Booking getBooking(int bookingId) {
        return bookings.get(bookingId);
    }
    
    /**
     * Get all bookings
     * 
     * @return list of all bookings
     */
    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings.values());
    }
    
    /**
     * Get bookings by customer ID
     * 
     * @param customerId ID of the customer
     * @return list of bookings for the customer
     */
    public List<Booking> getBookingsByCustomer(int customerId) {
        return bookings.values().stream()
                .filter(booking -> booking.getCustomer().getCustomerId() == customerId)
                .collect(Collectors.toList());
    }
    
    /**
     * Get active bookings (confirmed status)
     * 
     * @return list of active bookings
     */
    public List<Booking> getActiveBookings() {
        return bookings.values().stream()
                .filter(booking -> "CONFIRMED".equals(booking.getStatus()))
                .collect(Collectors.toList());
    }
    
    /**
     * Generate comprehensive report using Java Streams
     * 
     * @return formatted report string
     */
    public String generateReport() {
        StringBuilder report = new StringBuilder();
        report.append("\n========== HOTEL BOOKING REPORT ==========\n\n");
        
        // Total bookings
        long totalBookings = bookings.size();
        report.append("Total Bookings: ").append(totalBookings).append("\n");
        
        // Active bookings
        long activeBookings = bookings.values().stream()
                .filter(b -> "CONFIRMED".equals(b.getStatus()))
                .count();
        report.append("Active Bookings: ").append(activeBookings).append("\n");
        
        // Cancelled bookings
        long cancelledBookings = bookings.values().stream()
                .filter(b -> "CANCELLED".equals(b.getStatus()))
                .count();
        report.append("Cancelled Bookings: ").append(cancelledBookings).append("\n\n");
        
        // Total revenue
        double totalRevenue = bookings.values().stream()
                .filter(b -> "CONFIRMED".equals(b.getStatus()) || "COMPLETED".equals(b.getStatus()))
                .mapToDouble(Booking::getTotalAmount)
                .sum();
        report.append(String.format("Total Revenue: $%.2f\n\n", totalRevenue));
        
        // Revenue by room type
        report.append("Revenue by Room Type:\n");
        Map<String, Double> revenueByRoomType = bookings.values().stream()
                .filter(b -> "CONFIRMED".equals(b.getStatus()) || "COMPLETED".equals(b.getStatus()))
                .collect(Collectors.groupingBy(
                        b -> b.getRoom().getRoomType(),
                        Collectors.summingDouble(Booking::getTotalAmount)
                ));
        
        revenueByRoomType.forEach((type, revenue) -> 
            report.append(String.format("  %s: $%.2f\n", type, revenue))
        );
        
        // Bookings by room type
        report.append("\nBookings by Room Type:\n");
        Map<String, Long> bookingsByRoomType = bookings.values().stream()
                .collect(Collectors.groupingBy(
                        b -> b.getRoom().getRoomType(),
                        Collectors.counting()
                ));
        
        bookingsByRoomType.forEach((type, count) -> 
            report.append(String.format("  %s: %d bookings\n", type, count))
        );
        
        // Most active customers (top 5)
        report.append("\nTop 5 Most Active Customers:\n");
        bookings.values().stream()
                .collect(Collectors.groupingBy(
                        b -> b.getCustomer().getName(),
                        Collectors.counting()
                ))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(5)
                .forEach(entry -> 
                    report.append(String.format("  %s: %d bookings\n", 
                        entry.getKey(), entry.getValue()))
                );
        
        // Average booking amount
        double avgBookingAmount = bookings.values().stream()
                .filter(b -> "CONFIRMED".equals(b.getStatus()) || "COMPLETED".equals(b.getStatus()))
                .mapToDouble(Booking::getTotalAmount)
                .average()
                .orElse(0.0);
        report.append(String.format("\nAverage Booking Amount: $%.2f\n", avgBookingAmount));
        
        report.append("\n==========================================\n");
        
        return report.toString();
    }
    
    /**
     * Save all bookings to file
     */
    private void saveBookingsToFile() {
        try {
            dataHandler.saveBookings(new ArrayList<>(bookings.values()));
        } catch (IOException e) {
            System.err.println("Failed to save bookings: " + e.getMessage());
        }
    }
    
    /**
     * Load bookings from file
     */
    private void loadBookingsFromFile() {
        try {
            List<Booking> loadedBookings = dataHandler.loadBookings();
            for (Booking booking : loadedBookings) {
                bookings.put(booking.getBookingId(), booking);
                if (booking.getBookingId() >= bookingIdCounter.get()) {
                    bookingIdCounter.set(booking.getBookingId() + 1);
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Could not load existing bookings: " + e.getMessage());
        }
    }
    
    /**
     * Set billing strategy
     * 
     * @param billingStrategy billing strategy to use
     */
    public void setBillingStrategy(BillingStrategy billingStrategy) {
        this.billingStrategy = billingStrategy;
    }
    
    /**
     * Get current billing strategy
     * 
     * @return current billing strategy
     */
    public BillingStrategy getBillingStrategy() {
        return billingStrategy;
    }
    
    /**
     * Get total number of bookings
     * 
     * @return total booking count
     */
    public int getTotalBookings() {
        return bookings.size();
    }
    
    /**
     * Clear all bookings (for testing purposes)
     */
    public synchronized void clearAllBookings() {
        bookings.clear();
        bookingIdCounter.set(1);
        dataHandler.deleteFile();
    }
}
