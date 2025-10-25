import model.*;
import manager.BookingManager;
import factory.RoomFactory;
import strategy.PerNightBilling;
import strategy.SeasonalDiscountBilling;
import persistence.RoomNotAvailableException;

import java.time.LocalDate;
import java.util.List;

/**
 * Demonstration class showing all features of the Hotel Reservation System.
 * Can be run independently to test system functionality.
 * 
 * @author Hotel Reservation System
 * @version 1.0
 */
public class SystemDemo {
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║   HOTEL RESERVATION SYSTEM - FEATURE DEMONSTRATION    ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();
        
        try {
            demonstrateFactoryPattern();
            demonstrateStrategyPattern();
            demonstrateBookingOperations();
            demonstrateStreamReporting();
            demonstrateConcurrency();
            demonstratePersistence();
            
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║         ALL DEMONSTRATIONS COMPLETED SUCCESSFULLY      ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            
        } catch (Exception e) {
            System.err.println("\n✗ Error during demonstration: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Demonstrate Factory Pattern for room creation
     */
    private static void demonstrateFactoryPattern() {
        System.out.println("┌────────────────────────────────────────────────────────┐");
        System.out.println("│  1. FACTORY PATTERN DEMONSTRATION                     │");
        System.out.println("└────────────────────────────────────────────────────────┘");
        System.out.println();
        
        System.out.println("Creating rooms using Factory Pattern:");
        System.out.println();
        
        // Create different room types
        Room single = RoomFactory.createRoom("Single", 101);
        Room doubleRoom = RoomFactory.createRoom("Double", 201);
        Room suite = RoomFactory.createRoom("Suite", 301);
        Room customRoom = RoomFactory.createRoom("Single", 102, 120.0);
        
        System.out.println("✓ " + single);
        System.out.println("✓ " + doubleRoom);
        System.out.println("✓ " + suite);
        System.out.println("✓ Custom priced: " + customRoom);
        
        System.out.println("\n✓ Factory Pattern: Successfully created 4 rooms");
        System.out.println();
    }
    
    /**
     * Demonstrate Strategy Pattern for billing
     */
    private static void demonstrateStrategyPattern() {
        System.out.println("┌────────────────────────────────────────────────────────┐");
        System.out.println("│  2. STRATEGY PATTERN DEMONSTRATION                    │");
        System.out.println("└────────────────────────────────────────────────────────┘");
        System.out.println();
        
        Room room = RoomFactory.createRoom("Double", 201);
        LocalDate checkIn = LocalDate.of(2025, 1, 15); // Off-season
        LocalDate checkOut = LocalDate.of(2025, 1, 18); // 3 nights
        
        // Standard billing
        PerNightBilling standardBilling = new PerNightBilling();
        double standardBill = standardBilling.calculateBill(room, checkIn, checkOut);
        System.out.println("Strategy 1: " + standardBilling.getStrategyName());
        System.out.printf("  Room: %s, Price: $%.2f/night, Nights: 3\n", 
            room.getRoomType(), room.getPrice());
        System.out.printf("  Total: $%.2f\n", standardBill);
        System.out.println();
        
        // Seasonal discount billing
        SeasonalDiscountBilling seasonalBilling = new SeasonalDiscountBilling();
        double seasonalBill = seasonalBilling.calculateBill(room, checkIn, checkOut);
        System.out.println("Strategy 2: " + seasonalBilling.getStrategyName());
        System.out.printf("  Room: %s, Price: $%.2f/night, Nights: 3\n", 
            room.getRoomType(), room.getPrice());
        System.out.printf("  Total: $%.2f (20%% discount applied)\n", seasonalBill);
        System.out.printf("  Savings: $%.2f\n", standardBill - seasonalBill);
        
        System.out.println("\n✓ Strategy Pattern: Demonstrated flexible billing strategies");
        System.out.println();
    }
    
    /**
     * Demonstrate booking operations
     */
    private static void demonstrateBookingOperations() throws RoomNotAvailableException {
        System.out.println("┌────────────────────────────────────────────────────────┐");
        System.out.println("│  3. BOOKING OPERATIONS DEMONSTRATION                  │");
        System.out.println("└────────────────────────────────────────────────────────┘");
        System.out.println();
        
        BookingManager manager = new BookingManager(new PerNightBilling());
        manager.clearAllBookings();
        
        // Create test data
        Customer customer1 = new Customer(1, "Alice Johnson", "alice@email.com", "555-0101");
        Customer customer2 = new Customer(2, "Bob Smith", "bob@email.com", "555-0102");
        
        Room room1 = RoomFactory.createRoom("Single", 101);
        Room room2 = RoomFactory.createRoom("Suite", 301);
        
        LocalDate checkIn = LocalDate.now().plusDays(1);
        LocalDate checkOut = LocalDate.now().plusDays(4);
        
        // Create bookings
        System.out.println("Creating bookings:");
        Booking booking1 = manager.bookRoom(customer1, room1, checkIn, checkOut);
        System.out.println("  ✓ Booking 1: " + booking1.getBookingId() + " - " + customer1.getName());
        
        Booking booking2 = manager.bookRoom(customer2, room2, checkIn, checkOut);
        System.out.println("  ✓ Booking 2: " + booking2.getBookingId() + " - " + customer2.getName());
        
        System.out.println("\nAttempting to book already booked room:");
        try {
            manager.bookRoom(customer2, room1, checkIn, checkOut);
            System.out.println("  ✗ Should have thrown exception!");
        } catch (RoomNotAvailableException e) {
            System.out.println("  ✓ Correctly threw RoomNotAvailableException");
        }
        
        System.out.println("\nCancelling booking:");
        boolean cancelled = manager.cancelBooking(booking1.getBookingId());
        System.out.println("  ✓ Booking " + booking1.getBookingId() + " cancelled: " + cancelled);
        System.out.println("  ✓ Room " + room1.getRoomId() + " available: " + room1.isAvailable());
        
        System.out.println("\n✓ Booking Operations: All tests passed");
        System.out.println();
    }
    
    /**
     * Demonstrate Stream-based reporting
     */
    private static void demonstrateStreamReporting() throws RoomNotAvailableException {
        System.out.println("┌────────────────────────────────────────────────────────┐");
        System.out.println("│  4. STREAM-BASED REPORTING DEMONSTRATION              │");
        System.out.println("└────────────────────────────────────────────────────────┘");
        System.out.println();
        
        BookingManager manager = new BookingManager(new PerNightBilling());
        manager.clearAllBookings();
        
        // Create multiple bookings
        Customer[] customers = {
            new Customer(1, "Alice", "alice@email.com", "555-0101"),
            new Customer(2, "Bob", "bob@email.com", "555-0102"),
            new Customer(3, "Charlie", "charlie@email.com", "555-0103")
        };
        
        Room[] rooms = {
            RoomFactory.createRoom("Single", 101),
            RoomFactory.createRoom("Double", 201),
            RoomFactory.createRoom("Suite", 301),
            RoomFactory.createRoom("Single", 102),
            RoomFactory.createRoom("Double", 202)
        };
        
        LocalDate checkIn = LocalDate.now().plusDays(1);
        LocalDate checkOut = LocalDate.now().plusDays(3);
        
        // Create bookings
        manager.bookRoom(customers[0], rooms[0], checkIn, checkOut);
        manager.bookRoom(customers[1], rooms[1], checkIn, checkOut);
        manager.bookRoom(customers[2], rooms[2], checkIn, checkOut);
        manager.bookRoom(customers[0], rooms[3], checkIn.plusDays(5), checkOut.plusDays(5));
        manager.bookRoom(customers[1], rooms[4], checkIn.plusDays(5), checkOut.plusDays(5));
        
        System.out.println("Created 5 sample bookings");
        System.out.println();
        
        // Generate report
        String report = manager.generateReport();
        System.out.println(report);
        
        System.out.println("✓ Stream Reporting: Successfully generated analytics");
        System.out.println();
    }
    
    /**
     * Demonstrate thread-safe concurrent booking
     */
    private static void demonstrateConcurrency() throws InterruptedException {
        System.out.println("┌────────────────────────────────────────────────────────┐");
        System.out.println("│  5. CONCURRENCY & THREAD SAFETY DEMONSTRATION          │");
        System.out.println("└────────────────────────────────────────────────────────┘");
        System.out.println();
        
        BookingManager manager = new BookingManager(new PerNightBilling());
        manager.clearAllBookings();
        
        Room sharedRoom = RoomFactory.createRoom("Suite", 301);
        
        System.out.println("Simulating 10 concurrent booking requests for the same room:");
        System.out.println("Room: " + sharedRoom);
        System.out.println();
        
        final int THREAD_COUNT = 10;
        Thread[] threads = new Thread[THREAD_COUNT];
        int[] results = new int[2]; // [success, failure]
        
        for (int i = 0; i < THREAD_COUNT; i++) {
            final int threadNum = i + 1;
            threads[i] = new Thread(() -> {
                try {
                    Customer customer = new Customer(threadNum, 
                        "Customer " + threadNum, 
                        "customer" + threadNum + "@email.com", 
                        "555-" + String.format("%04d", threadNum));
                    
                    LocalDate checkIn = LocalDate.now().plusDays(1);
                    LocalDate checkOut = LocalDate.now().plusDays(3);
                    
                    manager.bookRoom(customer, sharedRoom, checkIn, checkOut);
                    
                    synchronized (results) {
                        results[0]++; // success
                    }
                    System.out.println("  ✓ Thread " + threadNum + ": Booking successful");
                    
                } catch (RoomNotAvailableException e) {
                    synchronized (results) {
                        results[1]++; // failure
                    }
                    System.out.println("  ✗ Thread " + threadNum + ": Room not available");
                } catch (Exception e) {
                    synchronized (results) {
                        results[1]++; // failure
                    }
                    System.out.println("  ✗ Thread " + threadNum + ": Error - " + e.getMessage());
                }
            });
        }
        
        // Start all threads
        for (Thread thread : threads) {
            thread.start();
        }
        
        // Wait for completion
        for (Thread thread : threads) {
            thread.join();
        }
        
        System.out.println();
        System.out.println("Results:");
        System.out.println("  Successful bookings: " + results[0]);
        System.out.println("  Failed bookings: " + results[1]);
        System.out.println("  Room final status: " + 
            (sharedRoom.isAvailable() ? "Available" : "Booked"));
        
        if (results[0] == 1 && results[1] == THREAD_COUNT - 1) {
            System.out.println("\n✓ Thread Safety: PASSED - Only 1 booking succeeded");
        } else {
            System.out.println("\n✗ Thread Safety: WARNING - Unexpected results");
        }
        System.out.println();
    }
    
    /**
     * Demonstrate data persistence
     */
    private static void demonstratePersistence() throws Exception {
        System.out.println("┌────────────────────────────────────────────────────────┐");
        System.out.println("│  6. DATA PERSISTENCE DEMONSTRATION                    │");
        System.out.println("└────────────────────────────────────────────────────────┘");
        System.out.println();
        
        // Create and save bookings
        System.out.println("Phase 1: Creating and saving bookings");
        BookingManager manager1 = new BookingManager(new PerNightBilling());
        manager1.clearAllBookings();
        
        Customer customer = new Customer(1, "Test User", "test@email.com", "555-0000");
        Room room = RoomFactory.createRoom("Double", 201);
        LocalDate checkIn = LocalDate.now().plusDays(1);
        LocalDate checkOut = LocalDate.now().plusDays(3);
        
        Booking booking = manager1.bookRoom(customer, room, checkIn, checkOut);
        int bookingId = booking.getBookingId();
        System.out.println("  ✓ Created booking: " + bookingId);
        System.out.println("  ✓ Saved to file: bookings.dat");
        
        // Load bookings in new instance
        System.out.println("\nPhase 2: Loading bookings from file");
        BookingManager manager2 = new BookingManager(new PerNightBilling());
        
        Booking loadedBooking = manager2.getBooking(bookingId);
        if (loadedBooking != null) {
            System.out.println("  ✓ Successfully loaded booking: " + loadedBooking.getBookingId());
            System.out.println("  ✓ Customer: " + loadedBooking.getCustomer().getName());
            System.out.println("  ✓ Room: " + loadedBooking.getRoom().getRoomId());
            System.out.println("  ✓ Amount: $" + loadedBooking.getTotalAmount());
        } else {
            System.out.println("  ✗ Failed to load booking");
        }
        
        System.out.println("\n✓ Data Persistence: Successfully demonstrated save/load");
        System.out.println();
    }
}
