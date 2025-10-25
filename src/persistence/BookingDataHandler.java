package persistence;

import model.Booking;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles data persistence for bookings using serialization.
 * Provides methods to save and load booking data from files.
 * 
 * @author Hotel Reservation System
 * @version 1.0
 */
public class BookingDataHandler {
    
    private static final String DEFAULT_FILE_NAME = "bookings.dat";
    private String fileName;
    
    /**
     * Default constructor using default file name
     */
    public BookingDataHandler() {
        this.fileName = DEFAULT_FILE_NAME;
    }
    
    /**
     * Constructor with custom file name
     * 
     * @param fileName name of the file to store bookings
     */
    public BookingDataHandler(String fileName) {
        this.fileName = fileName;
    }
    
    /**
     * Save bookings to file using serialization
     * 
     * @param bookings list of bookings to save
     * @throws IOException if file write operation fails
     */
    public void saveBookings(List<Booking> bookings) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(fileName))) {
            oos.writeObject(bookings);
            System.out.println("Bookings saved successfully to " + fileName);
        } catch (IOException e) {
            System.err.println("Error saving bookings: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Load bookings from file using deserialization
     * 
     * @return list of bookings loaded from file
     * @throws IOException if file read operation fails
     * @throws ClassNotFoundException if Booking class is not found during deserialization
     */
    @SuppressWarnings("unchecked")
    public List<Booking> loadBookings() throws IOException, ClassNotFoundException {
        File file = new File(fileName);
        
        // Return empty list if file doesn't exist
        if (!file.exists()) {
            System.out.println("No existing booking file found. Starting fresh.");
            return new ArrayList<>();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(fileName))) {
            List<Booking> bookings = (List<Booking>) ois.readObject();
            System.out.println("Bookings loaded successfully from " + fileName);
            return bookings;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading bookings: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Check if booking file exists
     * 
     * @return true if file exists, false otherwise
     */
    public boolean fileExists() {
        return new File(fileName).exists();
    }
    
    /**
     * Delete the booking file
     * 
     * @return true if file was deleted, false otherwise
     */
    public boolean deleteFile() {
        File file = new File(fileName);
        if (file.exists()) {
            return file.delete();
        }
        return false;
    }
    
    /**
     * Get the file name being used
     * 
     * @return file name
     */
    public String getFileName() {
        return fileName;
    }
    
    /**
     * Set the file name to use
     * 
     * @param fileName new file name
     */
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
}
