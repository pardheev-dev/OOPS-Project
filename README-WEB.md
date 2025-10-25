# 🏨 Hotel Reservation System - Web Application

A modern, full-stack Hotel Reservation System with a beautiful responsive frontend and robust Java backend REST API.

## 🌟 Features

### Frontend (Web Interface)
- **Modern & Responsive Design** - Works perfectly on desktop, tablet, and mobile
- **Real-time Dashboard** - Live statistics on rooms, bookings, and occupancy
- **Interactive Room Browser** - Filter and view available rooms with detailed information
- **Quick Booking** - Fast booking directly from the dashboard
- **Booking Management** - View, create, and cancel bookings
- **Analytics Reports** - Comprehensive reports on hotel operations
- **Beautiful UI** - Gradient colors, smooth animations, and intuitive navigation

### Backend (REST API)
- **RESTful API** - Clean HTTP endpoints for all operations
- **Thread-Safe** - Concurrent booking handling with synchronized methods
- **CORS Enabled** - Cross-origin requests supported
- **Static File Serving** - Serves HTML/CSS/JavaScript frontend
- **JSON Responses** - Structured data for easy integration

## 🚀 Quick Start

### Prerequisites

**IMPORTANT:** You need JDK (Java Development Kit), not just JRE!

1. **Check if you have JDK:**
   ```powershell
   javac -version
   ```
   
   If you see "javac is not recognized", you need to install JDK.

2. **Install JDK:**
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - OR download OpenJDK from: https://adoptium.net/
   - Install JDK 8 or newer
   - Add JDK's `bin` folder to your PATH environment variable
   - Restart your terminal/PowerShell

### Running the Web Application

**Option 1: Using PowerShell (Recommended)**
```powershell
.\run-web.ps1
```

**Option 2: Using Command Prompt**
```cmd
run-web.bat
```

The script will:
1. ✅ Check for JDK
2. ✅ Clean previous builds
3. ✅ Compile all Java files
4. ✅ Start the web server on port 8080

### Accessing the Application

Once the server starts, open your web browser to:

```
http://localhost:8080
```

You should see the beautiful Hotel Reservation System interface! 🎉

## 📂 Project Structure

```
HotelReservationSystem/
├── api/
│   └── HotelAPIServer.java       # REST API backend server
├── src/
│   └── com/hotel/
│       ├── *.java                # Core domain models
│       ├── factory/              # Room Factory pattern
│       ├── strategy/             # Billing strategies
│       ├── persistence/          # Data persistence
│       ├── exceptions/           # Custom exceptions
│       └── manager/              # Booking manager
├── web/
│   ├── index.html                # Main web interface
│   ├── styles.css                # Modern CSS styling
│   └── app.js                    # Frontend JavaScript logic
├── run-web.bat                   # Windows launcher
├── run-web.ps1                   # PowerShell launcher
└── README-WEB.md                 # This file
```

## 🎨 Web Interface Sections

### 1. Home Dashboard
- **Real-time Statistics**: Total rooms, available rooms, occupancy rate, total bookings
- **Quick Booking Form**: Book a room instantly from the homepage
- **Beautiful Hero Section**: Welcoming interface with gradient design

### 2. Rooms
- **Room Browser**: View all rooms with detailed information
- **Smart Filters**: Filter by room type (Single/Double/Suite) or availability
- **Room Cards**: Each room shows type, price, capacity, amenities, and status
- **Visual Status**: Color-coded availability indicators

### 3. Bookings
- **Booking Table**: View all bookings with full details
- **Create Booking**: Modal form for new bookings
- **Cancel Bookings**: Easy cancellation with confirmation
- **Billing Strategy**: Switch between standard and seasonal discount pricing
- **Status Tracking**: Confirmed vs. Cancelled bookings

### 4. Reports
- **Occupancy Statistics**: Detailed room occupancy analytics
- **Revenue Information**: Total bookings, active/cancelled, revenue
- **Room Distribution**: Breakdown by room type
- **One-Click Generation**: Generate fresh reports on demand

## 🔌 REST API Endpoints

