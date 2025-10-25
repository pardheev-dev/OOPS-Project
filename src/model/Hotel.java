package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a hotel managing multiple rooms.
 * Implements Serializable for data persistence.
 * 
 * @author Hotel Reservation System
 * @version 1.0
 */
public class Hotel implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String hotelName;
    private String address;
    private List<Room> rooms;
    
    /**
     * Default constructor
     */
    public Hotel() {
        this.rooms = new ArrayList<>();
    }
    
    /**
     * Parameterized constructor
     * 
     * @param hotelName name of the hotel
     * @param address hotel address
     */
    public Hotel(String hotelName, String address) {
        this.hotelName = hotelName;
        this.address = address;
        this.rooms = new ArrayList<>();
    }
    
    /**
     * Add a room to the hotel
     * 
     * @param room room to be added
     */
    public void addRoom(Room room) {
        rooms.add(room);
    }
    
    /**
     * Remove a room from the hotel
     * 
     * @param roomId ID of the room to remove
     * @return true if removed successfully
     */
    public boolean removeRoom(int roomId) {
        return rooms.removeIf(room -> room.getRoomId() == roomId);
    }
    
    /**
     * Get a room by ID
     * 
     * @param roomId ID of the room
     * @return Room object or null if not found
     */
    public Room getRoomById(int roomId) {
        return rooms.stream()
                   .filter(room -> room.getRoomId() == roomId)
                   .findFirst()
                   .orElse(null);
    }
    
    /**
     * Get all available rooms
     * 
     * @return list of available rooms
     */
    public List<Room> getAvailableRooms() {
        return rooms.stream()
                   .filter(Room::isAvailable)
                   .collect(Collectors.toList());
    }
    
    /**
     * Get available rooms by type
     * 
     * @param roomType type of room (Single, Double, Suite)
     * @return list of available rooms of specified type
     */
    public List<Room> getAvailableRoomsByType(String roomType) {
        return rooms.stream()
                   .filter(room -> room.isAvailable() && room.getRoomType().equalsIgnoreCase(roomType))
                   .collect(Collectors.toList());
    }
    
    /**
     * Calculate occupancy rate
     * 
     * @return occupancy percentage
     */
    public double getOccupancyRate() {
        if (rooms.isEmpty()) return 0.0;
        long occupiedRooms = rooms.stream()
                                 .filter(room -> !room.isAvailable())
                                 .count();
        return (occupiedRooms * 100.0) / rooms.size();
    }
    
    /**
     * Get total number of rooms
     * 
     * @return total room count
     */
    public int getTotalRooms() {
        return rooms.size();
    }
    
    // Getters and Setters
    public String getHotelName() {
        return hotelName;
    }
    
    public void setHotelName(String hotelName) {
        this.hotelName = hotelName;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public List<Room> getRooms() {
        return new ArrayList<>(rooms);
    }
    
    public void setRooms(List<Room> rooms) {
        this.rooms = rooms;
    }
    
    @Override
    public String toString() {
        return String.format("Hotel [Name=%s, Address=%s, Total Rooms=%d, Occupancy=%.2f%%]",
                           hotelName, address, getTotalRooms(), getOccupancyRate());
    }
}
