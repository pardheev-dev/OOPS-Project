package factory;

import model.Room;
import model.SingleRoom;
import model.DoubleRoom;
import model.SuiteRoom;

/**
 * Factory class for creating different types of rooms.
 * Implements the Factory Design Pattern for room creation.
 * 
 * @author Hotel Reservation System
 * @version 1.0
 */
public class RoomFactory {
    
    /**
     * Room type constants
     */
    public static final String SINGLE = "Single";
    public static final String DOUBLE = "Double";
    public static final String SUITE = "Suite";
    
    /**
     * Creates a room based on the specified type
     * 
     * @param roomType type of room to create (Single, Double, Suite)
     * @param roomId unique identifier for the room
     * @return Room object of the specified type
     * @throws IllegalArgumentException if room type is invalid
     */
    public static Room createRoom(String roomType, int roomId) {
        if (roomType == null || roomType.trim().isEmpty()) {
            throw new IllegalArgumentException("Room type cannot be null or empty");
        }
        
        switch (roomType.toLowerCase()) {
            case "single":
                return new SingleRoom(roomId);
            case "double":
                return new DoubleRoom(roomId);
            case "suite":
                return new SuiteRoom(roomId);
            default:
                throw new IllegalArgumentException("Invalid room type: " + roomType + 
                    ". Valid types are: Single, Double, Suite");
        }
    }
    
    /**
     * Creates a room with custom price
     * 
     * @param roomType type of room to create (Single, Double, Suite)
     * @param roomId unique identifier for the room
     * @param price custom price per night
     * @return Room object of the specified type with custom price
     * @throws IllegalArgumentException if room type is invalid or price is negative
     */
    public static Room createRoom(String roomType, int roomId, double price) {
        if (roomType == null || roomType.trim().isEmpty()) {
            throw new IllegalArgumentException("Room type cannot be null or empty");
        }
        
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        
        switch (roomType.toLowerCase()) {
            case "single":
                return new SingleRoom(roomId, price);
            case "double":
                return new DoubleRoom(roomId, price);
            case "suite":
                return new SuiteRoom(roomId, price);
            default:
                throw new IllegalArgumentException("Invalid room type: " + roomType + 
                    ". Valid types are: Single, Double, Suite");
        }
    }
    
    /**
     * Get default price for a room type
     * 
     * @param roomType type of room
     * @return default price for the room type
     */
    public static double getDefaultPrice(String roomType) {
        switch (roomType.toLowerCase()) {
            case "single":
                return 100.0;
            case "double":
                return 150.0;
            case "suite":
                return 300.0;
            default:
                throw new IllegalArgumentException("Invalid room type: " + roomType);
        }
    }
}
