import React from 'react';
import { Link, useLocation } from 'react-router-dom';
import './Header.css';

function Header() {
  const location = useLocation();

  const isActive = (path) => {
    return location.pathname === path ? 'active' : '';
  };

  return (
    <header className="header">
      <div className="container">
        <div className="header-content">
          <div className="logo">
            <span className="logo-icon">🏨</span>
            <h1>Hotel Reservation System</h1>
          </div>
          <nav className="nav">
            <Link to="/" className={`nav-link ${isActive('/')}`}>
              <span className="nav-icon">📊</span>
              Dashboard
            </Link>
            <Link to="/rooms" className={`nav-link ${isActive('/rooms')}`}>
              <span className="nav-icon">🛏️</span>
              Rooms
            </Link>
            <Link to="/bookings" className={`nav-link ${isActive('/bookings')}`}>
              <span className="nav-icon">📅</span>
              Bookings
            </Link>
            <Link to="/reports" className={`nav-link ${isActive('/reports')}`}>
              <span className="nav-icon">📈</span>
              Reports
            </Link>
          </nav>
        </div>
      </div>
    </header>
  );
}

export default Header;
