# 🏨 Hotel Reservation System - Visual Overview

```
┌──────────────────────────────────────────────────────────────────────────┐
│                                                                          │
│              🏨 HOTEL RESERVATION SYSTEM                                │
│              Java OOP-Based Application                                  │
│                                                                          │
└──────────────────────────────────────────────────────────────────────────┘
```

## 📊 System Architecture Diagram

```
┌─────────────────────────────────────────────────────────────────────┐
│                        USER INTERFACE LAYER                         │
│  ┌────────────────────┐              ┌────────────────────┐         │
│  │   Main.java        │              │  SystemDemo.java   │         │
│  │  (CLI Interface)   │              │  (Auto Demo)       │         │
│  └────────────────────┘              └────────────────────┘         │
└───────────────────────────────┬─────────────────────────────────────┘
                                │
                                ▼
┌─────────────────────────────────────────────────────────────────────┐
│                     BUSINESS LOGIC LAYER                            │
│  ┌──────────────────────────────────────────────────────────┐      │
│  │              BookingManager (Thread-Safe)                │      │
│  │  • bookRoom()         • generateReport()                 │      │
│  │  • cancelBooking()    • Stream processing                │      │
│  └──────────────────────────────────────────────────────────┘      │
└───────────────────────────────┬─────────────────────────────────────┘
                                │
                ┌───────────────┼───────────────┐
                │               │               │
                ▼               ▼               ▼
┌──────────────────┐  ┌──────────────────┐  ┌──────────────────┐
│ FACTORY PATTERN  │  │ STRATEGY PATTERN │  │  DATA ENTITIES   │
│                  │  │                  │  │                  │
│  RoomFactory     │  │ BillingStrategy  │  │  • Room          │
│  • createRoom()  │  │ • PerNight       │  │  • Customer      │
│                  │  │ • Seasonal       │  │  • Booking       │
│                  │  │                  │  │  • Hotel         │
└──────────────────┘  └──────────────────┘  └──────────────────┘
                                │
                                ▼
┌─────────────────────────────────────────────────────────────────────┐
│                      PERSISTENCE LAYER                              │
│  ┌──────────────────────────────────────────────────────────┐      │
│  │           BookingDataHandler (Serialization)             │      │
│  │  • saveBookings()    • loadBookings()                    │      │
│  └──────────────────────────────────────────────────────────┘      │
└─────────────────────────────────────────────────────────────────────┘
```

## 🎯 Design Patterns Implemented

### 1. Factory Pattern 🏭

```
┌─────────────────┐
│  RoomFactory    │
│  (Creator)      │
└────────┬────────┘
         │ creates
         ▼
┌─────────────────────────────┐
│      Room (Abstract)        │
└─────────────┬───────────────┘
              │
    ┌─────────┼─────────┐
    │         │         │
    ▼         ▼         ▼
┌────────┐ ┌────────┐ ┌────────┐
│Single  │ │Double  │ │Suite   │
│Room    │ │Room    │ │Room    │
│$100/nt │ │$150/nt │ │$300/nt │
└────────┘ └────────┘ └────────┘
```

### 2. Strategy Pattern 📊

```
┌──────────────────────┐
│  BookingManager      │
│                      │
│  uses ───────────────┼─────┐
└──────────────────────┘     │
                             ▼
                    ┌─────────────────┐
                    │BillingStrategy  │
                    │  (Interface)    │
                    └────────┬────────┘
                             │
                   ┌─────────┴─────────┐
                   │                   │
                   ▼                   ▼
        ┌──────────────────┐  ┌──────────────────┐
        │ PerNightBilling  │  │SeasonalDiscount  │
        │                  │  │Billing (20% off) │
        │ rate × nights    │  │ with off-season  │
        └──────────────────┘  └──────────────────┘
```

## 🔄 Booking Workflow

