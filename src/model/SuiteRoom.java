package model;

/**
 * Represents a Suite Room in the hotel.
 * Extends Room class with luxury suite specifications.
 * 
 * @author Hotel Reservation System
 * @version 1.0
 */
public class SuiteRoom extends Room {
    private static final long serialVersionUID = 1L;
    private static final String ROOM_TYPE = "Suite";
    private static final double BASE_PRICE = 300.0;
    
    /**
     * Default constructor
     */
    public SuiteRoom() {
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
    public SuiteRoom(int roomId, double price) {
        super(roomId, price, ROOM_TYPE);
    }
    
    /**
     * Constructor with default price
     * 
     * @param roomId unique identifier for the room
     */
    public SuiteRoom(int roomId) {
        super(roomId, BASE_PRICE, ROOM_TYPE);
    }
    
    @Override
    public String getRoomDetails() {
        return String.format("Suite Room - ID: %d, Price: $%.2f/night, Available: %s, " +
                           "Features: King Bed, Living Room, WiFi, Smart TV, Mini Bar, " +
                           "Kitchen, Balcony, Premium Amenities",
                           roomId, price, available ? "Yes" : "No");
    }
}
