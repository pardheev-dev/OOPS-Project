# 🏨 Hotel Reservation System - Quick Start Guide

## React + Java Full Stack Application

### Prerequisites
- ✅ Java JDK 25 (already installed)
- ✅ Java Runtime Environment 8 (already installed)
- ⚠️ Node.js (needs to be installed)

### Step 1: Install Node.js (if not already installed)

Download and install Node.js from: https://nodejs.org/
Recommended version: LTS (Long Term Support)

Verify installation:
```powershell
node --version
npm --version
```

### Step 2: Install React Dependencies

Open PowerShell in the `react-frontend` folder and run:
```powershell
cd react-frontend
npm install
```

This will install:
- React 18.2.0
- React Router DOM 6.20.0
- Axios 1.6.0
- Other dependencies

### Step 3: Start the Backend Server

Open a PowerShell terminal and run:
```powershell
# Navigate to project root
cd "C:\Users\PARDHEEV\OneDrive\Desktop\KL\SEM-3\OOPS\PROJECT\HotelReservationSystem"

# Start the Java backend server
java -cp "bin" api.HotelAPIServer
```

You should see:
```
╔════════════════════════════════════════════════════════╗
║   🏨 HOTEL RESERVATION SYSTEM - WEB SERVER STARTED   ║
╚════════════════════════════════════════════════════════╝

🌐 Server running on: http://localhost:8080
```

**Keep this terminal open!** The backend must stay running.

### Step 4: Start the React Frontend

Open a **NEW** PowerShell terminal and run:
```powershell
cd react-frontend
npm start
```

The React app will:
1. Compile and start the development server
2. Automatically open your browser at http://localhost:3000
3. Hot reload when you make changes to code

### 🎉 You're Ready!

The application should now be running with:
- **Backend**: http://localhost:8080 (Java REST API)
- **Frontend**: http://localhost:3000 (React Application)

## Application Features

### 📊 Dashboard
- View hotel statistics
- See occupancy rates
- Recent bookings overview

### 🛏️ Rooms
- Browse all rooms
- Filter by type and availability
- Search rooms

### 📅 Bookings
- Create new bookings
- View all bookings
- Cancel bookings

### 📈 Reports
- Revenue reports
- Occupancy statistics
- Customer analytics

## Troubleshooting

### Backend Issues

**Error: "Could not find or load main class"**
```powershell
# Make sure you're in the correct directory
cd "C:\Users\PARDHEEV\OneDrive\Desktop\KL\SEM-3\OOPS\PROJECT\HotelReservationSystem"

# Verify bin folder exists
dir bin
```

**Port 8080 already in use**
```powershell
# Find what's using port 8080
netstat -ano | findstr :8080

# Kill the process (replace PID with actual process ID)
taskkill /PID <PID> /F
```

### Frontend Issues

**npm install fails**
```powershell
# Clear npm cache
npm cache clean --force

# Delete node_modules and try again
rm -r node_modules
npm install
```

**Port 3000 already in use**
- The app will ask if you want to use a different port (usually 3001)
- Just press 'Y' to continue

**Cannot connect to backend**
- Make sure backend is running on port 8080
- Check backend terminal for errors
- Try accessing http://localhost:8080/api/health in browser

## Stopping the Application

1. **Stop React Frontend**: Press `Ctrl + C` in the React terminal
2. **Stop Backend**: Press `Ctrl + C` in the Java terminal

## Development Tips

### Making Changes

**Frontend (React):**
- Edit files in `react-frontend/src/`
- Changes auto-reload in browser
- Check browser console for errors (F12)

**Backend (Java):**
- Edit files in `src/`
- Recompile: `javac -source 8 -target 8 -d bin -encoding UTF-8 [files]`
- Restart server

### Viewing API Responses

Open browser and navigate to:
- http://localhost:8080/api/rooms
- http://localhost:8080/api/bookings
- http://localhost:8080/api/customers
- http://localhost:8080/api/reports

## Project Structure

```
HotelReservationSystem/
├── src/                    # Java source files
│   ├── api/               # REST API
│   ├── models/            # Room, Booking, Customer
│   ├── factory/           # Factory Pattern
│   ├── strategy/          # Strategy Pattern
│   └── manager/           # Business Logic
├── bin/                   # Compiled Java classes
├── web/                   # Original vanilla JS frontend
├── react-frontend/        # NEW React frontend
│   ├── src/
│   │   ├── components/   # Header, Footer, Toast
│   │   ├── pages/        # Dashboard, Rooms, Bookings, Reports
│   │   └── services/     # API calls
│   └── package.json
└── QUICK_START.md        # This file
```

## Next Steps

1. ✅ Install Node.js
2. ✅ Run `npm install` in react-frontend
3. ✅ Start backend server
4. ✅ Start React frontend
5. 🎨 Explore the application!

## Need Help?

- Check the detailed README in `react-frontend/README.md`
- Look at the API documentation in backend terminal output
- Review the code comments in source files

---

**Happy Coding! 🚀**
