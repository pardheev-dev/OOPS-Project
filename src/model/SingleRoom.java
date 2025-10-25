package model;

/**
 * Represents a Single Room in the hotel.
 * Extends Room class with single occupancy specifications.
 * 
 * @author Hotel Reservation System
 * @version 1.0
 */
public class SingleRoom extends Room {
    private static final long serialVersionUID = 1L;
    private static final String ROOM_TYPE = "Single";
    private static final double BASE_PRICE = 100.0;
    
    /**
     * Default constructor
     */
    public SingleRoom() {
        super();
        this.roomType = ROOM_TYPE;
        this.price = BASE_PRICE;
    }
    
    /**
     * Parameterized constructor
     * 
     * @param roomId unique identifier for the room
     * @param price custom price per night
     */
    public SingleRoom(int roomId, double price) {
        super(roomId, price, ROOM_TYPE);
    }
    
    /**
     * Constructor with default price
     * 
     * @param roomId unique identifier for the room
     */
    public SingleRoom(int roomId) {
        super(roomId, BASE_PRICE, ROOM_TYPE);
    }
    
    @Override
    public String getRoomDetails() {
        return String.format("Single Room - ID: %d, Price: $%.2f/night, Available: %s, " +
                           "Features: 1 Single Bed, WiFi, TV, Mini Bar",
                           roomId, price, available ? "Yes" : "No");
    }
}
