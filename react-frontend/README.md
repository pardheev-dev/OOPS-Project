# Hotel Reservation System - React Frontend

A modern, responsive React application for managing hotel reservations, integrated with a Java REST API backend.

## Features

- **Dashboard**: Overview of hotel statistics, occupancy rates, and recent bookings
- **Rooms Management**: Browse and filter available rooms by type and availability
- **Bookings Management**: Create new bookings and manage existing ones
- **Reports**: Comprehensive business reports including revenue, occupancy, and customer statistics

## Technologies Used

- React 18.2.0
- React Router 6.20.0
- Axios 1.6.0
- Modern CSS with CSS Variables
- Responsive Design

## Prerequisites

- Node.js (version 14 or higher)
- npm (comes with Node.js)
- Java backend server running on `http://localhost:8080`

## Installation

1. Navigate to the react-frontend directory:
   ```bash
   cd react-frontend
   ```

2. Install dependencies:
   ```bash
   npm install
   ```

## Running the Application

### Important: Start Backend First

**Before starting the React frontend, make sure the Java backend server is running:**

1. Open a terminal in the HotelReservationSystem root directory
2. Start the backend server:
   ```bash
   java -cp "bin" api.HotelAPIServer
   ```
3. Wait for the message: "Server running on: http://localhost:8080"

### Start React Frontend

Once the backend is running, open a **new terminal** and start the React app:

```bash
cd react-frontend
npm start
```

The application will automatically open in your browser at `http://localhost:3000`

## Project Structure

```
react-frontend/
├── public/
│   └── index.html          # HTML template
├── src/
│   ├── components/         # Reusable components
│   │   ├── Header.js
│   │   ├── Header.css
│   │   ├── Footer.js
│   │   ├── Footer.css
│   │   ├── Toast.js
│   │   └── Toast.css
│   ├── pages/              # Page components
│   │   ├── Dashboard.js
│   │   ├── Dashboard.css
│   │   ├── Rooms.js
│   │   ├── Rooms.css
│   │   ├── Bookings.js
│   │   ├── Bookings.css
│   │   ├── Reports.js
│   │   └── Reports.css
│   ├── services/           # API service layer
│   │   └── api.js
│   ├── App.js              # Main App component
│   ├── App.css
│   ├── index.js            # React entry point
│   └── index.css           # Global styles
├── package.json
└── README.md
```

## API Integration

The React app communicates with the Java backend through these endpoints:

- `GET /api/rooms` - Get all rooms
- `GET /api/rooms/available` - Get available rooms
- `GET /api/bookings` - Get all bookings
- `POST /api/bookings/create` - Create a new booking
- `POST /api/bookings/cancel` - Cancel a booking
- `GET /api/customers` - Get all customers
- `GET /api/reports` - Get business reports
- `GET /api/health` - Health check

All API calls are proxied through the development server (configured in package.json).

## Available Scripts

### `npm start`
Runs the app in development mode at [http://localhost:3000](http://localhost:3000)

### `npm run build`
Builds the app for production to the `build` folder

### `npm test`
Launches the test runner in interactive watch mode

## Features by Page

### Dashboard
- Total rooms, available rooms, total bookings statistics
- Occupancy rate calculation
- Recent bookings list
- Real-time data updates

### Rooms
- Grid view of all rooms
- Filter by room type (Single, Double, Suite)
- Filter by availability
- Search by room number or type
- Room details with pricing

### Bookings
- List all bookings
- Create new bookings
- Cancel existing bookings
- Customer and room selection
- Date validation

### Reports
- Revenue summary
- Occupancy statistics
- Customer statistics
- Room type distribution
- Top customers list

## Design Features

- **Responsive Design**: Works on desktop, tablet, and mobile devices
- **Modern UI**: Gradient headers, smooth animations, and shadow effects
- **Toast Notifications**: User-friendly success/error messages
- **Loading States**: Spinner animations while fetching data
- **Error Handling**: Graceful error handling with user feedback

## Troubleshooting

### Port 3000 already in use
If port 3000 is already in use, you can:
- Stop the other application using port 3000
- Or the app will prompt you to use a different port

### Cannot connect to backend
Make sure:
- Java backend is running on port 8080
- No firewall blocking localhost connections
- Check browser console for CORS errors

### npm install fails
Try:
```bash
rm -rf node_modules package-lock.json
npm install
```

## Browser Support

- Chrome (recommended)
- Firefox
- Safari
- Edge

## License

© 2024 Hotel Reservation System. All rights reserved.