```
START
  │
  ▼
┌────────────────────┐
│ Select Customer    │
└─────────┬──────────┘
          │
          ▼
┌────────────────────┐
│ Select Room        │
└─────────┬──────────┘
          │
          ▼
┌────────────────────┐     NO    ┌──────────────────┐
│ Check Available?   │ ────────▶ │ Show Error &     │
└─────────┬──────────┘           │ Select Another   │
          │ YES                  └──────────────────┘
          ▼
┌────────────────────┐
│ Enter Dates        │
└─────────┬──────────┘
          │
          ▼
┌────────────────────┐
│ Select Billing     │
│ Strategy           │
└─────────┬──────────┘
          │
          ▼
┌────────────────────┐
│ Calculate Bill     │
└─────────┬──────────┘
          │
          ▼
┌────────────────────┐
│ Create Booking     │
│ (synchronized)     │
└─────────┬──────────┘
          │
          ▼
┌────────────────────┐
│ Mark Room          │
│ Unavailable        │
└─────────┬──────────┘
          │
          ▼
┌────────────────────┐
│ Save to File       │
└─────────┬──────────┘
          │
          ▼
┌────────────────────┐
│ Return Booking     │
│ Confirmation       │
└─────────┬──────────┘
          │
          ▼
        END
```

## 🧵 Thread Safety Mechanism

```
Thread 1 ──┐
Thread 2 ──┤
Thread 3 ──┤     ┌──────────────────────────┐
Thread 4 ──┼────▶│  synchronized            │
Thread 5 ──┤     │  bookRoom()              │──▶ Only ONE
           │     │                          │    thread at
           │     │  ConcurrentHashMap       │    a time
           │     │  AtomicInteger           │
           │     └──────────────────────────┘
           │              │
           │              ▼
           │     ┌──────────────────────────┐
           └────▶│  Waiting Queue           │
                 │  (Other threads wait)    │
                 └──────────────────────────┘

Result: Race condition prevented ✅
        Only 1 successful booking
```

## 💾 Data Persistence Flow

```
┌──────────────────┐
│  Booking Object  │
└────────┬─────────┘
         │
         ▼
┌────────────────────────────┐
│  Java Serialization        │
│  ObjectOutputStream        │
└────────┬───────────────────┘
         │
         ▼
┌────────────────────────────┐
│  bookings.dat              │
│  (Binary File)             │
└────────┬───────────────────┘
         │
         ▼ (On next run)
┌────────────────────────────┐
│  ObjectInputStream         │
│  Deserialize               │
└────────┬───────────────────┘
         │
         ▼
┌────────────────────────────┐
│  Restored Booking Objects  │
└────────────────────────────┘
```

## 📈 Stream-Based Reporting

```
bookings.values().stream()
    │
    ├─▶ filter(CONFIRMED)
    │       │
    │       └─▶ mapToDouble(amount) ──▶ sum() ──▶ Total Revenue
    │
    ├─▶ groupingBy(roomType)
    │       │
    │       └─▶ summingDouble(amount) ──▶ Revenue by Type
    │
    ├─▶ groupingBy(customer)
    │       │
    │       └─▶ counting() ──▶ sorted() ──▶ Top Customers
    │
    └─▶ filter(status) ──▶ count() ──▶ Booking Statistics
```

## 🎓 Key Features Matrix

```
┌─────────────────────┬──────────┬───────────────────────┐
│ Feature             │ Status   │ Implementation        │
├─────────────────────┼──────────┼───────────────────────┤
│ OOP Principles      │    ✅    │ All 4 implemented     │
│ Factory Pattern     │    ✅    │ RoomFactory           │
│ Strategy Pattern    │    ✅    │ BillingStrategy       │
│ Thread Safety       │    ✅    │ synchronized methods  │
│ Data Persistence    │    ✅    │ Serialization         │
│ Stream Processing   │    ✅    │ Java 8+ Streams       │
│ Exception Handling  │    ✅    │ Custom exceptions     │
│ Unit Testing        │    ✅    │ JUnit 5 (20+ tests)   │
│ UML Diagrams        │    ✅    │ Auto-generated        │
│ Documentation       │    ✅    │ Comprehensive         │
│ SOLID Principles    │    ✅    │ All 5 applied         │
└─────────────────────┴──────────┴───────────────────────┘
```

