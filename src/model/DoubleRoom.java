package model;

/**
 * Represents a Double Room in the hotel.
 * Extends Room class with double occupancy specifications.
 * 
 * @author Hotel Reservation System
 * @version 1.0
 */
public class DoubleRoom extends Room {
    private static final long serialVersionUID = 1L;
    private static final String ROOM_TYPE = "Double";
    private static final double BASE_PRICE = 150.0;
    
    /**
     * Default constructor
     */
    public DoubleRoom() {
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
    public DoubleRoom(int roomId, double price) {
        super(roomId, price, ROOM_TYPE);
    }
    
    /**
     * Constructor with default price
     * 
     * @param roomId unique identifier for the room
     */
    public DoubleRoom(int roomId) {
        super(roomId, BASE_PRICE, ROOM_TYPE);
    }
    
    @Override
    public String getRoomDetails() {
        return String.format("Double Room - ID: %d, Price: $%.2f/night, Available: %s, " +
                           "Features: 1 Double Bed, WiFi, TV, Mini Bar, Work Desk",
                           roomId, price, available ? "Yes" : "No");
    }
}
