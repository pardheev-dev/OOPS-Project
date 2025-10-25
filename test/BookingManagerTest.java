import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.AfterEach;

import model.*;
import manager.BookingManager;
import factory.RoomFactory;
import strategy.BillingStrategy;
import strategy.PerNightBilling;
import strategy.SeasonalDiscountBilling;
import persistence.RoomNotAvailableException;
import persistence.BookingDataHandler;

import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * JUnit 5 test class for Hotel Reservation System.
 * Tests all major components including Factory pattern, Strategy pattern,
 * persistence, threading, and business logic.
 * 
 * @author Hotel Reservation System
 * @version 1.0
 */
public class BookingManagerTest {
    
    private BookingManager bookingManager;
    private Customer testCustomer;
    private Room testRoom;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    
    @BeforeEach
    public void setUp() {
        // Initialize fresh booking manager for each test
        bookingManager = new BookingManager(new PerNightBilling());
        bookingManager.clearAllBookings();
        
        // Create test data
        testCustomer = new Customer(1, "Test User", "test@email.com", "555-1234");
        testRoom = RoomFactory.createRoom("Single", 101);
        checkInDate = LocalDate.now().plusDays(1);
        checkOutDate = LocalDate.now().plusDays(3);
    }
    
    @AfterEach
    public void tearDown() {
        // Clean up after each test
        bookingManager.clearAllBookings();
    }
    
    // ========== Factory Pattern Tests ==========
    
    @Test
    @DisplayName("Test Room Factory - Create Single Room")
    public void testFactoryCreateSingleRoom() {
        Room room = RoomFactory.createRoom("Single", 101);
        
        assertNotNull(room, "Room should not be null");
        assertTrue(room instanceof SingleRoom, "Should create SingleRoom instance");
        assertEquals("Single", room.getRoomType(), "Room type should be Single");
        assertEquals(100.0, room.getPrice(), 0.01, "Default price should be 100.0");
        assertTrue(room.isAvailable(), "New room should be available");
    }
    
    @Test
    @DisplayName("Test Room Factory - Create Double Room")
    public void testFactoryCreateDoubleRoom() {
        Room room = RoomFactory.createRoom("Double", 201);
        
        assertNotNull(room, "Room should not be null");
        assertTrue(room instanceof DoubleRoom, "Should create DoubleRoom instance");
        assertEquals("Double", room.getRoomType(), "Room type should be Double");
        assertEquals(150.0, room.getPrice(), 0.01, "Default price should be 150.0");
    }
    
    @Test
    @DisplayName("Test Room Factory - Create Suite Room")
    public void testFactoryCreateSuiteRoom() {
        Room room = RoomFactory.createRoom("Suite", 301);
        
        assertNotNull(room, "Room should not be null");
        assertTrue(room instanceof SuiteRoom, "Should create SuiteRoom instance");
        assertEquals("Suite", room.getRoomType(), "Room type should be Suite");
        assertEquals(300.0, room.getPrice(), 0.01, "Default price should be 300.0");
    }
    
    @Test
    @DisplayName("Test Room Factory - Invalid Room Type")
    public void testFactoryInvalidRoomType() {
        assertThrows(IllegalArgumentException.class, () -> {
            RoomFactory.createRoom("Invalid", 999);
        }, "Should throw exception for invalid room type");
    }
    
    @Test
    @DisplayName("Test Room Factory - Custom Price")
    public void testFactoryCustomPrice() {
        Room room = RoomFactory.createRoom("Single", 101, 120.0);
        
        assertEquals(120.0, room.getPrice(), 0.01, "Should set custom price");
    }
    
    // ========== Strategy Pattern Tests ==========
    
    @Test
    @DisplayName("Test Per Night Billing Strategy")
    public void testPerNightBillingStrategy() {
        BillingStrategy strategy = new PerNightBilling();
        Room room = RoomFactory.createRoom("Double", 201);
        
        LocalDate checkIn = LocalDate.of(2025, 3, 1);
        LocalDate checkOut = LocalDate.of(2025, 3, 4); // 3 nights
        
        double bill = strategy.calculateBill(room, checkIn, checkOut);
        
        assertEquals(450.0, bill, 0.01, "Bill should be 150 * 3 nights = 450");
    }
    
    @Test
    @DisplayName("Test Seasonal Discount Billing - Off Season")
    public void testSeasonalDiscountBillingOffSeason() {
        BillingStrategy strategy = new SeasonalDiscountBilling();
        Room room = RoomFactory.createRoom("Double", 201);
        
        // January is off-season
        LocalDate checkIn = LocalDate.of(2025, 1, 15);
        LocalDate checkOut = LocalDate.of(2025, 1, 18); // 3 nights
        
        double bill = strategy.calculateBill(room, checkIn, checkOut);
        double expected = 150.0 * 3 * 0.8; // 20% discount
        
        assertEquals(expected, bill, 0.01, "Should apply 20% discount in off-season");
    }
    