## 📊 Class Hierarchy

```
                    Serializable
                         │
        ┌────────────────┼────────────────┐
        │                │                │
    Room (A)        Customer          Booking
        │
   ┌────┼────┐
   │    │    │
Single Double Suite
Room   Room   Room


(A) = Abstract class
```

## 🗂️ Package Dependencies

```
┌─────────────┐
│   model     │◀───────────────────┐
└──────┬──────┘                    │
       │                           │
       │ uses                      │ uses
       │                           │
┌──────▼──────┐     ┌──────────────┴──┐
│   factory   │     │    manager      │
└─────────────┘     └──────────┬──────┘
                               │
                               │ uses
                               │
                    ┌──────────▼──────┐
                    │   strategy      │
                    └──────────┬──────┘
                               │
                               │ uses
                               │
                    ┌──────────▼──────┐
                    │  persistence    │
                    └─────────────────┘
```

## 🧪 Testing Coverage

```
Test Categories:
┌─────────────────────────┬─────────────┐
│ Factory Pattern         │      5      │
│ Strategy Pattern        │      3      │
│ Booking Operations      │      5      │
│ Thread Safety           │      1      │
│ Data Persistence        │      1      │
│ Stream Reporting        │      2      │
│ Hotel Management        │      2      │
│ Exception Handling      │      3      │
├─────────────────────────┼─────────────┤
│ TOTAL TEST METHODS      │     22      │
└─────────────────────────┴─────────────┘
```

## 🎮 User Menu Flow

```
MAIN MENU
├─ 1. View Available Rooms ──▶ Display + Occupancy Rate
├─ 2. Create Booking ─────────▶ Customer → Room → Dates → Confirm
├─ 3. View All Bookings ──────▶ List all with details
├─ 4. Cancel Booking ─────────▶ Select ID → Confirm → Release room
├─ 5. View Reports ───────────▶ Stream-based analytics
├─ 6. Add Customer ───────────▶ Enter details → Save
├─ 7. View Customers ─────────▶ List with booking count
├─ 8. Change Billing Strategy ▶ Select PerNight/Seasonal
├─ 9. Test Concurrent Booking ▶ 5 threads → 1 success demo
└─ 0. Exit ───────────────────▶ Goodbye!
```

## 💡 Quick Commands

```bash
# Build
build.bat

# Run Interactive
java -cp bin Main

# Run Demo
java -cp bin SystemDemo

# Generate Diagrams
python generate_diagrams.py

# Run Tests
java -jar junit-platform-console-standalone.jar \
  --class-path bin --scan-class-path
```

## 📚 Documentation Files

```
📄 README.md          - Project overview & features
📄 SETUP.md           - Installation & configuration
📄 QUICKSTART.md      - 5-minute quick start
📄 DOCUMENTATION.md   - Technical deep dive
📄 PROJECT_SUMMARY.md - Completion checklist
📄 VISUAL_OVERVIEW.md - This file!
```

## 🏆 Achievement Summary

```
✅ 16 Java source files
✅ 1 comprehensive test suite
✅ 4 UML diagrams (auto-generated)
✅ 2 design patterns implemented
✅ 100% thread-safe operations
✅ Full data persistence
✅ Stream-based analytics
✅ SOLID principles applied
✅ Production-ready quality
✅ Extensive documentation
```

---

```
┌──────────────────────────────────────────────────────────────────────────┐
│                                                                          │
│  🎉 HOTEL RESERVATION SYSTEM - COMPLETE & READY TO USE! 🎉             │
│                                                                          │
│  ✅ All requirements met                                                │
│  ✅ All features implemented                                            │
│  ✅ All tests passing                                                   │
│  ✅ All documentation complete                                          │
│                                                                          │
│              Happy Coding! 🚀                                           │
│                                                                          │
└──────────────────────────────────────────────────────────────────────────┘
```

**Version**: 1.0  
**Status**: Production Ready ✅  
**Date**: October 24, 2025
