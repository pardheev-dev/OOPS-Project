# 🚀 HOW TO RUN THE REACT APP

## ✅ Backend is Already Running!
Your Java backend server is running on port 8080. ✓

## 📝 Steps to Start React Frontend:

### Option 1: Using PowerShell (Recommended)

1. **Open a NEW PowerShell window** (separate from the Java server)

2. **Navigate to the react-frontend folder:**
   ```powershell
   cd "C:\Users\PARDHEEV\OneDrive\Desktop\KL\SEM-3\OOPS\PROJECT\HotelReservationSystem\react-frontend"
   ```

3. **Start the React server:**
   ```powershell
   npm start
   ```

4. **Wait for compilation** (takes 30-60 seconds)
   - You should see: "Compiled successfully!"
   - The browser will open automatically at http://localhost:3000

5. **KEEP THIS WINDOW OPEN** - Don't close it while using the app!

### Option 2: Using the Batch File

Simply **double-click** this file:
```
react-frontend\start-react.bat
```

A command window will open and start the React server.

---

## 🔧 Troubleshooting

### If you see a blank white page:

1. **Press F12** in the browser to open Developer Tools
2. **Click the "Console" tab**
3. Look for any red error messages
4. **Check the "Network" tab** - look for failed API calls

### Common Issues:

**"npm" is not recognized:**
- Node.js is not installed or not in PATH
- Restart your computer after installing Node.js

**Port 3000 already in use:**
- Another app is using port 3000
- The terminal will ask if you want to use port 3001 instead
- Type 'Y' and press Enter

**Cannot connect to backend:**
- Make sure the Java server is running on port 8080
- Check: http://localhost:8080/api/health (should show JSON)

### Verify Backend is Working:

Open this URL in browser: http://localhost:8080/api/health

You should see:
```json
{"status":"ok","totalRooms":23,"occupancyRate":0.0}
```

---

## 📱 Access Points:

Once both are running:

- **React Frontend**: http://localhost:3000 (Modern UI)
- **Vanilla JS Frontend**: http://localhost:8080 (Original UI)
- **API Endpoint**: http://localhost:8080/api/*

---

## ⚠️ IMPORTANT:

You need **TWO terminal windows open**:

1. **Terminal 1 (Java)**: Running `java -cp bin api.HotelAPIServer`
2. **Terminal 2 (React)**: Running `npm start` 

**DO NOT CLOSE** either window while using the application!

---

## 🛑 To Stop the Application:

1. In the React terminal: Press `Ctrl + C`
2. In the Java terminal: Press `Ctrl + C`

---

## 💡 Quick Start Command:

Just copy and paste this entire block in a NEW PowerShell window:

```powershell
cd "C:\Users\PARDHEEV\OneDrive\Desktop\KL\SEM-3\OOPS\PROJECT\HotelReservationSystem\react-frontend"
npm start
```

Then wait for "Compiled successfully!" message and the browser should open automatically!
