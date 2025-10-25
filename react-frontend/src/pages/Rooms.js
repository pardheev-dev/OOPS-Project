import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { getAllRooms } from '../services/api';
import './Rooms.css';

function Rooms({ showToast }) {
  const navigate = useNavigate();
  const [rooms, setRooms] = useState([]);
  const [filteredRooms, setFilteredRooms] = useState([]);
  const [loading, setLoading] = useState(true);
  const [filters, setFilters] = useState({
    type: 'all',
    availability: 'all',
    search: '',
  });

  useEffect(() => {
    loadRooms();
  }, []);

  useEffect(() => {
    applyFilters();
  }, [filters, rooms]);

  const loadRooms = async () => {
    try {
      setLoading(true);
      const data = await getAllRooms();
      setRooms(data);
      setFilteredRooms(data);
      setLoading(false);
    } catch (error) {
      showToast('Failed to load rooms', 'error');
      setLoading(false);
    }
  };

  const applyFilters = () => {
    let filtered = [...rooms];

    // Filter by type
    if (filters.type !== 'all') {
      filtered = filtered.filter(room => 
        (room.type || room.roomType) === filters.type
      );
    }

    // Filter by availability
    if (filters.availability === 'available') {
      filtered = filtered.filter(room => room.isAvailable || room.available);
    } else if (filters.availability === 'occupied') {
      filtered = filtered.filter(room => !(room.isAvailable || room.available));
    }

    // Filter by search
    if (filters.search) {
      const searchLower = filters.search.toLowerCase();
      filtered = filtered.filter(room => {
        const roomNumber = (room.roomNumber || room.roomId).toString();
        const roomType = (room.type || room.roomType || '').toLowerCase();
        return roomNumber.includes(searchLower) || roomType.includes(searchLower);
      });
    }

    setFilteredRooms(filtered);
  };

  const handleFilterChange = (key, value) => {
    setFilters(prev => ({ ...prev, [key]: value }));
  };

  const getRoomTypeIcon = (type) => {
    const t = type || '';
    switch (t) {
      case 'Single': return '🛏️';
      case 'Double': return '🛏️🛏️';
      case 'Suite': return '👑';
      default: return '🏨';
    }
  };

  if (loading) {
    return (
      <div className="loading">
        <div className="spinner"></div>
        <p>Loading rooms...</p>
      </div>
    );
  }

  return (
    <div className="rooms-page fade-in">
      <h2 className="page-title">Available Rooms</h2>

      <div className="filters-section">
        <div className="filter-group">
          <label>Room Type:</label>
          <select 
            value={filters.type}
            onChange={(e) => handleFilterChange('type', e.target.value)}
            className="filter-select"
          >
            <option value="all">All Types</option>
            <option value="Single">Single</option>
            <option value="Double">Double</option>
            <option value="Suite">Suite</option>
          </select>
        </div>

        <div className="filter-group">
          <label>Availability:</label>
          <select 
            value={filters.availability}
            onChange={(e) => handleFilterChange('availability', e.target.value)}
            className="filter-select"
          >
            <option value="all">All Rooms</option>
            <option value="available">Available Only</option>
            <option value="occupied">Occupied Only</option>
          </select>
        </div>

        <div className="filter-group search-group">
          <label>Search:</label>
          <input
            type="text"
            placeholder="Search by room number or type..."
            value={filters.search}
            onChange={(e) => handleFilterChange('search', e.target.value)}
            className="search-input"
          />
        </div>
      </div>

      <div className="rooms-stats">
        <span className="stat-item">
          Total: <strong>{filteredRooms.length}</strong>
        </span>
        <span className="stat-item">
          Available: <strong>{filteredRooms.filter(r => r.isAvailable || r.available).length}</strong>
        </span>
        <span className="stat-item">
          Occupied: <strong>{filteredRooms.filter(r => !(r.isAvailable || r.available)).length}</strong>
        </span>
      </div>

      {filteredRooms.length > 0 ? (
        <div className="rooms-grid">
          {filteredRooms.map(room => {
            const roomNumber = room.roomNumber || room.roomId;
            const roomType = room.type || room.roomType;
            const isAvailable = room.isAvailable || room.available;
            const price = room.basePrice || room.price;
            return (
              <div key={roomNumber} className="room-card">
                <div className="room-header">
                  <span className="room-icon">{getRoomTypeIcon(roomType)}</span>
                  <h3>Room {roomNumber}</h3>
                  <span className={`availability-badge ${isAvailable ? 'available' : 'occupied'}`}>
                    {isAvailable ? '✓ Available' : '✗ Occupied'}
                  </span>
                </div>
                
                <div className="room-details">
                  <div className="detail-row">
                    <span className="detail-label">Type:</span>
                    <span className="detail-value">{roomType}</span>
                  </div>
                  <div className="detail-row">
                    <span className="detail-label">Price:</span>
                    <span className="detail-value price">₹{price}/night</span>
                  </div>
                  <div className="detail-row">
                    <span className="detail-label">Features:</span>
                    <span className="detail-value">{room.features || 'Standard amenities'}</span>
                  </div>
                </div>
                {isAvailable && (
                  <button 
                    className="book-now-btn"
                    onClick={() => navigate('/bookings', { state: { roomNumber: roomNumber, autoOpenForm: true } })}
                  >
                    <span>🏨 Book Now</span>
                  </button>
                )}
              </div>
            );
          })}
        </div>
      ) : (
        <div className="empty-state">
          <span className="empty-icon">🔍</span>
          <p>No rooms found matching your criteria</p>
        </div>
      )}
    </div>
  );
}

export default Rooms;
