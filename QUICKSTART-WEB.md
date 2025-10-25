# 🚀 Quick Start Guide - React Web Application

## Prerequisites

Before starting, make sure you have:

1. **Java JDK 8 or higher** - For the backend server
2. **Node.js** - For the React frontend (Download from https://nodejs.org/)

### Check Installation

Open PowerShell and run:

```powershell
# Check Java
java -version
javac -version

# Check Node.js
node --version
npm --version
```

If any of these commands fail, install the missing software.

---

## 🚀 Quick Start (Easiest Method)

### Method 1: Automated Script (Recommended)

Simply double-click:
```
start-web-app.bat
```

Or run in PowerShell:
```powershell
.\start-web-app.ps1
```

This will:
1. ✅ Compile the backend
2. ✅ Install React dependencies (if needed)
3. ✅ Start the backend server (port 8080)
4. ✅ Start the React frontend (port 3000)
5. ✅ Open your browser automatically

---

## 🛠️ Manual Setup

If you prefer to run components separately:

### Step 1: Start Backend Server

Open PowerShell in the project folder:

```powershell
# Compile backend
javac -d bin -sourcepath src src/api/HotelAPIServer.java

# Start server
java -cp bin api.HotelAPIServer
```

You should see:
```
╔════════════════════════════════════════════════════════╗
║   🏨 HOTEL RESERVATION SYSTEM - WEB SERVER STARTED   ║
╚════════════════════════════════════════════════════════╝

✓ Server running on: http://localhost:8080
```

### Step 2: Start React Frontend

Open a **NEW** PowerShell window:

```powershell
cd react-frontend

# Install dependencies (first time only)
npm install

# Start React app
npm start
```

The browser will open automatically at `http://localhost:3000`

---

## 🎨 What You'll See

### Dashboard
- Live statistics: Total rooms, available rooms, bookings count
- Occupancy rate visualization
- Recent bookings table

### Rooms Page
- View all hotel rooms with filters
- Filter by type (Single, Double, Suite)
- Filter by availability
- Search functionality

### Bookings Page
- View all bookings
- Create new bookings
- Cancel existing bookings
- See booking details and amounts

### Reports Page
- Revenue statistics
- Occupancy analytics
- Room type distribution
- Customer information

---

## 🎯 Try These Actions

### 1. View Dashboard
- Click "Dashboard" in the navigation
- See live statistics update
- Check recent bookings

### 2. Browse Rooms
- Click "Rooms" in navigation
- Use filters to find specific rooms
- See room details and prices

### 3. Create a Booking
- Click "Bookings" → "New Booking"
- Select a customer
- Choose a room
- Set check-in and check-out dates
- Click "Create Booking"
- See success notification!

### 4. View Reports
- Click "Reports" in navigation
- See comprehensive analytics
- Click "Refresh Reports" to update

---

## 🛑 Stopping the Application

### If using the automated script:
Press **Ctrl + C** in the terminal window.

### If running separately:
- Press **Ctrl + C** in the backend terminal
- Press **Ctrl + C** in the React terminal

---

## ❗ Troubleshooting

### "javac is not recognized"
- **Problem:** Java JDK not installed or not in PATH
- **Solution:** Install JDK from https://www.oracle.com/java/technologies/downloads/
- Add JDK bin folder to system PATH
- Restart PowerShell

### "node is not recognized"
- **Problem:** Node.js not installed
- **Solution:** Download and install from https://nodejs.org/
- Restart PowerShell

### "Port 8080 already in use"
- **Problem:** Another application is using port 8080
- **Solution:** 
  - Close other applications
  - OR find and kill the process using port 8080:
    ```powershell
    netstat -ano | findstr :8080
    taskkill /PID <PID> /F
    ```

### "Port 3000 already in use"
- **Problem:** Another React app is running
- **Solution:** 
  - Close other React apps
  - OR React will automatically use another port (check the terminal)

### "Failed to load rooms"
- **Problem:** Backend not running or CORS issues
- **Solution:** 
  - Make sure backend is running on port 8080
  - Check browser console for errors
  - Restart both servers

### Blank screen or errors
- **Problem:** Dependencies not installed
- **Solution:** 
  ```powershell
  cd react-frontend
  npm install
  npm start
  ```

---

## 📱 Architecture

```
┌──────────────────┐
│   React App      │  ← Port 3000
│   (Frontend)     │
└────────┬─────────┘
         │ HTTP API calls
         ↓
┌──────────────────┐
│  Java Backend    │  ← Port 8080
│  HotelAPIServer  │
└────────┬─────────┘
         │ Business Logic
         ↓
┌──────────────────┐
│ BookingManager   │
│ RoomFactory      │
│ BillingStrategy  │
└──────────────────┘
```

---

## 🎉 Success Checklist

- ✅ Java JDK installed
- ✅ Node.js installed
- ✅ Backend compiles successfully
- ✅ Backend running on port 8080
- ✅ React frontend running on port 3000
- ✅ Browser opens automatically
- ✅ Can view dashboard
- ✅ Can browse rooms
- ✅ Can create bookings
- ✅ Can view reports

---

## 🆘 Need Help?

1. Check the terminal output for error messages
2. Open browser developer tools (F12) and check Console tab
3. Verify both servers are running
4. Try restarting both servers
5. Check that ports 8080 and 3000 are not blocked by firewall

---

**Enjoy your Hotel Reservation System! 🏨✨**
