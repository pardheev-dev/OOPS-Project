// API Configuration
const API_BASE_URL = 'http://localhost:8080/api';

// State Management
let currentFilter = 'all';
let currentBillingStrategy = 'standard';

// Initialize Application
document.addEventListener('DOMContentLoaded', () => {
    console.log('🏨 Hotel Reservation System Initialized');
    
    // Set minimum dates for date inputs
    setMinimumDates();
    
    // Load initial data
    loadDashboardStats();
    loadRooms();
    loadCustomers();
    
    // Setup event listeners
    setupEventListeners();
    
    // Check server health
    checkServerHealth();
});

// Server Health Check
async function checkServerHealth() {
    try {
        const response = await fetch(`${API_BASE_URL}/health`);
        const data = await response.json();
        if (data.status === 'OK') {
            console.log('✅ Server is running');
        }
    } catch (error) {
        showToast('⚠️ Server connection failed. Please start the backend server.', 'error');
        console.error('Server health check failed:', error);
    }
}

// Setup Event Listeners
function setupEventListeners() {
    // Quick booking form
    document.getElementById('quickBookForm').addEventListener('submit', handleQuickBooking);
    
    // Booking form
    document.getElementById('bookingForm').addEventListener('submit', handleCreateBooking);
}

// Set minimum dates for date inputs
function setMinimumDates() {
    const today = new Date().toISOString().split('T')[0];
    const dateInputs = ['quickCheckIn', 'quickCheckOut', 'checkInDate', 'checkOutDate'];
    
    dateInputs.forEach(id => {
        const input = document.getElementById(id);
        if (input) {
            input.min = today;
        }
    });
}

// Navigation
function showSection(sectionId) {
    // Update active section
    document.querySelectorAll('.section').forEach(section => {
        section.classList.remove('active');
    });
    document.getElementById(sectionId).classList.add('active');
    
    // Update active nav link
    document.querySelectorAll('.nav-link').forEach(link => {
        link.classList.remove('active');
    });
    event.currentTarget.classList.add('active');
    
    // Load section data
    switch(sectionId) {
        case 'home':
            loadDashboardStats();
            break;
        case 'rooms':
            loadRooms();
            break;
        case 'bookings':
            loadBookings();
            break;
        case 'reports':
            // Reports loaded on demand
            break;
    }
}

// Load Dashboard Statistics
async function loadDashboardStats() {
    try {
        const [roomsResponse, bookingsResponse, reportResponse] = await Promise.all([
            fetch(`${API_BASE_URL}/rooms`),
            fetch(`${API_BASE_URL}/bookings`),
            fetch(`${API_BASE_URL}/report`)
        ]);
        
        const rooms = await roomsResponse.json();
        const bookings = await bookingsResponse.json();
        const report = await reportResponse.json();
        
        // Update stats
        const totalRooms = rooms.length;
        const availableRooms = rooms.filter(r => r.available).length;
        const occupancyRate = totalRooms > 0 ? ((totalRooms - availableRooms) / totalRooms * 100).toFixed(1) : 0;
        
        document.getElementById('totalRooms').textContent = totalRooms;
        document.getElementById('availableRooms').textContent = availableRooms;
        document.getElementById('occupancyRate').textContent = `${occupancyRate}%`;
        document.getElementById('totalBookings').textContent = bookings.length;
        
    } catch (error) {
        console.error('Error loading dashboard stats:', error);
        showToast('Failed to load dashboard statistics', 'error');
    }
}

// Load Rooms
async function loadRooms() {
    try {
        const response = await fetch(`${API_BASE_URL}/rooms`);
        const rooms = await response.json();
        
        displayRooms(rooms);
    } catch (error) {
        console.error('Error loading rooms:', error);
        showToast('Failed to load rooms', 'error');
    }
}

