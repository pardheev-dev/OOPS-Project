# Hotel Reservation System - Quick Start Guide

## 🚀 5-Minute Quick Start

### Step 1: Verify Prerequisites (1 minute)

```bash
java -version
```
Expected: Java 17 or higher

### Step 2: Build the Project (1 minute)

**Windows (PowerShell/CMD):**
```cmd
build.bat
```

**Alternative (Manual):**
```bash
javac -d bin -encoding UTF-8 src/model/*.java src/factory/*.java src/strategy/*.java src/persistence/*.java src/manager/*.java src/Main.java
```

### Step 3: Run the Application (2 minutes)

```bash
java -cp bin Main
```

### Step 4: Try Basic Operations (1+ minutes)

1. **View Available Rooms** - Select option `1`
2. **Create a Booking** - Select option `2`
   - Choose a customer (1-3)
   - Select an available room
   - Enter dates (format: yyyy-MM-dd, e.g., 2025-10-25)
3. **View Bookings** - Select option `3`
4. **Generate Reports** - Select option `5`

---

## 📖 Feature Tour

### Run the Complete Demo

Instead of the interactive menu, you can run an automated demonstration:

```bash
# Compile demo
javac -cp bin -d bin -encoding UTF-8 src/SystemDemo.java

# Run demo
java -cp bin SystemDemo
```

This demonstrates:
- ✅ Factory Pattern
- ✅ Strategy Pattern
- ✅ Booking Operations
- ✅ Stream Reporting
- ✅ Concurrent Booking
- ✅ Data Persistence

---

## 🎯 Common Tasks

### Task 1: Create a Booking with Seasonal Discount

1. Start the application
2. Select `8` - Change Billing Strategy
3. Choose `2` - Seasonal Discount
4. Select `2` - Create Booking
5. Follow prompts

**Note**: Discount applies for bookings in January, February, June, July, or August.

### Task 2: Test Concurrent Booking

1. Start the application
2. Select `9` - Test Concurrent Booking
3. Observe that only 1 of 10 threads successfully books the room

### Task 3: View Analytics Report

1. Start the application
2. Create several bookings (option `2`)
3. Select `5` - View Reports
4. See comprehensive analytics:
   - Total revenue
   - Revenue by room type
   - Top customers
   - Booking statistics

### Task 4: Generate UML Diagrams

```bash
# Install Python package (one-time)
pip install graphviz

# Generate diagrams
python generate_diagrams.py
```

View generated diagrams in `diagrams/` folder:
- UseCaseDiagram.png
- ClassDiagram.png
- Flowchart.png
- ERDiagram.png

---

## 🧪 Running Tests

### Compile Tests

```bash
javac -d bin -cp "bin;junit-platform-console-standalone-1.10.1.jar" test/BookingManagerTest.java
```

### Run Tests

```bash
java -jar junit-platform-console-standalone-1.10.1.jar --class-path bin --scan-class-path
```

**Expected Output**: All tests should pass ✅

---

## 🎓 Learning the Code

### Start Here - Main Entry Points

1. **Main.java** - Command-line interface
   - See how the system works
   - User interaction examples

2. **SystemDemo.java** - Feature demonstrations
   - Learn each feature in isolation
   - See best practices

3. **BookingManagerTest.java** - Test examples
   - Understand expected behavior
   - See edge cases handled

### Design Patterns to Study

1. **Factory Pattern**
   - File: `src/factory/RoomFactory.java`
   - Creates objects without specifying exact class
   - Benefits: Loose coupling, easy extensibility

2. **Strategy Pattern**
   - Files: `src/strategy/*.java`
   - Runtime algorithm selection
   - Benefits: Flexible behavior, Open/Closed Principle

### Key Classes to Understand

| Class | Purpose | Key Methods |
|-------|---------|-------------|
| `BookingManager` | Core business logic | `bookRoom()`, `cancelBooking()`, `generateReport()` |
| `Room` | Abstract room class | `getRoomDetails()` |
| `Booking` | Reservation entity | `getNumberOfNights()` |
| `Hotel` | Room collection | `getAvailableRooms()`, `getOccupancyRate()` |

---

## 💡 Sample Scenarios

### Scenario 1: Weekend Getaway

```
Customer: John Doe
Room: Suite (ID: 301)
Check-in: 2025-11-01 (Friday)
Check-out: 2025-11-03 (Sunday)
Strategy: Per Night Billing
Expected: 2 nights × $300 = $600
```

### Scenario 2: Off-Season Deal

```
Customer: Jane Smith
Room: Double (ID: 201)
Check-in: 2025-01-15 (January - off-season)
Check-out: 2025-01-18
Strategy: Seasonal Discount Billing
Calculation: 3 nights × $150 × 0.8 (20% off) = $360
Savings: $90
```

### Scenario 3: Business Trip

```
Customer: Bob Wilson
Room: Single (ID: 101)
Check-in: 2025-12-10
Check-out: 2025-12-15
Strategy: Per Night Billing
Expected: 5 nights × $100 = $500
```

---

## 🔍 Troubleshooting Quick Fixes

### Issue: "Cannot find symbol" during compilation

**Fix**: Compile in correct order:
```bash
javac -d bin src/model/*.java
javac -cp bin -d bin src/factory/*.java
javac -cp bin -d bin src/strategy/*.java
javac -cp bin -d bin src/persistence/*.java
javac -cp bin -d bin src/manager/*.java
javac -cp bin -d bin src/Main.java
```

### Issue: "NoClassDefFoundError" when running

**Fix**: Ensure you're using the classpath:
```bash
java -cp bin Main
```

### Issue: Date format error

**Fix**: Use format `yyyy-MM-dd` (e.g., 2025-10-25, not 10/25/2025)

### Issue: Room not available

**Cause**: Room already booked or test data issues

**Fix**: 
1. Restart application (resets data)
2. OR cancel existing booking first
3. OR choose a different room

---

## 📚 Next Steps

1. ✅ Run the application successfully
2. ✅ Create and cancel bookings
3. ✅ Try different billing strategies
4. ✅ Generate and view reports
5. ✅ Run the SystemDemo
6. ✅ Study the design patterns
7. ✅ Run JUnit tests
8. ✅ Generate UML diagrams
9. ✅ Read the technical documentation
10. ✅ Extend with your own features!

---

## 🎯 Extension Ideas

Try implementing these features:
- [ ] Add search by date range
- [ ] Implement loyalty points
- [ ] Add payment processing
- [ ] Create GUI with JavaFX
- [ ] Add database integration
- [ ] Implement REST API
- [ ] Add email notifications
- [ ] Create admin dashboard

---

## 📞 Getting Help

1. **Read Documentation**:
   - `README.md` - Project overview
   - `SETUP.md` - Detailed setup instructions
   - `DOCUMENTATION.md` - Technical details

2. **Check Examples**:
   - `Main.java` - Usage examples
   - `SystemDemo.java` - Feature demonstrations
   - `BookingManagerTest.java` - Test cases

3. **Review Code**:
   - All classes have Javadoc comments
   - Methods include inline documentation
   - Examples in comments

---

**Ready to start?** Run `build.bat` and explore! 🚀

**Happy Coding!** 💻
