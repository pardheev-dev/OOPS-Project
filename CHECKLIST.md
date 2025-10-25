# ✅ Getting Started Checklist

Use this checklist to successfully run your Hotel Reservation System web application!

---

## 📋 PRE-FLIGHT CHECKLIST

### Step 1: Verify JDK Installation

- [ ] Open PowerShell or Command Prompt
- [ ] Run command: `javac -version`
- [ ] **Expected**: `javac 1.8.x` or higher
- [ ] **If error**: JDK not installed → See Step 2

### Step 2: Install JDK (if needed)

- [ ] Go to: https://www.oracle.com/java/technologies/downloads/
- [ ] Download JDK 8 or newer for Windows
- [ ] Run the installer
- [ ] Note the installation path (e.g., `C:\Program Files\Java\jdk-17`)
- [ ] Add JDK bin to PATH:
  - [ ] Press `Win + X` → "System"
  - [ ] Click "Advanced system settings"
  - [ ] Click "Environment Variables"
  - [ ] Find "Path" under System variables
  - [ ] Click "Edit"
  - [ ] Click "New"
  - [ ] Add: `C:\Program Files\Java\jdk-17\bin` (your path)
  - [ ] Click OK on all dialogs
- [ ] **Close and reopen PowerShell** (important!)
- [ ] Verify: `javac -version` works

### Step 3: Verify Project Files

- [ ] Open File Explorer
- [ ] Navigate to project folder
- [ ] Verify these folders exist:
  - [ ] `src/` folder
  - [ ] `api/` folder
  - [ ] `web/` folder
- [ ] Verify these files exist:
  - [ ] `run-web.ps1`
  - [ ] `run-web.bat`
  - [ ] `web/index.html`
  - [ ] `web/styles.css`
  - [ ] `web/app.js`
  - [ ] `api/HotelAPIServer.java`

---

## 🚀 LAUNCH CHECKLIST

### Step 4: Open Terminal

- [ ] Open PowerShell (recommended) or Command Prompt
- [ ] Navigate to project folder:
  ```powershell
  cd "c:\Users\PARDHEEV\OneDrive\Desktop\KL\SEM-3\OOPS\PROJECT\HotelReservationSystem"
  ```
- [ ] Verify you're in the right folder: `ls` should show `run-web.ps1`

### Step 5: Run the Application

**PowerShell users:**
- [ ] Run: `.\run-web.ps1`

**Command Prompt users:**
- [ ] Run: `run-web.bat`

### Step 6: Watch for Success Messages

You should see:
```
========================================
  Hotel Reservation System - Web App
========================================

[1/4] Cleaning previous build...
[2/4] Compiling Java source files...
[3/4] Compilation successful!
[4/4] Starting web server on http://localhost:8080

========================================
  Server is running!
  Open your browser to: http://localhost:8080
  Press Ctrl+C to stop the server
========================================
```

- [ ] "Cleaning previous build..." ✓
- [ ] "Compiling Java source files..." ✓
- [ ] "Compilation successful!" ✓
- [ ] "Starting web server..." ✓
- [ ] "Server is running!" ✓

**If you see errors, go to TROUBLESHOOTING section below**

### Step 7: Open Your Browser

- [ ] Open Chrome, Firefox, Edge, or Safari
- [ ] In the address bar, type: `http://localhost:8080`
- [ ] Press Enter

### Step 8: Verify Application Loaded

You should see:
- [ ] Beautiful gradient header with "Grand Plaza Hotel"
- [ ] Navigation: Home, Rooms, Bookings, Reports
- [ ] Four statistics cards (Total Rooms, Available, Occupancy, Bookings)
- [ ] Quick Booking form
- [ ] No errors in browser console (Press F12 → Console tab)

---

## 🧪 TESTING CHECKLIST

### Test 1: Dashboard Statistics

- [ ] Statistics cards show numbers (not 0s or "Loading...")
- [ ] Total Rooms: Should show 10
- [ ] Available Rooms: Should show 7-10
- [ ] Occupancy Rate: Should show percentage
- [ ] Total Bookings: Should show number