// Display Rooms
function displayRooms(rooms) {
    const roomsGrid = document.getElementById('roomsGrid');
    
    if (rooms.length === 0) {
        roomsGrid.innerHTML = '<p class="text-muted">No rooms available</p>';
        return;
    }
    
    // Apply filter
    let filteredRooms = rooms;
    if (currentFilter !== 'all') {
        if (currentFilter === 'available') {
            filteredRooms = rooms.filter(r => r.available);
        } else {
            filteredRooms = rooms.filter(r => r.type === currentFilter);
        }
    }
    
    roomsGrid.innerHTML = filteredRooms.map(room => `
        <div class="room-card">
            <div class="room-header">
                <div class="room-number">
                    <i class="fas fa-door-open"></i> Room ${room.number}
                </div>
                <div class="room-type">${room.type}</div>
            </div>
            <div class="room-body">
                <div class="room-info">
                    <div class="room-info-item">
                        <i class="fas fa-bed"></i>
                        <span>${room.type} Room</span>
                    </div>
                    <div class="room-info-item">
                        <i class="fas fa-dollar-sign"></i>
                        <span>$${room.pricePerNight} per night</span>
                    </div>
                    <div class="room-info-item">
                        <i class="fas fa-users"></i>
                        <span>${getCapacity(room.type)} guests</span>
                    </div>
                    <div class="room-info-item">
                        <i class="${getAmenityIcon(room.type)}"></i>
                        <span>${getAmenities(room.type)}</span>
                    </div>
                </div>
                <span class="room-status ${room.available ? 'status-available' : 'status-occupied'}">
                    ${room.available ? '✓ Available' : '✗ Occupied'}
                </span>
            </div>
        </div>
    `).join('');
}

// Room Helper Functions
function getCapacity(type) {
    const capacities = { 'Single': 1, 'Double': 2, 'Suite': 4 };
    return capacities[type] || 1;
}

function getAmenities(type) {
    const amenities = {
        'Single': 'Wi-Fi, TV',
        'Double': 'Wi-Fi, TV, Mini-bar',
        'Suite': 'Wi-Fi, TV, Mini-bar, Jacuzzi'
    };
    return amenities[type] || 'Basic amenities';
}

function getAmenityIcon(type) {
    const icons = {
        'Single': 'fas fa-wifi',
        'Double': 'fas fa-concierge-bell',
        'Suite': 'fas fa-spa'
    };
    return icons[type] || 'fas fa-star';
}

// Filter Rooms
function filterRooms(filter) {
    currentFilter = filter;
    
    // Update active filter button
    document.querySelectorAll('.filter-btn').forEach(btn => {
        btn.classList.remove('active');
    });
    event.currentTarget.classList.add('active');
    
    loadRooms();
}

// Load Customers
async function loadCustomers() {
    try {
        const response = await fetch(`${API_BASE_URL}/customers`);
        const customers = await response.json();
        
        const quickCustomerSelect = document.getElementById('quickCustomer');
        const customerIdSelect = document.getElementById('customerId');
        
        const options = customers.map(c => 
            `<option value="${c.id}">${c.name} (${c.email})</option>`
        ).join('');
        
        quickCustomerSelect.innerHTML = '<option value="">Select Customer</option>' + options;
        customerIdSelect.innerHTML = '<option value="">Select Customer</option>' + options;
        
    } catch (error) {
        console.error('Error loading customers:', error);
    }
}

// Load Bookings
async function loadBookings() {
    try {
        const response = await fetch(`${API_BASE_URL}/bookings`);
        const bookings = await response.json();
        
        displayBookings(bookings);
    } catch (error) {
        console.error('Error loading bookings:', error);
        showToast('Failed to load bookings', 'error');
    }
}

