import React, { useState, useEffect } from 'react';
import { getReports } from '../services/api';
import './Reports.css';

function Reports({ showToast }) {
  const [reports, setReports] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadReports();
  }, []);

  const loadReports = async () => {
    try {
      setLoading(true);
      const data = await getReports();
      setReports(data);
      setLoading(false);
    } catch (error) {
      showToast('Failed to load reports', 'error');
      setLoading(false);
    }
  };

  if (loading) {
    return (
      <div className="loading">
        <div className="spinner"></div>
        <p>Loading reports...</p>
      </div>
    );
  }

  if (!reports) {
    return (
      <div className="empty-state">
        <span className="empty-icon">📊</span>
        <p>No reports available</p>
      </div>
    );
  }

  return (
    <div className="reports-page fade-in">
      <h2 className="page-title">Business Reports</h2>

      <div className="reports-grid">
        {/* Revenue Report */}
        <div className="report-card">
          <div className="report-header">
            <span className="report-icon">💰</span>
            <h3>Revenue Summary</h3>
          </div>
          <div className="report-content">
            <div className="report-stat">
              <span className="stat-label">Total Revenue:</span>
              <span className="stat-value revenue">₹{reports.totalRevenue?.toFixed(2) || '0.00'}</span>
            </div>
            <div className="report-stat">
              <span className="stat-label">Average Booking Value:</span>
              <span className="stat-value">₹{reports.averageBookingValue?.toFixed(2) || '0.00'}</span>
            </div>
            <div className="report-stat">
              <span className="stat-label">Total Bookings:</span>
              <span className="stat-value">{reports.totalBookings || 0}</span>
            </div>
          </div>
        </div>

        {/* Occupancy Report */}
        <div className="report-card">
          <div className="report-header">
            <span className="report-icon">📊</span>
            <h3>Occupancy Statistics</h3>
          </div>
          <div className="report-content">
            <div className="report-stat">
              <span className="stat-label">Occupancy Rate:</span>
              <span className="stat-value occupancy">{reports.occupancyRate || 0}%</span>
            </div>
            <div className="report-stat">
              <span className="stat-label">Occupied Rooms:</span>
              <span className="stat-value">{reports.occupiedRooms || 0}</span>
            </div>
            <div className="report-stat">
              <span className="stat-label">Available Rooms:</span>
              <span className="stat-value">{reports.availableRooms || 0}</span>
            </div>
            <div className="report-stat">
              <span className="stat-label">Total Rooms:</span>
              <span className="stat-value">{reports.totalRooms || 0}</span>
            </div>
          </div>
        </div>

        {/* Customer Report */}
        <div className="report-card">
          <div className="report-header">
            <span className="report-icon">👥</span>
            <h3>Customer Statistics</h3>
          </div>
          <div className="report-content">
            <div className="report-stat">
              <span className="stat-label">Total Customers:</span>
              <span className="stat-value">{reports.totalCustomers || 0}</span>
            </div>
            <div className="report-stat">
              <span className="stat-label">Active Bookings:</span>
              <span className="stat-value">{reports.activeBookings || 0}</span>
            </div>
            <div className="report-stat">
              <span className="stat-label">Cancelled Bookings:</span>
              <span className="stat-value">{reports.cancelledBookings || 0}</span>
            </div>
          </div>
        </div>

        {/* Room Type Distribution */}
        <div className="report-card wide">
          <div className="report-header">
            <span className="report-icon">🏨</span>
            <h3>Room Type Distribution</h3>
          </div>
          <div className="report-content">
            {reports.roomTypeDistribution && Object.keys(reports.roomTypeDistribution).length > 0 ? (
              <div className="room-type-grid">
                {Object.entries(reports.roomTypeDistribution).map(([type, count]) => (
                  <div key={type} className="room-type-item">
                    <div className="room-type-bar">
                      <div 
                        className="room-type-fill"
                        style={{ 
                          width: `${(count / reports.totalRooms) * 100}%`,
                          background: type === 'Single' ? '#6366f1' : type === 'Double' ? '#8b5cf6' : '#ec4899'
                        }}
                      ></div>
                    </div>
                    <div className="room-type-info">
                      <span className="room-type-name">{type}</span>
                      <span className="room-type-count">{count} rooms</span>
                    </div>
                  </div>
                ))}
              </div>
            ) : (
              <p className="no-data">No room type data available</p>
            )}
          </div>
        </div>

        {/* Top Customers */}
        {reports.topCustomers && reports.topCustomers.length > 0 && (
          <div className="report-card wide">
            <div className="report-header">
              <span className="report-icon">⭐</span>
              <h3>Top Customers</h3>
            </div>
            <div className="report-content">
              <div className="table-container">
                <table className="data-table">
                  <thead>
                    <tr>
                      <th>Customer</th>
                      <th>Email</th>
                      <th>Bookings</th>
                      <th>Total Spent</th>
                    </tr>
                  </thead>
                  <tbody>
                    {reports.topCustomers.map((customer, index) => (
                      <tr key={index}>
                        <td>{customer.name}</td>
                        <td>{customer.email}</td>
                        <td>{customer.bookingCount}</td>
                        <td className="amount">₹{customer.totalSpent?.toFixed(2) || '0.00'}</td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              </div>
            </div>
          </div>
        )}
      </div>

      <div className="report-footer">
        <button className="btn btn-primary" onClick={loadReports}>
          🔄 Refresh Reports
        </button>
      </div>
    </div>
  );
}

export default Reports;