### Test 2: Quick Booking

- [ ] Customer dropdown has options
- [ ] Room Type dropdown works
- [ ] Can select check-in date
- [ ] Can select check-out date
- [ ] Click "Book Now"
- [ ] See success toast notification (green)
- [ ] Statistics update

### Test 3: Rooms Section

- [ ] Click "Rooms" in navigation
- [ ] See room cards displayed
- [ ] Each card shows room number, type, price
- [ ] Green "Available" or red "Occupied" badge visible
- [ ] Try clicking filter buttons
- [ ] Rooms filter correctly

### Test 4: Bookings Section

- [ ] Click "Bookings" in navigation
- [ ] See bookings table
- [ ] Click "New Booking" button
- [ ] Modal dialog opens
- [ ] Fill form and submit
- [ ] Booking appears in table
- [ ] Try cancelling a booking
- [ ] Booking status changes to "Cancelled"

### Test 5: Reports Section

- [ ] Click "Reports" in navigation
- [ ] Click "Generate Report" button
- [ ] See three report sections:
  - [ ] Occupancy Statistics
  - [ ] Revenue Information
  - [ ] Room Type Distribution
- [ ] Data looks reasonable

### Test 6: Responsive Design

- [ ] Resize browser window
- [ ] Layout adapts smoothly
- [ ] No horizontal scrollbar (unless very narrow)
- [ ] Navigation remains accessible
- [ ] Cards stack vertically on narrow screens

### Test 7: Mobile Testing (Optional)

- [ ] Find computer's IP: `ipconfig` → IPv4 Address
- [ ] On phone, open browser
- [ ] Go to: `http://YOUR-IP:8080`
- [ ] App loads on mobile
- [ ] Touch interactions work
- [ ] Forms are usable
- [ ] Navigation works

---

## ❌ TROUBLESHOOTING CHECKLIST

### Problem: "javac is not recognized"

- [ ] JDK installed (not just JRE)
- [ ] JDK bin folder in PATH
- [ ] PowerShell/CMD restarted after PATH change
- [ ] Try: `where javac` (should show path)
- [ ] If still fails: Install JDK again, ensure PATH is correct

### Problem: "Port 8080 already in use"

- [ ] Check what's using port:
  ```powershell
  netstat -ano | findstr :8080
  ```
- [ ] Kill the process or change port in code
- [ ] Restart application

### Problem: Compilation Errors

- [ ] All source files present?
- [ ] Correct folder structure?
- [ ] Check error message for specific file
- [ ] Look at line number mentioned
- [ ] Fix syntax error or restore file

### Problem: "Failed to load rooms" or connection errors