// Display Bookings
function displayBookings(bookings) {
    const bookingsTable = document.getElementById('bookingsTable');
    
    if (bookings.length === 0) {
        bookingsTable.innerHTML = '<p class="text-muted">No bookings found</p>';
        return;
    }
    
    bookingsTable.innerHTML = `
        <table>
            <thead>
                <tr>
                    <th>Booking ID</th>
                    <th>Customer</th>
                    <th>Room</th>
                    <th>Check-In</th>
                    <th>Check-Out</th>
                    <th>Status</th>
                    <th>Total Cost</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                ${bookings.map(booking => `
                    <tr>
                        <td>#${booking.id}</td>
                        <td>${booking.customerName}</td>
                        <td>Room ${booking.roomNumber}</td>
                        <td>${formatDate(booking.checkInDate)}</td>
                        <td>${formatDate(booking.checkOutDate)}</td>
                        <td>
                            <span class="booking-status ${booking.cancelled ? 'booking-cancelled' : 'booking-confirmed'}">
                                ${booking.cancelled ? 'Cancelled' : 'Confirmed'}
                            </span>
                        </td>
                        <td>$${booking.totalCost.toFixed(2)}</td>
                        <td>
                            ${!booking.cancelled ? 
                                `<button class="btn btn-danger" onclick="cancelBooking('${booking.id}')">
                                    <i class="fas fa-times"></i> Cancel
                                </button>` : 
                                '<span class="text-muted">—</span>'
                            }
                        </td>
                    </tr>
                `).join('')}
            </tbody>
        </table>
    `;
}

// Quick Booking Handler
async function handleQuickBooking(e) {
    e.preventDefault();
    
    const customerId = document.getElementById('quickCustomer').value;
    const roomType = document.getElementById('quickRoomType').value;
    const checkInDate = document.getElementById('quickCheckIn').value;
    const checkOutDate = document.getElementById('quickCheckOut').value;
    
    if (!customerId || !roomType || !checkInDate || !checkOutDate) {
        showToast('Please fill all fields', 'error');
        return;
    }
    
    // Validate dates
    if (new Date(checkOutDate) <= new Date(checkInDate)) {
        showToast('Check-out date must be after check-in date', 'error');
        return;
    }
    
    try {
        // Get available room of selected type
        const roomsResponse = await fetch(`${API_BASE_URL}/rooms`);
        const rooms = await roomsResponse.json();
        const availableRoom = rooms.find(r => r.type === roomType && r.available);
        
        if (!availableRoom) {
            showToast(`No ${roomType} rooms available`, 'error');
            return;
        }
        
        // Create booking
        const bookingData = {
            customerId: customerId,
            roomId: availableRoom.id,
            checkInDate: checkInDate,
            checkOutDate: checkOutDate
        };
        
        const response = await fetch(`${API_BASE_URL}/bookings/create`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(bookingData)
        });
        
        const result = await response.json();
        
        if (result.success) {
            showToast('✓ Booking created successfully!', 'success');
            document.getElementById('quickBookForm').reset();
            loadDashboardStats();
            loadRooms();
        } else {
            showToast(result.message || 'Booking failed', 'error');
        }
        
    } catch (error) {
        console.error('Error creating booking:', error);
        showToast('Failed to create booking', 'error');
    }
}

// Show Booking Form Modal
async function showBookingForm() {
    try {
        // Load available rooms
        const response = await fetch(`${API_BASE_URL}/rooms`);
        const rooms = await response.json();
        const availableRooms = rooms.filter(r => r.available);
        
        const roomSelect = document.getElementById('roomId');
        roomSelect.innerHTML = '<option value="">Select Room</option>' + 
            availableRooms.map(r => 
                `<option value="${r.id}">Room ${r.number} - ${r.type} ($${r.pricePerNight}/night)</option>`
            ).join('');
        
        document.getElementById('bookingModal').classList.add('active');
    } catch (error) {
        console.error('Error loading rooms:', error);
        showToast('Failed to load available rooms', 'error');
    }
}

// Close Booking Form Modal
function closeBookingForm() {
    document.getElementById('bookingModal').classList.remove('active');
    document.getElementById('bookingForm').reset();
}

// Create Booking Handler
async function handleCreateBooking(e) {
    e.preventDefault();
    
    const customerId = document.getElementById('customerId').value;
    const roomId = document.getElementById('roomId').value;
    const checkInDate = document.getElementById('checkInDate').value;
    const checkOutDate = document.getElementById('checkOutDate').value;
    
    // Validate dates
    if (new Date(checkOutDate) <= new Date(checkInDate)) {
        showToast('Check-out date must be after check-in date', 'error');
        return;
    }
    
    try {
        const bookingData = {
            customerId: customerId,
            roomId: roomId,
            checkInDate: checkInDate,
            checkOutDate: checkOutDate
        };
        
        const response = await fetch(`${API_BASE_URL}/bookings/create`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(bookingData)
        });
        
        const result = await response.json();
        
        if (result.success) {
            showToast('✓ Booking created successfully!', 'success');
            closeBookingForm();
            loadBookings();
            loadRooms();
            loadDashboardStats();
        } else {
            showToast(result.message || 'Booking failed', 'error');
        }
        
    } catch (error) {
        console.error('Error creating booking:', error);
        showToast('Failed to create booking', 'error');
    }
}

