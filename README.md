# Hotel Reservation System

A comprehensive Java-based Hotel Reservation & Booking Application demonstrating advanced Object-Oriented Programming (OOP) principles, design patterns, and software engineering best practices.

## 📋 Project Overview

This system allows users (customers and admins) to:
- Search and book hotel rooms
- Handle billing with multiple strategies (Standard and Seasonal Discount)
- Cancel bookings safely under concurrent requests
- Persist booking data using serialization
- Generate comprehensive reports using Java Streams API

## 🏗️ Architecture & Design

### Core Features
- **Modular Design**: Well-organized package structure
- **OOP Principles**: Encapsulation, Inheritance, Polymorphism, Abstraction
- **Design Patterns**: Factory Pattern, Strategy Pattern
- **Thread Safety**: Synchronized booking operations
- **Data Persistence**: Serialization-based file storage
- **Stream Processing**: Modern Java Streams for reporting
- **Exception Handling**: Custom exceptions and validation
- **Unit Testing**: Comprehensive JUnit 5 test suite

## 📁 Project Structure

```
HotelReservationSystem/
│
├── src/
│   ├── model/
│   │   ├── Hotel.java                  # Hotel management
│   │   ├── Room.java                   # Abstract room class
│   │   ├── SingleRoom.java             # Single room implementation
│   │   ├── DoubleRoom.java             # Double room implementation
│   │   ├── SuiteRoom.java              # Suite room implementation
│   │   ├── Customer.java               # Customer entity
│   │   └── Booking.java                # Booking entity
│   │
│   ├── manager/
│   │   └── BookingManager.java         # Core booking logic (thread-safe)
│   │
│   ├── factory/
│   │   └── RoomFactory.java            # Factory pattern for room creation
│   │
│   ├── strategy/
│   │   ├── BillingStrategy.java        # Billing strategy interface
│   │   ├── PerNightBilling.java        # Standard billing
│   │   └── SeasonalDiscountBilling.java # Seasonal discount billing
│   │
│   ├── persistence/
│   │   ├── BookingDataHandler.java     # Serialization handler
│   │   └── RoomNotAvailableException.java # Custom exception
│   │
│   └── Main.java                        # Command-line interface
│
├── test/
│   └── BookingManagerTest.java         # JUnit 5 test suite
│
├── diagrams/
│   ├── UseCaseDiagram.png              # Use case diagram
│   ├── Flowchart.png                   # System flowchart
│   ├── ClassDiagram.png                # Class diagram
│   └── ERDiagram.png                   # Entity-relationship diagram
│
├── generate_diagrams.py                # UML diagram generator script
└── README.md                           # This file
```

## 🎯 Design Patterns Implemented

### 1. Factory Pattern (RoomFactory)
Creates room objects dynamically based on type:
```java
Room room = RoomFactory.createRoom("Single", 101);
Room customRoom = RoomFactory.createRoom("Double", 201, 175.0);
```

### 2. Strategy Pattern (BillingStrategy)
Flexible billing calculation:
- **PerNightBilling**: Standard rate per day
- **SeasonalDiscountBilling**: 20% discount for off-season months

```java
BillingStrategy strategy = new SeasonalDiscountBilling();
bookingManager.setBillingStrategy(strategy);
```

## 🔧 Technical Requirements

- **JDK**: 17 or higher
- **Testing**: JUnit 5
- **Diagram Generation**: Python 3.x with graphviz

## 🚀 Getting Started

### Compilation

```bash
# Navigate to project directory
cd HotelReservationSystem

# Compile all source files
javac -d bin -sourcepath src src/**/*.java src/*.java
```

### Running the Application

```bash
# Run the main application
java -cp bin Main
```

### Running Tests

```bash
# Compile tests (with JUnit 5)
javac -d bin -cp "bin;junit-platform-console-standalone.jar" test/*.java

# Run tests
java -jar junit-platform-console-standalone.jar --class-path bin --scan-class-path
```

