package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Represents a booking in the hotel reservation system.
 * Links customer, room, dates, and billing information.
 * Implements Serializable for data persistence.
 * 
 * @author Hotel Reservation System
 * @version 1.0
 */
public class Booking implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int bookingId;
    private Customer customer;
    private Room room;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private double totalAmount;
    private String status; // CONFIRMED, CANCELLED, COMPLETED
    
    /**
     * Default constructor
     */
    public Booking() {
        this.status = "CONFIRMED";
    }
    
    /**
     * Parameterized constructor
     * 
     * @param bookingId unique identifier for the booking
     * @param customer customer making the booking
     * @param room room being booked
     * @param checkInDate check-in date
     * @param checkOutDate check-out date
     * @param totalAmount total billing amount
     */
    public Booking(int bookingId, Customer customer, Room room, 
                   LocalDate checkInDate, LocalDate checkOutDate, double totalAmount) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalAmount = totalAmount;
        this.status = "CONFIRMED";
    }
    
    /**
     * Calculate number of nights for the booking
     * 
     * @return number of nights
     */
    public long getNumberOfNights() {
        return ChronoUnit.DAYS.between(checkInDate, checkOutDate);
    }
    
    // Getters and Setters
    public int getBookingId() {
        return bookingId;
    }
    
    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }
    
    public Customer getCustomer() {
        return customer;
    }
    
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    
    public Room getRoom() {
        return room;
    }
    
    public void setRoom(Room room) {
        this.room = room;
    }
    
    public LocalDate getCheckInDate() {
        return checkInDate;
    }
    
    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }
    
    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }
    
    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }
    
    public double getTotalAmount() {
        return totalAmount;
    }
    
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return String.format("Booking [ID=%d, Customer=%s, Room=%d, CheckIn=%s, CheckOut=%s, " +
                           "Amount=$%.2f, Status=%s]",
                           bookingId, customer.getName(), room.getRoomId(), 
                           checkInDate, checkOutDate, totalAmount, status);
    }
}
