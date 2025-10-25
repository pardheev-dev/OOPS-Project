package persistence;

/**
 * Custom exception thrown when a room is not available for booking.
 * Extends Exception for checked exception handling.
 * 
 * @author Hotel Reservation System
 * @version 1.0
 */
public class RoomNotAvailableException extends Exception {
    private static final long serialVersionUID = 1L;
    
    private int roomId;
    
    /**
     * Default constructor
     */
    public RoomNotAvailableException() {
        super("Room is not available for booking");
    }
    
    /**
     * Constructor with custom message
     * 
     * @param message custom error message
     */
    public RoomNotAvailableException(String message) {
        super(message);
    }
    
    /**
     * Constructor with room ID
     * 
     * @param roomId ID of the unavailable room
     */
    public RoomNotAvailableException(int roomId) {
        super("Room ID " + roomId + " is not available for booking");
        this.roomId = roomId;
    }
    
    /**
     * Constructor with custom message and cause
     * 
     * @param message custom error message
     * @param cause the cause of the exception
     */
    public RoomNotAvailableException(String message, Throwable cause) {
        super(message, cause);
    }
    
    /**
     * Get the room ID that caused the exception
     * 
     * @return room ID
     */
    public int getRoomId() {
        return roomId;
    }
}
