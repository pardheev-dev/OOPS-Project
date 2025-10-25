package strategy;

import model.Room;
import java.time.LocalDate;

/**
 * Interface defining the billing strategy for room bookings.
 * Implements the Strategy Design Pattern for flexible billing calculation.
 * 
 * @author Hotel Reservation System
 * @version 1.0
 */
public interface BillingStrategy {
    
    /**
     * Calculate the total billing amount for a room booking
     * 
     * @param room the room being booked
     * @param checkInDate check-in date
     * @param checkOutDate check-out date
     * @return total billing amount
     */
    double calculateBill(Room room, LocalDate checkInDate, LocalDate checkOutDate);
    
    /**
     * Get the name of the billing strategy
     * 
     * @return strategy name
     */
    String getStrategyName();
}