// Cancel Booking
async function cancelBooking(bookingId) {
    if (!confirm('Are you sure you want to cancel this booking?')) {
        return;
    }
    
    try {
        const response = await fetch(`${API_BASE_URL}/bookings/cancel`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ bookingId: bookingId })
        });
        
        const result = await response.json();
        
        if (result.success) {
            showToast('✓ Booking cancelled successfully', 'success');
            loadBookings();
            loadRooms();
            loadDashboardStats();
        } else {
            showToast(result.message || 'Failed to cancel booking', 'error');
        }
        
    } catch (error) {
        console.error('Error cancelling booking:', error);
        showToast('Failed to cancel booking', 'error');
    }
}

// Change Billing Strategy
function changeBillingStrategy() {
    const strategy = document.getElementById('billingStrategy').value;
    currentBillingStrategy = strategy;
    
    const strategyName = strategy === 'standard' ? 'Standard Rate' : 'Seasonal Discount (20% off)';
    showToast(`✓ Billing strategy changed to: ${strategyName}`, 'info');
    
    // Note: In a full implementation, this would communicate with backend
    // For now, it's a client-side indicator
}

// Generate Report
async function generateReport() {
    try {
        const response = await fetch(`${API_BASE_URL}/report`);
        const report = await response.json();
        
        displayReport(report);
    } catch (error) {
        console.error('Error generating report:', error);
        showToast('Failed to generate report', 'error');
    }
}

// Display Report
function displayReport(report) {
    const reportContent = document.getElementById('reportContent');
    
    reportContent.innerHTML = `
        <div class="report-section">
            <h3><i class="fas fa-chart-pie"></i> Occupancy Statistics</h3>
            <ul>
                <li><strong>Total Rooms:</strong> ${report.totalRooms}</li>
                <li><strong>Occupied Rooms:</strong> ${report.occupiedRooms}</li>
                <li><strong>Available Rooms:</strong> ${report.availableRooms}</li>
                <li><strong>Occupancy Rate:</strong> ${report.occupancyRate}%</li>
            </ul>
        </div>
        
        <div class="report-section">
            <h3><i class="fas fa-dollar-sign"></i> Revenue Information</h3>
            <ul>
                <li><strong>Total Bookings:</strong> ${report.totalBookings}</li>
                <li><strong>Active Bookings:</strong> ${report.activeBookings}</li>
                <li><strong>Cancelled Bookings:</strong> ${report.cancelledBookings}</li>
                <li><strong>Total Revenue:</strong> $${report.totalRevenue.toFixed(2)}</li>
            </ul>
        </div>
        
        <div class="report-section">
            <h3><i class="fas fa-bed"></i> Room Type Distribution</h3>
            <ul>
                ${Object.entries(report.roomsByType || {}).map(([type, count]) => 
                    `<li><strong>${type}:</strong> ${count} rooms</li>`
                ).join('')}
            </ul>
        </div>
    `;
}

// Utility Functions
function formatDate(dateString) {
    const date = new Date(dateString);
    return date.toLocaleDateString('en-US', { 
        year: 'numeric', 
        month: 'short', 
        day: 'numeric' 
    });
}

function showToast(message, type = 'info') {
    const toast = document.getElementById('toast');
    toast.textContent = message;
    toast.className = `toast ${type} show`;
    
    setTimeout(() => {
        toast.classList.remove('show');
    }, 3000);
}

// Close modal on outside click
window.onclick = function(event) {
    const modal = document.getElementById('bookingModal');
    if (event.target === modal) {
        closeBookingForm();
    }
}
