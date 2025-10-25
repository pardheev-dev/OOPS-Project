package strategy;

import model.Room;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Standard billing strategy calculating charges per night.
 * Implements BillingStrategy interface.
 * 
 * @author Hotel Reservation System
 * @version 1.0
 */
public class PerNightBilling implements BillingStrategy {
    
    /**
     * Calculate bill based on room price per night
     * 
     * @param room the room being booked
     * @param checkInDate check-in date
     * @param checkOutDate check-out date
     * @return total billing amount
     */
    @Override
    public double calculateBill(Room room, LocalDate checkInDate, LocalDate checkOutDate) {
        if (room == null) {
            throw new IllegalArgumentException("Room cannot be null");
        }
        
        if (checkInDate == null || checkOutDate == null) {
            throw new IllegalArgumentException("Check-in and check-out dates cannot be null");
        }
        
        if (checkOutDate.isBefore(checkInDate) || checkOutDate.isEqual(checkInDate)) {
            throw new IllegalArgumentException("Check-out date must be after check-in date");
        }
        
        long numberOfNights = ChronoUnit.DAYS.between(checkInDate, checkOutDate);
        return room.getPrice() * numberOfNights;
    }
    
    @Override
    public String getStrategyName() {
        return "Per Night Billing (Standard Rate)";
    }
    
    @Override
    public String toString() {
        return getStrategyName();
    }
}