### Generating UML Diagrams

```bash
# Install required Python package
pip install graphviz

# Note: Also install Graphviz system package from https://graphviz.org/download/

# Generate diagrams
python generate_diagrams.py
```

## 💡 Key Features Demonstration

### 1. Room Booking (Thread-Safe)

```java
Customer customer = new Customer(1, "John Doe", "john@email.com", "555-0101");
Room room = RoomFactory.createRoom("Suite", 301);
LocalDate checkIn = LocalDate.now().plusDays(1);
LocalDate checkOut = LocalDate.now().plusDays(3);

Booking booking = bookingManager.bookRoom(customer, room, checkIn, checkOut);
```

### 2. Concurrent Booking Safety

The system handles multiple simultaneous booking requests:
- Synchronized methods prevent race conditions
- Only one thread can book a specific room
- Thread-safe collections (ConcurrentHashMap)

### 3. Report Generation with Streams

```java
String report = bookingManager.generateReport();
// Provides:
// - Total revenue
// - Revenue by room type
// - Occupancy statistics
// - Most active customers
```

### 4. Data Persistence

```java
// Automatic save/load using serialization
BookingDataHandler handler = new BookingDataHandler();
handler.saveBookings(bookings);
List<Booking> loaded = handler.loadBookings();
```

## 📊 UML Diagrams

The project includes automatically generated diagrams:

1. **Use Case Diagram**: Shows interactions between actors (Customer, Admin) and system use cases
2. **Class Diagram**: Displays class relationships, inheritance, and design patterns
3. **Flowchart**: Illustrates the booking process flow
4. **ER Diagram**: Shows database entity relationships

## 🧪 Testing Coverage

Comprehensive JUnit 5 tests cover:
- ✅ Factory pattern room creation
- ✅ Billing strategy calculations
- ✅ Booking operations (create, cancel)
- ✅ Thread safety and concurrency
- ✅ Data persistence (save/load)
- ✅ Report generation with Streams
- ✅ Exception handling
- ✅ Hotel occupancy calculations

## 🎮 Command-Line Interface

The Main class provides an interactive menu:

```
========== MAIN MENU ==========
1. View Available Rooms
2. Create Booking
3. View All Bookings
4. Cancel Booking
5. View Reports
6. Add Customer
7. View Customers
8. Change Billing Strategy
9. Test Concurrent Booking
0. Exit
===============================
```

## 🔒 Exception Handling

Custom exceptions ensure robust error handling:
- `RoomNotAvailableException`: Thrown when attempting to book unavailable rooms
- Validation for date ranges, null checks, and business rules
- Graceful error messages for user feedback

## 📈 Performance Features

- **Thread-Safe Operations**: Synchronized methods for concurrent access
- **Efficient Collections**: ConcurrentHashMap for thread-safe storage
- **Atomic Counters**: AtomicInteger for ID generation
- **Stream API**: Optimized reporting using parallel streams

## 🔄 Future Enhancements

Potential extensions:
- JavaFX GUI interface
- Spring Boot REST API
- Database integration (JPA/Hibernate)
- Payment gateway integration
- Email notification system
- Advanced search filters
- Loyalty program

## 📝 SOLID Principles Applied

- **S**ingle Responsibility: Each class has one clear purpose
- **O**pen/Closed: Extensible through interfaces (BillingStrategy)
- **L**iskov Substitution: Room subclasses are interchangeable
- **I**nterface Segregation: Focused interfaces
- **D**ependency Inversion: Depends on abstractions (BillingStrategy)

## 👥 Authors

Hotel Reservation System Development Team

## 📄 License

Educational project for demonstrating OOP concepts and design patterns.

## 🙏 Acknowledgments

- Design patterns from Gang of Four
- Java best practices from Oracle documentation
- JUnit 5 testing framework
- Graphviz for diagram generation

---

**Version**: 1.0  
**Last Updated**: October 2025  
**Status**: ✅ Complete and Fully Functional
