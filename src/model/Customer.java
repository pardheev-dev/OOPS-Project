package model;

import java.io.Serializable;

/**
 * Represents a customer in the hotel reservation system.
 * Implements Serializable for data persistence.
 * 
 * @author Hotel Reservation System
 * @version 1.0
 */
public class Customer implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int customerId;
    private String name;
    private String email;
    private String phone;
    
    /**
     * Default constructor
     */
    public Customer() {
    }
    
    /**
     * Parameterized constructor
     * 
     * @param customerId unique identifier for the customer
     * @param name customer's full name
     * @param email customer's email address
     * @param phone customer's phone number
     */
    public Customer(int customerId, String name, String email, String phone) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }
    
    // Getters and Setters
    public int getCustomerId() {
        return customerId;
    }
    
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    @Override
    public String toString() {
        return String.format("Customer [ID=%d, Name=%s, Email=%s, Phone=%s]",
                           customerId, name, email, phone);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Customer customer = (Customer) obj;
        return customerId == customer.customerId;
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(customerId);
    }
}
