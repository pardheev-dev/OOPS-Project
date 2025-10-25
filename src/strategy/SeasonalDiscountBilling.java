package strategy;

import model.Room;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Seasonal discount billing strategy with off-season discounts.
 * Implements BillingStrategy interface.
 * Applies 20% discount during off-season months (January, February, June, July, August).
 * 
 * @author Hotel Reservation System
 * @version 1.0
 */
public class SeasonalDiscountBilling implements BillingStrategy {
    
    private static final double DISCOUNT_RATE = 0.20; // 20% discount
    private static final int[] OFF_SEASON_MONTHS = {1, 2, 6, 7, 8}; // Jan, Feb, Jun, Jul, Aug
    
    /**
     * Calculate bill with seasonal discount applied if applicable
     * 
     * @param room the room being booked
     * @param checkInDate check-in date
     * @param checkOutDate check-out date
     * @return total billing amount after discount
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
        double baseAmount = room.getPrice() * numberOfNights;
        
        // Check if check-in is during off-season
        if (isOffSeason(checkInDate)) {
            double discount = baseAmount * DISCOUNT_RATE;
            return baseAmount - discount;
        }
        
        return baseAmount;
    }
    
    /**
     * Check if a date falls in off-season
     * 
     * @param date date to check
     * @return true if off-season, false otherwise
     */
    private boolean isOffSeason(LocalDate date) {
        int month = date.getMonthValue();
        for (int offSeasonMonth : OFF_SEASON_MONTHS) {
            if (month == offSeasonMonth) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public String getStrategyName() {
        return "Seasonal Discount Billing (20% off during off-season)";
    }
    
    /**
     * Get the discount rate
     * 
     * @return discount rate as a percentage
     */
    public double getDiscountRate() {
        return DISCOUNT_RATE * 100;
    }
    
    @Override
    public String toString() {
        return getStrategyName();
    }
}