The backend provides the following HTTP endpoints:

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/health` | Server health check |
| GET | `/api/rooms` | Get all rooms |
| GET | `/api/bookings` | Get all bookings |
| GET | `/api/customers` | Get all customers |
| GET | `/api/report` | Generate analytics report |
| POST | `/api/bookings/create` | Create new booking |
| POST | `/api/bookings/cancel` | Cancel a booking |
| GET | `/` | Serve web interface |

### Example API Usage

**Get all rooms:**
```javascript
fetch('http://localhost:8080/api/rooms')
  .then(response => response.json())
  .then(rooms => console.log(rooms));
```

**Create booking:**
```javascript
fetch('http://localhost:8080/api/bookings/create', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({
    customerId: "CUST001",
    roomId: "R101",
    checkInDate: "2025-02-01",
    checkOutDate: "2025-02-05"
  })
})
.then(response => response.json())
.then(result => console.log(result));
```

## 🎯 Key Features Explained

### Thread-Safe Operations
The `BookingManager` uses synchronized methods and `ConcurrentHashMap` to ensure thread-safe booking operations, allowing multiple users to book simultaneously.

### Design Patterns

1. **Factory Pattern** - `RoomFactory` creates different room types
2. **Strategy Pattern** - Swappable billing strategies (Standard, Seasonal Discount)
3. **MVC Architecture** - Clean separation of Model, View (Frontend), and Controller (API)

### Data Persistence
Bookings are automatically saved to `bookings.dat` using Java serialization. Data persists between server restarts.

### Responsive Design
The CSS uses modern flexbox/grid layouts and media queries to adapt perfectly to any screen size.

## 🛠️ Troubleshooting

### Server Won't Start

**Problem:** "javac is not recognized"
- **Solution:** Install JDK (not just JRE) and add to PATH

**Problem:** "Port 8080 already in use"
- **Solution:** Close other applications using port 8080, or modify the port in `HotelAPIServer.java`

**Problem:** Compilation errors
- **Solution:** Make sure all source files are present. Re-download if necessary.

### Frontend Issues

**Problem:** "Failed to load rooms" or connection errors
- **Solution:** Make sure the backend server is running on port 8080

**Problem:** Blank page
- **Solution:** Check browser console for errors. Make sure you're accessing `http://localhost:8080` (not opening the HTML file directly)

### Browser Compatibility

The application works best on modern browsers:
- ✅ Chrome 90+
- ✅ Firefox 88+
- ✅ Edge 90+
- ✅ Safari 14+

## 📱 Mobile Support

The interface is fully responsive and works great on:
- 📱 Smartphones (iOS/Android)
- 📱 Tablets (iPad, Android tablets)
- 💻 Laptops
- 🖥️ Desktop monitors

## 🎨 Customization

### Change Color Scheme
Edit `web/styles.css` and modify CSS variables in `:root`:
```css
:root {
    --primary-color: #2563eb;    /* Change this */
    --gradient: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}
```

### Change Hotel Name
Edit `web/index.html`:
```html
<h1>Your Hotel Name Here</h1>
```

### Change Port
Edit `api/HotelAPIServer.java`:
```java
server = HttpServer.create(new InetSocketAddress(8080), 0); // Change 8080
```

## 📊 Sample Data

The system comes pre-populated with:
- **10 Rooms**: Mix of Single, Double, and Suite rooms
- **5 Customers**: Sample customer accounts
- **Sample Bookings**: Demonstration bookings

## 🔒 Security Notes

This is an educational project. For production use, consider:
- Authentication/Authorization
- HTTPS encryption
- Input validation and sanitization
- SQL injection prevention (if using database)
- Rate limiting
- CSRF protection

## 🎓 Learning Objectives

This project demonstrates:
- ✅ Object-Oriented Programming (OOP) principles
- ✅ Design Patterns (Factory, Strategy)
- ✅ Multi-threading and concurrency
- ✅ RESTful API design
- ✅ Frontend-Backend integration
- ✅ Responsive web design
- ✅ JavaScript async/await patterns
- ✅ HTTP protocol usage
- ✅ JSON data handling

## 📝 License

This is an educational project for learning purposes.

## 🤝 Support

If you encounter issues:
1. Check this README
2. Review the troubleshooting section
3. Check the browser console for errors
4. Verify JDK is properly installed

---

**Enjoy your Hotel Reservation System! 🏨✨**

Made with ❤️ using Java, HTML, CSS, and JavaScript
