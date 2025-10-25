import axios from 'axios';

const API_BASE_URL = '/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Rooms
export const getAllRooms = async () => {
  const response = await api.get('/rooms');
  return response.data;
};

export const getAvailableRooms = async () => {
  const response = await api.get('/rooms/available');
  return response.data;
};

// Bookings
export const getAllBookings = async () => {
  const response = await api.get('/bookings');
  return response.data;
};

export const createBooking = async (bookingData) => {
  const response = await api.post('/bookings/create', bookingData);
  return response.data;
};

export const cancelBooking = async (bookingId) => {
  const response = await api.post('/bookings/cancel', { bookingId });
  return response.data;
};

// Customers
export const getAllCustomers = async () => {
  const response = await api.get('/customers');
  return response.data;
};

// Reports
export const getReports = async () => {
  const response = await api.get('/reports');
  return response.data;
};

// Health Check
export const healthCheck = async () => {
  const response = await api.get('/health');
  return response.data;
};

export default api;
