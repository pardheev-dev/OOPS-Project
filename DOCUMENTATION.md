# Hotel Reservation System - Technical Documentation

## Table of Contents
1. [System Architecture](#system-architecture)
2. [Design Patterns](#design-patterns)
3. [Class Descriptions](#class-descriptions)
4. [Core Functionality](#core-functionality)
5. [Concurrency & Thread Safety](#concurrency--thread-safety)
6. [Data Persistence](#data-persistence)
7. [Reporting System](#reporting-system)
8. [Exception Handling](#exception-handling)

---

## System Architecture

### Layered Architecture

```
┌─────────────────────────────────────────┐
│     Presentation Layer (Main.java)      │
│         Command-Line Interface           │
└─────────────────────────────────────────┘
                   ↓
┌─────────────────────────────────────────┐
│      Business Logic Layer               │
│  BookingManager, Hotel Management       │
└─────────────────────────────────────────┘
                   ↓
┌─────────────────────────────────────────┐
│         Pattern Layer                   │
│  Factory (RoomFactory)                  │
│  Strategy (BillingStrategy)             │
└─────────────────────────────────────────┘
                   ↓
┌─────────────────────────────────────────┐
│      Data Layer (Model Entities)        │
│  Room, Customer, Booking, Hotel         │
└─────────────────────────────────────────┘
                   ↓
┌─────────────────────────────────────────┐
│    Persistence Layer                    │
│  BookingDataHandler (Serialization)     │
└─────────────────────────────────────────┘
```

### Package Structure

- **model**: Core domain entities
- **manager**: Business logic and operations
- **factory**: Object creation patterns
- **strategy**: Behavioral patterns for billing
- **persistence**: Data storage and exception handling

---

## Design Patterns

### 1. Factory Pattern

**Purpose**: Centralize and encapsulate room object creation

**Implementation**: `RoomFactory.java`

```java
public class RoomFactory {
    public static Room createRoom(String roomType, int roomId) {
        switch (roomType.toLowerCase()) {
            case "single": return new SingleRoom(roomId);
            case "double": return new DoubleRoom(roomId);
            case "suite": return new SuiteRoom(roomId);
            default: throw new IllegalArgumentException("Invalid room type");
        }
    }
}
```

**Benefits**:
- Loose coupling between client code and concrete classes
- Easy to add new room types
- Centralized validation and error handling

**Usage Example**:
```java
Room room = RoomFactory.createRoom("Single", 101);
Room customRoom = RoomFactory.createRoom("Suite", 301, 350.0);
```

### 2. Strategy Pattern

**Purpose**: Define family of algorithms for billing calculation

**Implementation**: `BillingStrategy` interface with concrete strategies

```java
public interface BillingStrategy {
    double calculateBill(Room room, LocalDate checkIn, LocalDate checkOut);
    String getStrategyName();
}
```

**Concrete Strategies**:

1. **PerNightBilling**: Standard rate
   ```java
   bill = room.getPrice() * numberOfNights
   ```

2. **SeasonalDiscountBilling**: 20% off in off-season
   ```java
   if (isOffSeason(checkInDate)) {
       bill = baseAmount * 0.8; // 20% discount
   }
   ```

**Benefits**:
- Runtime strategy switching
- Easy to add new billing algorithms
- Open/Closed Principle compliance

**Usage Example**:
```java
BillingStrategy strategy = new SeasonalDiscountBilling();
bookingManager.setBillingStrategy(strategy);
```

---

## Class Descriptions

### Model Package

#### Room (Abstract Class)
- **Purpose**: Base class for all room types
- **Key Attributes**:
  - `roomId`: Unique identifier
  - `price`: Base price per night
  - `available`: Availability status
  - `roomType`: Type of room
- **Abstract Methods**:
  - `getRoomDetails()`: Room-specific details

#### SingleRoom, DoubleRoom, SuiteRoom
- **Inheritance**: Extends `Room`
- **Specialization**: Override `getRoomDetails()` with specific features
- **Default Prices**: $100, $150, $300 respectively

#### Customer
- **Purpose**: Represents a hotel customer
- **Key Attributes**:
  - `customerId`: Unique identifier
  - `name`, `email`, `phone`: Contact information
- **Serializable**: For data persistence

#### Booking
- **Purpose**: Links customer, room, and reservation details
- **Key Attributes**:
  - `bookingId`: Unique identifier
  - `customer`: Customer reference
  - `room`: Room reference
  - `checkInDate`, `checkOutDate`: Reservation dates
  - `totalAmount`: Calculated billing amount
  - `status`: CONFIRMED, CANCELLED, COMPLETED
- **Methods**:
  - `getNumberOfNights()`: Calculate duration

#### Hotel
- **Purpose**: Manages collection of rooms
- **Key Attributes**:
  - `hotelName`, `address`: Hotel information
  - `rooms`: List of all rooms
- **Key Methods**:
  - `getAvailableRooms()`: Stream-based filtering
  - `getOccupancyRate()`: Calculate occupancy percentage
  - `getAvailableRoomsByType()`: Type-specific filtering

### Manager Package

#### BookingManager
- **Purpose**: Core business logic for bookings
- **Thread-Safe**: Uses `synchronized` methods and `ConcurrentHashMap`
- **Key Attributes**:
  - `bookings`: Map of all bookings
  - `bookingIdCounter`: Atomic counter for IDs
  - `billingStrategy`: Current billing strategy
  - `dataHandler`: Persistence handler

**Key Methods**:

1. **bookRoom()** (synchronized)
   ```java
   public synchronized Booking bookRoom(
       Customer customer, Room room,
       LocalDate checkIn, LocalDate checkOut
   ) throws RoomNotAvailableException
   ```
   - Validates input parameters
   - Checks room availability
   - Calculates billing using strategy
   - Creates and stores booking
   - Saves to file
   - Returns booking object

2. **cancelBooking()** (synchronized)
   ```java
   public synchronized boolean cancelBooking(int bookingId)
   ```
   - Finds booking by ID
   - Updates status to CANCELLED
   - Releases room
   - Persists changes

3. **generateReport()** (Streams-based)
   - Uses Java 8+ Streams API
   - Aggregates booking data
   - Calculates statistics
   - Returns formatted report

---

## Core Functionality

### Booking Workflow

```
1. User selects customer and room
2. System checks room availability
   ├─ Available → Continue
   └─ Not Available → Throw RoomNotAvailableException
3. User enters check-in/out dates
4. System validates dates
5. System calculates bill using BillingStrategy
6. System creates Booking object
7. Room marked as unavailable
8. Booking saved to file
9. Confirmation returned to user
```

### Cancellation Workflow

```
1. User provides booking ID
2. System retrieves booking
   ├─ Found → Continue
   └─ Not Found → Return false
3. Check if already cancelled
   ├─ Yes → Return false
   └─ No → Continue
4. Update status to CANCELLED
5. Mark room as available
6. Save changes to file
7. Return true
```

---

## Concurrency & Thread Safety

### Thread-Safe Design

1. **Synchronized Methods**:
   ```java
   public synchronized Booking bookRoom(...) { }
   public synchronized boolean cancelBooking(...) { }
   ```
   - Prevents race conditions
   - Ensures atomic operations
   - Only one thread modifies booking state at a time

2. **Thread-Safe Collections**:
   ```java
   private Map<Integer, Booking> bookings = new ConcurrentHashMap<>();
   ```
   - Allows concurrent reads
   - Thread-safe modifications

3. **Atomic Counters**:
   ```java
   private AtomicInteger bookingIdCounter = new AtomicInteger(1);
   ```
   - Lock-free incrementing
   - Thread-safe ID generation

### Concurrency Test

The system includes a test feature demonstrating thread safety:
- 5 threads attempt to book the same room simultaneously
- Only 1 succeeds, others receive `RoomNotAvailableException`
- Validates synchronized booking logic

---

## Data Persistence

### Serialization-Based Storage

**Implementation**: `BookingDataHandler.java`

#### Save Operation
```java
public void saveBookings(List<Booking> bookings) throws IOException {
    try (ObjectOutputStream oos = new ObjectOutputStream(
            new FileOutputStream(fileName))) {
        oos.writeObject(bookings);
    }
}
```

#### Load Operation
```java
public List<Booking> loadBookings() throws IOException, ClassNotFoundException {
    try (ObjectInputStream ois = new ObjectInputStream(
            new FileInputStream(fileName))) {
        return (List<Booking>) ois.readObject();
    }
}
```

### Automatic Persistence

- Bookings automatically saved after:
  - Creating new booking
  - Cancelling booking
- Bookings automatically loaded on:
  - BookingManager initialization

### File Location
- Default: `bookings.dat` in project root
- Configurable via `BookingDataHandler` constructor

---

## Reporting System

### Stream-Based Analytics

**Implementation**: Uses Java 8 Streams API for efficient data processing

#### Report Components

1. **Booking Statistics**:
   ```java
   long totalBookings = bookings.size();
   long activeBookings = bookings.values().stream()
       .filter(b -> "CONFIRMED".equals(b.getStatus()))
       .count();
   ```

2. **Revenue Calculation**:
   ```java
   double totalRevenue = bookings.values().stream()
       .filter(b -> "CONFIRMED".equals(b.getStatus()))
       .mapToDouble(Booking::getTotalAmount)
       .sum();
   ```

3. **Revenue by Room Type**:
   ```java
   Map<String, Double> revenueByType = bookings.values().stream()
       .filter(b -> "CONFIRMED".equals(b.getStatus()))
       .collect(Collectors.groupingBy(
           b -> b.getRoom().getRoomType(),
           Collectors.summingDouble(Booking::getTotalAmount)
       ));
   ```

4. **Top Customers**:
   ```java
   bookings.values().stream()
       .collect(Collectors.groupingBy(
           b -> b.getCustomer().getName(),
           Collectors.counting()
       ))
       .entrySet().stream()
       .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
       .limit(5)
   ```

---

## Exception Handling

### Custom Exception: RoomNotAvailableException

**Purpose**: Indicate room booking failure

**Hierarchy**:
```
Exception
  └─ RoomNotAvailableException
```

**Usage**:
```java
if (!room.isAvailable()) {
    throw new RoomNotAvailableException(room.getRoomId());
}
```

### Validation Exceptions

1. **IllegalArgumentException**: Invalid input parameters
   - Null objects
   - Invalid date ranges
   - Negative prices
   - Unknown room types

2. **IOException**: File operations
   - Save/load failures
   - File access issues

3. **ClassNotFoundException**: Deserialization
   - Missing class definitions
   - Version incompatibility

### Error Handling Strategy

```java
try {
    Booking booking = bookingManager.bookRoom(...);
    // Success
} catch (RoomNotAvailableException e) {
    // Handle unavailable room
    System.out.println("Room not available: " + e.getMessage());
} catch (IllegalArgumentException e) {
    // Handle invalid input
    System.out.println("Invalid input: " + e.getMessage());
} catch (Exception e) {
    // Handle unexpected errors
    System.out.println("Error: " + e.getMessage());
}
```

---

## Best Practices Implemented

### SOLID Principles

1. **Single Responsibility**:
   - Each class has one clear purpose
   - `BookingManager` handles bookings only
   - `BookingDataHandler` handles persistence only

2. **Open/Closed**:
   - Open for extension via interfaces
   - Closed for modification via abstract classes
   - New billing strategies can be added without changing existing code

3. **Liskov Substitution**:
   - `SingleRoom`, `DoubleRoom`, `SuiteRoom` interchangeable
   - All implement `Room` contract

4. **Interface Segregation**:
   - `BillingStrategy` has focused interface
   - No unnecessary methods

5. **Dependency Inversion**:
   - `BookingManager` depends on `BillingStrategy` interface
   - Not on concrete implementations

### Code Quality

- ✅ Comprehensive Javadoc comments
- ✅ Meaningful variable names
- ✅ Consistent formatting
- ✅ Error handling at all levels
- ✅ Input validation
- ✅ Thread safety considerations
- ✅ Separation of concerns

---

## Performance Considerations

1. **Lazy Loading**: Bookings loaded only once at startup
2. **Efficient Streams**: Parallel processing capability
3. **Atomic Operations**: Lock-free counters
4. **Concurrent Collections**: Optimized for multi-threaded access
5. **Memory Management**: Proper resource cleanup with try-with-resources

---

## Testing Strategy

Comprehensive JUnit 5 tests cover:
- ✅ Unit tests for all components
- ✅ Integration tests for booking workflow
- ✅ Concurrency tests for thread safety
- ✅ Persistence tests for data integrity
- ✅ Exception handling tests
- ✅ Business logic validation

---

**Document Version**: 1.0  
**Last Updated**: October 2025