    @Test
    @DisplayName("Test Seasonal Discount Billing - Peak Season")
    public void testSeasonalDiscountBillingPeakSeason() {
        BillingStrategy strategy = new SeasonalDiscountBilling();
        Room room = RoomFactory.createRoom("Double", 201);
        
        // March is peak season
        LocalDate checkIn = LocalDate.of(2025, 3, 15);
        LocalDate checkOut = LocalDate.of(2025, 3, 18); // 3 nights
        
        double bill = strategy.calculateBill(room, checkIn, checkOut);
        double expected = 150.0 * 3; // No discount
        
        assertEquals(expected, bill, 0.01, "Should not apply discount in peak season");
    }
    
    // ========== Booking Manager Tests ==========
    
    @Test
    @DisplayName("Test Successful Booking")
    public void testSuccessfulBooking() throws RoomNotAvailableException {
        Booking booking = bookingManager.bookRoom(testCustomer, testRoom, checkInDate, checkOutDate);
        
        assertNotNull(booking, "Booking should not be null");
        assertEquals(testCustomer, booking.getCustomer(), "Customer should match");
        assertEquals(testRoom, booking.getRoom(), "Room should match");
        assertFalse(testRoom.isAvailable(), "Room should be marked as unavailable");
        assertEquals("CONFIRMED", booking.getStatus(), "Booking status should be CONFIRMED");
    }
    
    @Test
    @DisplayName("Test Booking Unavailable Room")
    public void testBookingUnavailableRoom() throws RoomNotAvailableException {
        // First booking
        bookingManager.bookRoom(testCustomer, testRoom, checkInDate, checkOutDate);
        
        // Try to book same room again
        Customer anotherCustomer = new Customer(2, "Another User", "another@email.com", "555-5678");
        
        assertThrows(RoomNotAvailableException.class, () -> {
            bookingManager.bookRoom(anotherCustomer, testRoom, checkInDate, checkOutDate);
        }, "Should throw RoomNotAvailableException");
    }
    
    @Test
    @DisplayName("Test Cancel Booking")
    public void testCancelBooking() throws RoomNotAvailableException {
        Booking booking = bookingManager.bookRoom(testCustomer, testRoom, checkInDate, checkOutDate);
        int bookingId = booking.getBookingId();
        
        assertTrue(testRoom.isAvailable() == false, "Room should be unavailable after booking");
        
        boolean cancelled = bookingManager.cancelBooking(bookingId);
        
        assertTrue(cancelled, "Cancellation should succeed");
        assertEquals("CANCELLED", booking.getStatus(), "Status should be CANCELLED");
        assertTrue(testRoom.isAvailable(), "Room should be available after cancellation");
    }
    
    @Test
    @DisplayName("Test Invalid Date Range")
    public void testInvalidDateRange() {
        LocalDate invalidCheckOut = checkInDate; // Same as check-in
        
        assertThrows(IllegalArgumentException.class, () -> {
            bookingManager.bookRoom(testCustomer, testRoom, checkInDate, invalidCheckOut);
        }, "Should throw exception for invalid date range");
    }
    
    @Test
    @DisplayName("Test Past Check-In Date")
    public void testPastCheckInDate() {
        LocalDate pastDate = LocalDate.now().minusDays(1);
        
        assertThrows(IllegalArgumentException.class, () -> {
            bookingManager.bookRoom(testCustomer, testRoom, pastDate, checkOutDate);
        }, "Should throw exception for past check-in date");
    }
    
    // ========== Persistence Tests ==========
    
    @Test
    @DisplayName("Test Booking Data Persistence - Save and Load")
    public void testBookingPersistence() throws Exception {
        BookingDataHandler handler = new BookingDataHandler("test_bookings.dat");
        
        // Create test bookings
        Booking booking1 = new Booking(1, testCustomer, testRoom, checkInDate, checkOutDate, 200.0);
        Booking booking2 = new Booking(2, testCustomer, 
            RoomFactory.createRoom("Double", 201), 
            checkInDate, checkOutDate, 300.0);
        
        List<Booking> bookings = List.of(booking1, booking2);
        
        // Save
        handler.saveBookings(bookings);
        
        // Load
        List<Booking> loadedBookings = handler.loadBookings();
        
        assertEquals(2, loadedBookings.size(), "Should load 2 bookings");
        assertEquals(booking1.getBookingId(), loadedBookings.get(0).getBookingId(), 
            "First booking ID should match");
        
        // Cleanup
        handler.deleteFile();
    }
    
    // ========== Thread Safety Tests ==========
    