- [ ] Server actually running?
- [ ] Check terminal for error messages
- [ ] Using `http://localhost:8080` (not file://)
- [ ] Check browser console (F12)
- [ ] Try restarting server

### Problem: Blank page

- [ ] Using correct URL: `http://localhost:8080`
- [ ] Server is running
- [ ] Check browser console for errors (F12)
- [ ] Try hard refresh: `Ctrl + Shift + R`
- [ ] Check network tab (F12 → Network)

### Problem: Styling looks wrong

- [ ] Hard refresh: `Ctrl + Shift + R`
- [ ] Check if `styles.css` loaded (Network tab)
- [ ] Using modern browser (Chrome, Firefox, Edge, Safari)
- [ ] Clear browser cache

---

## 📚 DOCUMENTATION CHECKLIST

Read these files for more help:

- [ ] `WEB-APP-SUMMARY.md` - Complete overview
- [ ] `README-WEB.md` - Full documentation
- [ ] `QUICKSTART-WEB.md` - Step-by-step guide
- [ ] `TROUBLESHOOTING.md` - Problem solving
- [ ] `VISUAL-GUIDE.md` - What the app looks like

---

## 🎯 SUCCESS CRITERIA

You've successfully set up the application if:

✅ **Backend**
- [ ] Server compiles without errors
- [ ] Server starts on port 8080
- [ ] No Java exceptions in terminal
- [ ] API endpoints respond (test: http://localhost:8080/api/health)

✅ **Frontend**
- [ ] Beautiful gradient interface loads
- [ ] All four sections accessible (Home, Rooms, Bookings, Reports)
- [ ] Statistics display real data
- [ ] Forms work and submit successfully
- [ ] No JavaScript errors in console

✅ **Integration**
- [ ] Frontend fetches data from backend
- [ ] Bookings can be created
- [ ] Bookings can be cancelled
- [ ] Reports generate correctly
- [ ] Toast notifications appear

✅ **User Experience**
- [ ] Interface is responsive
- [ ] Navigation is smooth
- [ ] Hover effects work
- [ ] Animations are smooth
- [ ] Forms validate input

---

## 🎓 LEARNING CHECKLIST

Understand these concepts:

**Backend**
- [ ] HTTP server creation
- [ ] REST API endpoints
- [ ] Request/Response handling
- [ ] JSON serialization
- [ ] CORS configuration
- [ ] Static file serving
- [ ] Thread-safe operations

**Frontend**
- [ ] HTML5 structure
- [ ] CSS Grid and Flexbox
- [ ] Responsive design
- [ ] JavaScript Fetch API
- [ ] Async/await patterns
- [ ] DOM manipulation
- [ ] Event handling

**Architecture**
- [ ] MVC pattern
- [ ] Frontend-Backend separation
- [ ] REST API design
- [ ] State management
- [ ] Data persistence

**OOP & Design Patterns**
- [ ] Factory Pattern
- [ ] Strategy Pattern
- [ ] Inheritance
- [ ] Polymorphism
- [ ] Encapsulation

---

## 📝 CUSTOMIZATION CHECKLIST

Want to personalize it? Try:

- [ ] Change hotel name in `web/index.html`
- [ ] Modify colors in `web/styles.css` (`:root` section)
- [ ] Add more rooms in sample data
- [ ] Change port number (in `HotelAPIServer.java` and `app.js`)
- [ ] Add new features
- [ ] Modify pricing
- [ ] Add room images
- [ ] Create new reports

---

## 🏆 FINAL CHECKLIST

Before showing off your project:

- [ ] Application runs without errors
- [ ] All features work correctly
- [ ] Interface looks professional
- [ ] Data persists between restarts
- [ ] Tested on multiple browsers
- [ ] Tested responsive design
- [ ] Read all documentation
- [ ] Understand the code
- [ ] Can explain how it works
- [ ] Ready to demo! 🎉

---

## 📞 QUICK COMMANDS REFERENCE

| Task | Command |
|------|---------|
| **Check JDK** | `javac -version` |
| **Check Java** | `java -version` |
| **Navigate to project** | `cd "c:\Users\PARDHEEV\OneDrive\Desktop\KL\SEM-3\OOPS\PROJECT\HotelReservationSystem"` |
| **Run app (PowerShell)** | `.\run-web.ps1` |
| **Run app (CMD)** | `run-web.bat` |
| **Check environment** | `.\setup-check.ps1` |
| **Stop server** | `Ctrl + C` |
| **Open browser** | `http://localhost:8080` |
| **Check port usage** | `netstat -ano \| findstr :8080` |
| **Find IP address** | `ipconfig` |

---

## 🎉 COMPLETION

Once you've checked all boxes above:

**🏆 CONGRATULATIONS! 🏆**

You have successfully:
- ✅ Installed and configured Java development environment
- ✅ Compiled a full-stack web application
- ✅ Started a REST API server
- ✅ Accessed a beautiful modern web interface
- ✅ Created a working Hotel Reservation System

**Your project is READY! 🚀**

---

**Now go show it off! Share it with friends, professors, or potential employers!**

**Made with ❤️ - Happy Coding! 🎨💻✨**
