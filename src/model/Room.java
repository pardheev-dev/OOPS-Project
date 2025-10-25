package model;

import java.io.Serializable;

/**
 * Abstract base class representing a hotel room.
 * Implements Serializable for data persistence.
 * 
 * @author Hotel Reservation System
 * @version 1.0
 */
public abstract class Room implements Serializable {
    private static final long serialVersionUID = 1L;
    
    protected int roomId;
    protected double price;
    protected boolean available;
    protected String roomType;
    
    /**
     * Default constructor
     */
    public Room() {
        this.available = true;
    }
    
    /**
     * Parameterized constructor
     * 
     * @param roomId unique identifier for the room
     * @param price base price per night
     * @param roomType type of room (Single, Double, Suite)
     */
    public Room(int roomId, double price, String roomType) {
        this.roomId = roomId;
        this.price = price;
        this.available = true;
        this.roomType = roomType;
    }
    
    // Getters and Setters
    public int getRoomId() {
        return roomId;
    }
    
    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public boolean isAvailable() {
        return available;
    }
    
    public void setAvailable(boolean available) {
        this.available = available;
    }
    
    public String getRoomType() {
        return roomType;
    }
    
    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }
    
    /**
     * Abstract method to get room details
     * 
     * @return String representation of room details
     */
    public abstract String getRoomDetails();
    
    @Override
    public String toString() {
        return "Room [ID=" + roomId + ", Type=" + roomType + 
               ", Price=$" + price + ", Available=" + available + "]";
    }
}
