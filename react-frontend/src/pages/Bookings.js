import React, { useState, useEffect } from 'react';
import { useLocation } from 'react-router-dom';
import { getAllBookings, getAvailableRooms, getAllCustomers, createBooking, cancelBooking } from '../services/api';
import './Bookings.css';

function Bookings({ showToast }) {
  const location = useLocation();
  const [bookings, setBookings] = useState([]);
  const [availableRooms, setAvailableRooms] = useState([]);
  const [customers, setCustomers] = useState([]);
  const [loading, setLoading] = useState(true);
  const [showForm, setShowForm] = useState(false);
  const [formData, setFormData] = useState({
    customerId: '',
    roomNumber: '',
    checkInDate: '',
    checkOutDate: '',
  });

  useEffect(() => {
    loadData();
  }, []);

  useEffect(() => {
    // Auto-open form if navigating from Rooms page
    if (location.state?.autoOpenForm) {
      setShowForm(true);
      setFormData(prev => ({
        ...prev,
        roomNumber: location.state.roomNumber || ''
      }));
    }
  }, [location.state]);

  const loadData = async () => {
    try {
      setLoading(true);
      const [bookingsData, roomsData, customersData] = await Promise.all([
        getAllBookings(),
        getAvailableRooms(),
        getAllCustomers(),
      ]);
      setBookings(bookingsData);
      setAvailableRooms(roomsData);
      setCustomers(customersData);
      setLoading(false);
    } catch (error) {
      showToast('Failed to load bookings data', 'error');
      setLoading(false);
    }
  };

  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({ ...prev, [name]: value }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    
    // Validation
    if (!formData.customerId || !formData.roomNumber || !formData.checkInDate || !formData.checkOutDate) {
      showToast('Please fill in all fields', 'error');
      return;
    }

    const checkIn = new Date(formData.checkInDate);
    const checkOut = new Date(formData.checkOutDate);
    
    if (checkOut <= checkIn) {
      showToast('Check-out date must be after check-in date', 'error');
      return;
    }

    try {
      await createBooking({
        customerId: parseInt(formData.customerId),
        roomNumber: parseInt(formData.roomNumber),
        checkInDate: formData.checkInDate,
        checkOutDate: formData.checkOutDate,
      });
      
      showToast('Booking created successfully!', 'success');
      setShowForm(false);
      setFormData({
        customerId: '',
        roomNumber: '',
        checkInDate: '',
        checkOutDate: '',
      });
      loadData();
    } catch (error) {
      showToast(error.response?.data?.error || 'Failed to create booking', 'error');
    }
  };

  const handleCancelBooking = async (bookingId) => {
    if (!window.confirm('Are you sure you want to cancel this booking?')) {
      return;
    }

    try {
      await cancelBooking(bookingId);
      showToast('Booking cancelled successfully!', 'success');
      loadData();
    } catch (error) {
      showToast('Failed to cancel booking', 'error');
    }
  };

  const getMinDate = () => {
    return new Date().toISOString().split('T')[0];
  };

  if (loading) {
    return (
      <div className="loading">
        <div className="spinner"></div>
        <p>Loading bookings...</p>
      </div>
    );
  }

  return (
    <div className="bookings-page fade-in">
      <div className="page-header">
        <h2 className="page-title">Bookings Management</h2>
        <button 
          className="btn btn-primary"
          onClick={() => setShowForm(!showForm)}
        >
          {showForm ? '✕ Cancel' : '+ New Booking'}
        </button>
      </div>

      {showForm && (
        <div className="booking-form-section">
          <h3>Create New Booking</h3>
          <form onSubmit={handleSubmit} className="booking-form">
            <div className="form-row">
              <div className="form-group">
                <label>Customer:</label>
                <select
                  name="customerId"
                  value={formData.customerId}
                  onChange={handleInputChange}
                  required
                >
                  <option value="">Select Customer</option>
                  {customers.map(customer => (
                    <option key={customer.customerId} value={customer.customerId}>
                      {customer.name} ({customer.email})
                    </option>
                  ))}
                </select>
              </div>

              <div className="form-group">
                <label>Room:</label>
                <select
                  name="roomNumber"
                  value={formData.roomNumber}
                  onChange={handleInputChange}
                  required
                >
                  <option value="">Select Room</option>
                  {availableRooms.map(room => {
                    const roomNumber = room.roomNumber || room.roomId;
                    const roomType = room.type || room.roomType;
                    const price = room.basePrice || room.price;
                    return (
                      <option key={roomNumber} value={roomNumber}>
                        Room {roomNumber} - {roomType} (₹{price}/night)
                      </option>
                    );
                  })}
                </select>
              </div>
            </div>

            <div className="form-row">
              <div className="form-group">
                <label>Check-in Date:</label>
                <input
                  type="date"
                  name="checkInDate"
                  value={formData.checkInDate}
                  onChange={handleInputChange}
                  min={getMinDate()}
                  required
                />
              </div>

              <div className="form-group">
                <label>Check-out Date:</label>
                <input
                  type="date"
                  name="checkOutDate"
                  value={formData.checkOutDate}
                  onChange={handleInputChange}
                  min={formData.checkInDate || getMinDate()}
                  required
                />
              </div>
            </div>

            <button type="submit" className="btn btn-success">
              Create Booking
            </button>
          </form>
        </div>
      )}

      <div className="bookings-list">
        <h3>All Bookings ({bookings.length})</h3>
        {bookings.length > 0 ? (
          <div className="table-container">
            <table className="data-table">
              <thead>
                <tr>
                  <th>Booking ID</th>
                  <th>Customer</th>
                  <th>Room</th>
                  <th>Check-in</th>
                  <th>Check-out</th>
                  <th>Total Amount</th>
                  <th>Status</th>
                  <th>Actions</th>
                </tr>
              </thead>
              <tbody>
                {bookings.map(booking => {
                  const roomNumber = booking.roomNumber || booking.roomId;
                  const status = booking.status || 'CONFIRMED';
                  return (
                    <tr key={booking.bookingId}>
                      <td>{booking.bookingId}</td>
                      <td>{booking.customerName}</td>
                      <td>Room {roomNumber}</td>
                      <td>{new Date(booking.checkInDate).toLocaleDateString()}</td>
                      <td>{new Date(booking.checkOutDate).toLocaleDateString()}</td>
                      <td className="amount">₹{booking.totalAmount?.toFixed(2) || '0.00'}</td>
                      <td>
                        <span className={`status-badge ${status.toLowerCase()}`}>
                          {status}
                        </span>
                      </td>
                      <td>
                        {status === 'CONFIRMED' && (
                          <button
                            className="btn btn-danger btn-sm"
                            onClick={() => handleCancelBooking(booking.bookingId)}
                          >
                            Cancel
                          </button>
                        )}
                      </td>
                    </tr>
                  );
                })}
              </tbody>
            </table>
          </div>
        ) : (
          <p className="empty-message">No bookings found</p>
        )}
      </div>
    </div>
  );
}

export default Bookings;
