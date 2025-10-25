import model.*;
import manager.BookingManager;
import factory.RoomFactory;
import strategy.BillingStrategy;
import strategy.PerNightBilling;
import strategy.SeasonalDiscountBilling;
import persistence.RoomNotAvailableException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Main application class for Hotel Reservation System.
 * Provides command-line interface for user interaction.
 * 
 * @author Hotel Reservation System
 * @version 1.0
 */
public class Main {
    
    private static Hotel hotel;
    private static BookingManager bookingManager;
    private static Scanner scanner;
    private static List<Customer> customers;
    private static int customerIdCounter = 1;
    private static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   HOTEL RESERVATION SYSTEM");
        System.out.println("========================================\n");
        
        initialize();
        
        scanner = new Scanner(System.in);
        boolean running = true;
        
        while (running) {
            displayMainMenu();
            
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                
                switch (choice) {
                    case 1:
                        viewAvailableRooms();
                        break;
                    case 2:
                        createBooking();
                        break;
                    case 3:
                        viewBookings();
                        break;
                    case 4:
                        cancelBooking();
                        break;
                    case 5:
                        viewReports();
                        break;
                    case 6:
                        addCustomer();
                        break;
                    case 7:
                        viewCustomers();
                        break;
                    case 8:
                        changeBillingStrategy();
                        break;
                    case 9:
                        testConcurrentBooking();
                        break;
                    case 0:
                        running = false;
                        System.out.println("\nThank you for using Hotel Reservation System!");
                        break;
                    default:
                        System.out.println("\nInvalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("\nInvalid input. Please enter a number.");
            } catch (Exception e) {
                System.out.println("\nError: " + e.getMessage());
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    /**
     * Initialize hotel with rooms and booking manager
     */
    private static void initialize() {
        hotel = new Hotel("Grand Plaza Hotel", "123 Main Street, City Center");
        bookingManager = new BookingManager(new PerNightBilling());
        customers = new ArrayList<>();
        
        // Create sample rooms using Factory pattern
        for (int i = 1; i <= 5; i++) {
            hotel.addRoom(RoomFactory.createRoom("Single", 100 + i));
        }
        for (int i = 1; i <= 5; i++) {
            hotel.addRoom(RoomFactory.createRoom("Double", 200 + i));
        }
        for (int i = 1; i <= 3; i++) {
            hotel.addRoom(RoomFactory.createRoom("Suite", 300 + i));
        }
        
        // Add sample customers
        customers.add(new Customer(customerIdCounter++, "John Doe", "john@email.com", "555-0101"));
        customers.add(new Customer(customerIdCounter++, "Jane Smith", "jane@email.com", "555-0102"));
        customers.add(new Customer(customerIdCounter++, "Bob Wilson", "bob@email.com", "555-0103"));
        
        System.out.println("Hotel initialized with " + hotel.getTotalRooms() + " rooms");
        System.out.println("Billing Strategy: " + bookingManager.getBillingStrategy().getStrategyName());
        System.out.println();
    }
    
    /**
     * Display main menu
     */
    private static void displayMainMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. View Available Rooms");
        System.out.println("2. Create Booking");
        System.out.println("3. View All Bookings");
        System.out.println("4. Cancel Booking");
        System.out.println("5. View Reports");
        System.out.println("6. Add Customer");
        System.out.println("7. View Customers");
        System.out.println("8. Change Billing Strategy");
        System.out.println("9. Test Concurrent Booking");
        System.out.println("0. Exit");
        System.out.println("===============================");
        System.out.print("Enter your choice: ");
    }
    
    /**
     * View available rooms
     */
    private static void viewAvailableRooms() {
        System.out.println("\n========== AVAILABLE ROOMS ==========");
        List<Room> availableRooms = hotel.getAvailableRooms();
        
        if (availableRooms.isEmpty()) {
            System.out.println("No rooms available at the moment.");
        } else {
            System.out.println("Total available rooms: " + availableRooms.size());
            System.out.println();
            
            for (Room room : availableRooms) {
                System.out.println(room.getRoomDetails());
                System.out.println();
            }
        }
        
        System.out.printf("Hotel Occupancy Rate: %.2f%%\n", hotel.getOccupancyRate());
    }
    
    /**
     * Create a new booking
     */
    private static void createBooking() {
        System.out.println("\n========== CREATE BOOKING ==========");
        
        try {
            // Select customer
            System.out.println("\nSelect Customer:");
            for (int i = 0; i < customers.size(); i++) {
                System.out.println((i + 1) + ". " + customers.get(i));
            }
            System.out.print("Enter customer number: ");
            int customerIndex = Integer.parseInt(scanner.nextLine().trim()) - 1;
            
            if (customerIndex < 0 || customerIndex >= customers.size()) {
                System.out.println("Invalid customer selection.");
                return;
            }
            
            Customer customer = customers.get(customerIndex);
            
            // Select room
            List<Room> availableRooms = hotel.getAvailableRooms();
            if (availableRooms.isEmpty()) {
                System.out.println("\nNo rooms available for booking.");
                return;
            }
            
            System.out.println("\nAvailable Rooms:");
            for (int i = 0; i < availableRooms.size(); i++) {
                Room room = availableRooms.get(i);
                System.out.println((i + 1) + ". " + room);
            }
            System.out.print("Enter room number: ");
            int roomIndex = Integer.parseInt(scanner.nextLine().trim()) - 1;
            
            if (roomIndex < 0 || roomIndex >= availableRooms.size()) {
                System.out.println("Invalid room selection.");
                return;
            }
            
            Room room = availableRooms.get(roomIndex);
            
            // Enter dates
            System.out.print("\nEnter check-in date (yyyy-MM-dd): ");
            String checkInStr = scanner.nextLine().trim();
            LocalDate checkInDate = LocalDate.parse(checkInStr, dateFormatter);
            
            System.out.print("Enter check-out date (yyyy-MM-dd): ");
            String checkOutStr = scanner.nextLine().trim();
            LocalDate checkOutDate = LocalDate.parse(checkOutStr, dateFormatter);
            
            // Create booking
            Booking booking = bookingManager.bookRoom(customer, room, checkInDate, checkOutDate);
            
            System.out.println("\n===== BOOKING CONFIRMED =====");
            System.out.println(booking);
            System.out.println("Billing Strategy: " + bookingManager.getBillingStrategy().getStrategyName());
            System.out.println("=============================");
            
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use yyyy-MM-dd");
        } catch (RoomNotAvailableException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        } catch (Exception e) {
            System.out.println("Error creating booking: " + e.getMessage());
        }
    }
    
    /**
     * View all bookings
     */
    private static void viewBookings() {
        System.out.println("\n========== ALL BOOKINGS ==========");
        List<Booking> allBookings = bookingManager.getAllBookings();
        
        if (allBookings.isEmpty()) {
            System.out.println("No bookings found.");
        } else {
            System.out.println("Total bookings: " + allBookings.size());
            System.out.println();
            
            for (Booking booking : allBookings) {
                System.out.println(booking);
                System.out.println("Room Details: " + booking.getRoom().getRoomDetails());
                System.out.println("---");
            }
        }
    }
    
    /**
     * Cancel a booking
     */
    private static void cancelBooking() {
        System.out.println("\n========== CANCEL BOOKING ==========");
        
        List<Booking> activeBookings = bookingManager.getActiveBookings();
        
        if (activeBookings.isEmpty()) {
            System.out.println("No active bookings to cancel.");
            return;
        }
        
        System.out.println("Active Bookings:");
        for (Booking booking : activeBookings) {
            System.out.println(booking);
        }
        
        System.out.print("\nEnter Booking ID to cancel: ");
        try {
            int bookingId = Integer.parseInt(scanner.nextLine().trim());
            boolean cancelled = bookingManager.cancelBooking(bookingId);
            
            if (cancelled) {
                System.out.println("\n✓ Booking cancelled successfully!");
            } else {
                System.out.println("\n✗ Failed to cancel booking.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid booking ID.");
        }
    }
    
    /**
     * View reports
     */
    private static void viewReports() {
        System.out.println(bookingManager.generateReport());
    }
    
    /**
     * Add a new customer
     */
    private static void addCustomer() {
        System.out.println("\n========== ADD CUSTOMER ==========");
        
        try {
            System.out.print("Enter customer name: ");
            String name = scanner.nextLine().trim();
            
            System.out.print("Enter email: ");
            String email = scanner.nextLine().trim();
            
            System.out.print("Enter phone: ");
            String phone = scanner.nextLine().trim();
            
            Customer customer = new Customer(customerIdCounter++, name, email, phone);
            customers.add(customer);
            
            System.out.println("\n✓ Customer added successfully!");
            System.out.println(customer);
        } catch (Exception e) {
            System.out.println("Error adding customer: " + e.getMessage());
        }
    }
    
    /**
     * View all customers
     */
    private static void viewCustomers() {
        System.out.println("\n========== CUSTOMERS ==========");
        
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
        } else {
            System.out.println("Total customers: " + customers.size());
            System.out.println();
            
            for (Customer customer : customers) {
                System.out.println(customer);
                
                // Show customer's bookings
                List<Booking> customerBookings = bookingManager.getBookingsByCustomer(customer.getCustomerId());
                if (!customerBookings.isEmpty()) {
                    System.out.println("  Bookings: " + customerBookings.size());
                }
                System.out.println();
            }
        }
    }
    
    /**
     * Change billing strategy
     */
    private static void changeBillingStrategy() {
        System.out.println("\n========== CHANGE BILLING STRATEGY ==========");
        System.out.println("1. Per Night Billing (Standard Rate)");
        System.out.println("2. Seasonal Discount Billing (20% off in off-season)");
        System.out.print("Enter your choice: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            
            BillingStrategy strategy;
            switch (choice) {
                case 1:
                    strategy = new PerNightBilling();
                    break;
                case 2:
                    strategy = new SeasonalDiscountBilling();
                    break;
                default:
                    System.out.println("Invalid choice.");
                    return;
            }
            
            bookingManager.setBillingStrategy(strategy);
            System.out.println("\n✓ Billing strategy changed to: " + strategy.getStrategyName());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }
    
    /**
     * Test concurrent booking with multiple threads
     */
    private static void testConcurrentBooking() {
        System.out.println("\n========== TESTING CONCURRENT BOOKING ==========");
        System.out.println("Simulating 5 concurrent booking requests...\n");
        
        List<Room> availableRooms = hotel.getAvailableRooms();
        if (availableRooms.isEmpty()) {
            System.out.println("No rooms available for testing.");
            return;
        }
        
        Room testRoom = availableRooms.get(0);
        System.out.println("Testing with room: " + testRoom);
        System.out.println("Initial availability: " + testRoom.isAvailable());
        
        // Create 5 threads trying to book the same room
        Thread[] threads = new Thread[5];
        for (int i = 0; i < 5; i++) {
            final int threadNum = i + 1;
            threads[i] = new Thread(() -> {
                try {
                    Customer customer = new Customer(1000 + threadNum, 
                        "Test Customer " + threadNum, 
                        "test" + threadNum + "@email.com", 
                        "555-010" + threadNum);
                    
                    LocalDate checkIn = LocalDate.now().plusDays(1);
                    LocalDate checkOut = LocalDate.now().plusDays(3);
                    
                    System.out.println("Thread " + threadNum + " attempting to book...");
                    
                    Booking booking = bookingManager.bookRoom(customer, testRoom, checkIn, checkOut);
                    System.out.println("✓ Thread " + threadNum + " SUCCESS: " + booking.getBookingId());
                    
                } catch (RoomNotAvailableException e) {
                    System.out.println("✗ Thread " + threadNum + " FAILED: Room not available");
                } catch (Exception e) {
                    System.out.println("✗ Thread " + threadNum + " ERROR: " + e.getMessage());
                }
            });
        }
        
        // Start all threads
        for (Thread thread : threads) {
            thread.start();
        }
        
        // Wait for all threads to complete
        try {
            for (Thread thread : threads) {
                thread.join();
            }
        } catch (InterruptedException e) {
            System.out.println("Thread execution interrupted.");
        }
        
        System.out.println("\nFinal room availability: " + testRoom.isAvailable());
        System.out.println("Concurrent booking test completed!");
        System.out.println("Only ONE thread should have succeeded due to synchronization.");
    }
}
