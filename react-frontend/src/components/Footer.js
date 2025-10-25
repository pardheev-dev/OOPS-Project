import React from 'react';
import './Footer.css';

function Footer() {
  const currentYear = new Date().getFullYear();

  return (
    <footer className="footer">
      <div className="container">
        <div className="footer-content">
          <p>&copy; {currentYear} Hotel Reservation System. All rights reserved.</p>
          <p className="footer-subtitle">Built with React & Java</p>
        </div>
      </div>
    </footer>
  );
}

export default Footer;