    @Test
    @DisplayName("Test Concurrent Booking - Thread Safety")
    public void testConcurrentBooking() throws InterruptedException {
        final int THREAD_COUNT = 10;
        CountDownLatch latch = new CountDownLatch(THREAD_COUNT);
        AtomicInteger successCount = new AtomicInteger(0);
        AtomicInteger failureCount = new AtomicInteger(0);
        
        Room sharedRoom = RoomFactory.createRoom("Suite", 301);
        
        Thread[] threads = new Thread[THREAD_COUNT];
        
        for (int i = 0; i < THREAD_COUNT; i++) {
            final int threadNum = i;
            threads[i] = new Thread(() -> {
                try {
                    Customer customer = new Customer(100 + threadNum, 
                        "Customer " + threadNum, 
                        "customer" + threadNum + "@email.com", 
                        "555-010" + threadNum);
                    
                    bookingManager.bookRoom(customer, sharedRoom, checkInDate, checkOutDate);
                    successCount.incrementAndGet();
                    
                } catch (RoomNotAvailableException e) {
                    failureCount.incrementAndGet();
                } catch (Exception e) {
                    failureCount.incrementAndGet();
                } finally {
                    latch.countDown();
                }
            });
        }
        
        // Start all threads
        for (Thread thread : threads) {
            thread.start();
        }
        
        // Wait for all threads to complete
        latch.await();
        
        // Only one booking should succeed
        assertEquals(1, successCount.get(), "Only one thread should successfully book the room");
        assertEquals(THREAD_COUNT - 1, failureCount.get(), 
            "All other threads should fail");
        assertFalse(sharedRoom.isAvailable(), "Room should be unavailable after booking");
    }
    
    // ========== Report Generation Tests ==========
    
    @Test
    @DisplayName("Test Report Generation with Streams")
    public void testReportGeneration() throws RoomNotAvailableException {
        // Create multiple bookings
        Customer customer1 = new Customer(1, "Alice", "alice@email.com", "555-0001");
        Customer customer2 = new Customer(2, "Bob", "bob@email.com", "555-0002");
        
        Room room1 = RoomFactory.createRoom("Single", 101);
        Room room2 = RoomFactory.createRoom("Double", 201);
        Room room3 = RoomFactory.createRoom("Suite", 301);
        
        bookingManager.bookRoom(customer1, room1, checkInDate, checkOutDate);
        bookingManager.bookRoom(customer2, room2, checkInDate, checkOutDate);
        bookingManager.bookRoom(customer1, room3, checkInDate, checkOutDate);
        
        String report = bookingManager.generateReport();
        
        assertNotNull(report, "Report should not be null");
        assertTrue(report.contains("Total Bookings: 3"), "Report should show 3 bookings");
        assertTrue(report.contains("Active Bookings: 3"), "Report should show 3 active bookings");
        assertTrue(report.contains("Revenue"), "Report should contain revenue information");
    }
    
    @Test
    @DisplayName("Test Get Bookings By Customer")
    public void testGetBookingsByCustomer() throws RoomNotAvailableException {
        Room room1 = RoomFactory.createRoom("Single", 101);
        Room room2 = RoomFactory.createRoom("Double", 201);
        
        bookingManager.bookRoom(testCustomer, room1, checkInDate, checkOutDate);
        bookingManager.bookRoom(testCustomer, room2, checkInDate.plusDays(5), checkOutDate.plusDays(5));
        
        List<Booking> customerBookings = bookingManager.getBookingsByCustomer(testCustomer.getCustomerId());
        
        assertEquals(2, customerBookings.size(), "Customer should have 2 bookings");
    }
    
    // ========== Hotel Tests ==========
    
    @Test
    @DisplayName("Test Hotel Occupancy Rate")
    public void testHotelOccupancyRate() throws RoomNotAvailableException {
        Hotel hotel = new Hotel("Test Hotel", "Test Address");
        
        Room room1 = RoomFactory.createRoom("Single", 101);
        Room room2 = RoomFactory.createRoom("Single", 102);
        Room room3 = RoomFactory.createRoom("Single", 103);
        Room room4 = RoomFactory.createRoom("Single", 104);
        
        hotel.addRoom(room1);
        hotel.addRoom(room2);
        hotel.addRoom(room3);
        hotel.addRoom(room4);
        
        assertEquals(0.0, hotel.getOccupancyRate(), 0.01, "Initial occupancy should be 0%");
        
        // Book 2 rooms
        bookingManager.bookRoom(testCustomer, room1, checkInDate, checkOutDate);
        bookingManager.bookRoom(testCustomer, room2, checkInDate, checkOutDate);
        
        assertEquals(50.0, hotel.getOccupancyRate(), 0.01, "Occupancy should be 50%");
    }
    
    @Test
    @DisplayName("Test Get Available Rooms By Type")
    public void testGetAvailableRoomsByType() throws RoomNotAvailableException {
        Hotel hotel = new Hotel("Test Hotel", "Test Address");
        
        hotel.addRoom(RoomFactory.createRoom("Single", 101));
        hotel.addRoom(RoomFactory.createRoom("Single", 102));
        hotel.addRoom(RoomFactory.createRoom("Double", 201));
        hotel.addRoom(RoomFactory.createRoom("Suite", 301));
        
        List<Room> singleRooms = hotel.getAvailableRoomsByType("Single");
        assertEquals(2, singleRooms.size(), "Should have 2 single rooms");
        
        // Book one single room
        bookingManager.bookRoom(testCustomer, singleRooms.get(0), checkInDate, checkOutDate);
        
        singleRooms = hotel.getAvailableRoomsByType("Single");
        assertEquals(1, singleRooms.size(), "Should have 1 available single room after booking");
    }
}
