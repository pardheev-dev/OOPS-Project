# 🏨 Hotel Reservation System - Web Application

A modern web application for managing hotel reservations with a React frontend and Java backend.

## 🚀 Quick Start

### Windows (Easiest)

Double-click: **`start-web-app.bat`**

That's it! The app will start automatically.

### Manual Start

1. **Start Backend:**
   ```powershell
   javac -d bin -sourcepath src src/api/HotelAPIServer.java
   java -cp bin api.HotelAPIServer
   ```

2. **Start Frontend:**
   ```powershell
   cd react-frontend
   npm install
   npm start
   ```

3. **Open Browser:**
   Navigate to `http://localhost:3000`

## 📋 Requirements

- Java JDK 8 or higher
- Node.js 14 or higher
- npm (comes with Node.js)

## ✨ Features

- 📊 **Dashboard** - View statistics and recent bookings
- 🛏️ **Rooms** - Browse and filter available rooms
- 📅 **Bookings** - Create and manage bookings
- 📈 **Reports** - View analytics and revenue reports

## 🏗️ Architecture

```
Frontend (React)     ←→     Backend (Java)
Port 3000                     Port 8080
```

## 📖 Detailed Instructions

See `QUICKSTART-WEB.md` for complete setup instructions.

## 🛑 Stop the Application

Press `Ctrl + C` in the terminal window.

## ❓ Need Help?

Check `QUICKSTART-WEB.md` for troubleshooting tips.

