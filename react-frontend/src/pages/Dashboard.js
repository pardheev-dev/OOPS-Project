import React, { useState, useEffect } from 'react';
import { getAllRooms, getAllBookings, getAllCustomers } from '../services/api';
import './Dashboard.css';

function Dashboard({ showToast }) {
  const [stats, setStats] = useState({
    totalRooms: 0,
    availableRooms: 0,
    totalBookings: 0,
    totalCustomers: 0,
    occupancyRate: 0,
  });
  const [recentBookings, setRecentBookings] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadDashboardData();
  }, []);

  const loadDashboardData = async () => {
    try {
      setLoading(true);
      const [rooms, bookings, customers] = await Promise.all([
        getAllRooms(),
        getAllBookings(),
        getAllCustomers(),
      ]);

      const availableCount = rooms.filter(room => room.isAvailable || room.available).length;
      const occupancyRate = rooms.length > 0 
        ? ((rooms.length - availableCount) / rooms.length * 100).toFixed(1)
        : 0;

      setStats({
        totalRooms: rooms.length,
        availableRooms: availableCount,
        totalBookings: bookings.length,
        totalCustomers: customers.length,
        occupancyRate,
      });

      // Get last 5 bookings
      setRecentBookings(bookings.slice(-5).reverse());
      setLoading(false);
    } catch (error) {
      showToast('Failed to load dashboard data', 'error');
      setLoading(false);
    }
  };

  if (loading) {
    return (
      <div className="loading">
        <div className="spinner"></div>
        <p>Loading dashboard...</p>
      </div>
    );
  }

  return (
    <div className="dashboard fade-in">
      <h2 className="page-title">Dashboard</h2>
      
      <div className="stats-grid">
        <div className="stat-card">
          <div className="stat-icon">🏨</div>
          <div className="stat-content">
            <div className="stat-value">{stats.totalRooms}</div>
            <div className="stat-label">Total Rooms</div>
          </div>
        </div>

        <div className="stat-card">
          <div className="stat-icon">✅</div>
          <div className="stat-content">
            <div className="stat-value">{stats.availableRooms}</div>
            <div className="stat-label">Available Rooms</div>
          </div>
        </div>

        <div className="stat-card">
          <div className="stat-icon">📅</div>
          <div className="stat-content">
            <div className="stat-value">{stats.totalBookings}</div>
            <div className="stat-label">Total Bookings</div>
          </div>
        </div>

        <div className="stat-card">
          <div className="stat-icon">👥</div>
          <div className="stat-content">
            <div className="stat-value">{stats.totalCustomers}</div>
            <div className="stat-label">Customers</div>
          </div>
        </div>

        <div className="stat-card occupancy-card">
          <div className="stat-icon">📊</div>
          <div className="stat-content">
            <div className="stat-value">{stats.occupancyRate}%</div>
            <div className="stat-label">Occupancy Rate</div>
          </div>
        </div>
      </div>

      <div className="recent-section">
        <h3>Recent Bookings</h3>
        {recentBookings.length > 0 ? (
          <div className="table-container">
            <table className="data-table">
              <thead>
                <tr>
                  <th>Booking ID</th>
                  <th>Customer</th>
                  <th>Room</th>
                  <th>Check-in</th>
                  <th>Check-out</th>
                  <th>Status</th>
                </tr>
              </thead>
              <tbody>
                {recentBookings.map(booking => (
                  <tr key={booking.bookingId}>
                    <td>{booking.bookingId}</td>
                    <td>{booking.customerName}</td>
                    <td>Room {booking.roomNumber || booking.roomId}</td>
                    <td>{new Date(booking.checkInDate).toLocaleDateString()}</td>
                    <td>{new Date(booking.checkOutDate).toLocaleDateString()}</td>
                    <td>
                      <span className={`status-badge ${(booking.status || '').toLowerCase()}`}>
                        {booking.status}
                      </span>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        ) : (
          <p className="empty-message">No bookings yet</p>
        )}
      </div>
    </div>
  );
}

export default Dashboard;
