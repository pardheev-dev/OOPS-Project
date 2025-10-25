package api;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import model.*;
import manager.BookingManager;
import factory.RoomFactory;
import strategy.PerNightBilling;
import strategy.SeasonalDiscountBilling;
import persistence.RoomNotAvailableException;

import java.io.*;
import java.net.InetSocketAddress;
import java.time.LocalDate;
import java.util.*;
import java.util.Map;
import java.util.stream.Collectors;
import java.nio.charset.StandardCharsets;

/**
 * REST API Server for Hotel Reservation System
 * Provides HTTP endpoints for web frontend integration
 * 
 * @author Hotel Reservation System
 * @version 2.0
 */
public class HotelAPIServer {
    
    private static final int PORT = 8080;
    private static BookingManager bookingManager;
    private static Hotel hotel;
    private static List<Customer> customers;
    private static int customerIdCounter = 1;
    
    public static void main(String[] args) throws Exception {
        // Initialize system
        initializeSystem();
        
        // Create HTTP server
        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);
        
        // API endpoints
        server.createContext("/api/rooms", new RoomsHandler());
        server.createContext("/api/rooms/available", new AvailableRoomsHandler());
        server.createContext("/api/bookings", new BookingsHandler());
        server.createContext("/api/bookings/create", new CreateBookingHandler());
        server.createContext("/api/bookings/cancel", new CancelBookingHandler());
        server.createContext("/api/customers", new CustomersHandler());
        server.createContext("/api/reports", new ReportsHandler());
        server.createContext("/api/billing-strategy", new BillingStrategyHandler());
        server.createContext("/api/health", new HealthCheckHandler());
        
        // Serve static files (HTML, CSS, JS)
        server.createContext("/", new StaticFileHandler());
        
        server.setExecutor(null);
        server.start();
        
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║   🏨 HOTEL RESERVATION SYSTEM - WEB SERVER STARTED   ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("✓ Server running on: http://localhost:" + PORT);
        System.out.println("✓ Open your browser and navigate to the URL above");
        System.out.println();
        System.out.println("API Endpoints:");
        System.out.println("  GET  /api/rooms              - Get all rooms");
        System.out.println("  GET  /api/rooms/available    - Get available rooms");
        System.out.println("  GET  /api/bookings           - Get all bookings");
        System.out.println("  POST /api/bookings/create    - Create booking");
        System.out.println("  POST /api/bookings/cancel    - Cancel booking");
        System.out.println("  GET  /api/customers          - Get all customers");
        System.out.println("  GET  /api/reports            - Get reports");
        System.out.println("  GET  /api/health             - Health check");
        System.out.println();
        System.out.println("Press Ctrl+C to stop the server");
    }
    
    private static void initializeSystem() {
        hotel = new Hotel("Grand Plaza Hotel", "123 Main Street, City Center");
        bookingManager = new BookingManager(new PerNightBilling());
        customers = new ArrayList<>();
        
        // Create sample rooms
        for (int i = 1; i <= 10; i++) {
            hotel.addRoom(RoomFactory.createRoom("Single", 100 + i));
        }
        for (int i = 1; i <= 8; i++) {
            hotel.addRoom(RoomFactory.createRoom("Double", 200 + i));
        }
        for (int i = 1; i <= 5; i++) {
            hotel.addRoom(RoomFactory.createRoom("Suite", 300 + i));
        }
        
        // Add sample customers
        customers.add(new Customer(customerIdCounter++, "John Doe", "john@email.com", "555-0101"));
        customers.add(new Customer(customerIdCounter++, "Jane Smith", "jane@email.com", "555-0102"));
        customers.add(new Customer(customerIdCounter++, "Bob Wilson", "bob@email.com", "555-0103"));
        customers.add(new Customer(customerIdCounter++, "Alice Johnson", "alice@email.com", "555-0104"));
    }
    
    // CORS helper
    private static void setCORSHeaders(HttpExchange exchange) {
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
    }
    
    // JSON helper
    private static void sendJSON(HttpExchange exchange, int statusCode, String json) throws IOException {
        setCORSHeaders(exchange);
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        byte[] response = json.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(statusCode, response.length);
        OutputStream os = exchange.getResponseBody();
        os.write(response);
        os.close();
    }
    
    // Rooms handler
    static class RoomsHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                setCORSHeaders(exchange);
                exchange.sendResponseHeaders(204, -1);
                return;
            }
            
            List<Room> rooms = hotel.getRooms();
            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < rooms.size(); i++) {
                Room room = rooms.get(i);
                if (i > 0) json.append(",");
                json.append("{")
                    .append("\"roomId\":").append(room.getRoomId()).append(",")
                    .append("\"roomNumber\":").append(room.getRoomId()).append(",")
                    .append("\"roomType\":\"").append(room.getRoomType()).append("\",")
                    .append("\"type\":\"").append(room.getRoomType()).append("\",")
                    .append("\"price\":").append(room.getPrice()).append(",")
                    .append("\"basePrice\":").append(room.getPrice()).append(",")
                    .append("\"available\":").append(room.isAvailable()).append(",")
                    .append("\"isAvailable\":").append(room.isAvailable())
                    .append("}");
            }
            json.append("]");
            sendJSON(exchange, 200, json.toString());
        }
    }
    
    // Available rooms handler
    static class AvailableRoomsHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                setCORSHeaders(exchange);
                exchange.sendResponseHeaders(204, -1);
                return;
            }
            
            List<Room> rooms = hotel.getAvailableRooms();
            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < rooms.size(); i++) {
                Room room = rooms.get(i);
                if (i > 0) json.append(",");
                json.append("{")
                    .append("\"roomId\":").append(room.getRoomId()).append(",")
                    .append("\"roomNumber\":").append(room.getRoomId()).append(",")
                    .append("\"roomType\":\"").append(room.getRoomType()).append("\",")
                    .append("\"type\":\"").append(room.getRoomType()).append("\",")
                    .append("\"price\":").append(room.getPrice()).append(",")
                    .append("\"basePrice\":").append(room.getPrice()).append(",")
                    .append("\"available\":").append(room.isAvailable()).append(",")
                    .append("\"isAvailable\":").append(room.isAvailable())
                    .append("}");
            }
            json.append("]");
            sendJSON(exchange, 200, json.toString());
        }
    }
    
    // Bookings handler
    static class BookingsHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                setCORSHeaders(exchange);
                exchange.sendResponseHeaders(204, -1);
                return;
            }
            
            List<Booking> bookings = bookingManager.getAllBookings();
            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < bookings.size(); i++) {
                Booking booking = bookings.get(i);
                if (i > 0) json.append(",");
                json.append("{")
                    .append("\"bookingId\":").append(booking.getBookingId()).append(",")
                    .append("\"customerName\":\"").append(booking.getCustomer().getName()).append("\",")
                    .append("\"roomId\":").append(booking.getRoom().getRoomId()).append(",")
                    .append("\"roomNumber\":").append(booking.getRoom().getRoomId()).append(",")
                    .append("\"roomType\":\"").append(booking.getRoom().getRoomType()).append("\",")
                    .append("\"checkInDate\":\"").append(booking.getCheckInDate()).append("\",")
                    .append("\"checkOutDate\":\"").append(booking.getCheckOutDate()).append("\",")
                    .append("\"totalAmount\":").append(booking.getTotalAmount()).append(",")
                    .append("\"status\":\"").append(booking.getStatus()).append("\"")
                    .append("}");
            }
            json.append("]");
            sendJSON(exchange, 200, json.toString());
        }
    }
    
    // Create booking handler
    static class CreateBookingHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                setCORSHeaders(exchange);
                exchange.sendResponseHeaders(204, -1);
                return;
            }
            
            if (!"POST".equals(exchange.getRequestMethod())) {
                sendJSON(exchange, 405, "{\"error\":\"Method not allowed\"}");
                return;
            }
            
            try {
                // Read request body
                InputStreamReader isr = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8);
                BufferedReader br = new BufferedReader(isr);
                String body = br.lines().collect(Collectors.joining());
                
                // Parse JSON manually (simple parsing)
                int customerId = extractInt(body, "customerId");
                int roomId = 0;
                // Try to get roomId first, then roomNumber if not found
                try {
                    roomId = extractInt(body, "roomId");
                } catch (Exception e) {
                    roomId = extractInt(body, "roomNumber");
                }
                String checkIn = extractString(body, "checkInDate");
                String checkOut = extractString(body, "checkOutDate");
                
                // Find customer and room
                Customer customer = customers.stream()
                    .filter(c -> c.getCustomerId() == customerId)
                    .findFirst()
                    .orElse(null);
                    
                Room room = hotel.getRoomById(roomId);
                
                if (customer == null || room == null) {
                    sendJSON(exchange, 400, "{\"error\":\"Invalid customer or room\"}");
                    return;
                }
                
                // Create booking
                LocalDate checkInDate = LocalDate.parse(checkIn);
                LocalDate checkOutDate = LocalDate.parse(checkOut);
                
                Booking booking = bookingManager.bookRoom(customer, room, checkInDate, checkOutDate);
                
                String json = "{\"success\":true,\"bookingId\":" + booking.getBookingId() + 
                             ",\"message\":\"Booking created successfully\"}";
                sendJSON(exchange, 200, json);
                
            } catch (RoomNotAvailableException e) {
                sendJSON(exchange, 400, "{\"error\":\"Room not available\"}");
            } catch (Exception e) {
                sendJSON(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
            }
        }
    }
    
    // Cancel booking handler
    static class CancelBookingHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                setCORSHeaders(exchange);
                exchange.sendResponseHeaders(204, -1);
                return;
            }
            
            if (!"POST".equals(exchange.getRequestMethod())) {
                sendJSON(exchange, 405, "{\"error\":\"Method not allowed\"}");
                return;
            }
            
            try {
                InputStreamReader isr = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8);
                BufferedReader br = new BufferedReader(isr);
                String body = br.lines().collect(Collectors.joining());
                
                int bookingId = extractInt(body, "bookingId");
                boolean cancelled = bookingManager.cancelBooking(bookingId);
                
                if (cancelled) {
                    sendJSON(exchange, 200, "{\"success\":true,\"message\":\"Booking cancelled\"}");
                } else {
                    sendJSON(exchange, 400, "{\"error\":\"Could not cancel booking\"}");
                }
            } catch (Exception e) {
                sendJSON(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
            }
        }
    }
    
    // Customers handler
    static class CustomersHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                setCORSHeaders(exchange);
                exchange.sendResponseHeaders(204, -1);
                return;
            }
            
            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < customers.size(); i++) {
                Customer customer = customers.get(i);
                if (i > 0) json.append(",");
                json.append("{")
                    .append("\"customerId\":").append(customer.getCustomerId()).append(",")
                    .append("\"name\":\"").append(customer.getName()).append("\",")
                    .append("\"email\":\"").append(customer.getEmail()).append("\",")
                    .append("\"phone\":\"").append(customer.getPhone()).append("\"")
                    .append("}");
            }
            json.append("]");
            sendJSON(exchange, 200, json.toString());
        }
    }
    
    // Reports handler
    static class ReportsHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                setCORSHeaders(exchange);
                exchange.sendResponseHeaders(204, -1);
                return;
            }
            
            List<Booking> bookings = bookingManager.getAllBookings();
            double totalRevenue = bookings.stream()
                .mapToDouble(Booking::getTotalAmount)
                .sum();
            double averageBookingValue = bookings.isEmpty() ? 0 : totalRevenue / bookings.size();
            
            long activeBookings = bookings.stream()
                .filter(b -> "CONFIRMED".equals(b.getStatus()))
                .count();
            long cancelledBookings = bookings.stream()
                .filter(b -> "CANCELLED".equals(b.getStatus()))
                .count();
            
            List<Room> rooms = hotel.getRooms();
            long occupiedRooms = rooms.stream().filter(r -> !r.isAvailable()).count();
            long availableRooms = rooms.stream().filter(Room::isAvailable).count();
            
            // Room type distribution
            Map<String, Long> roomTypeDistribution = rooms.stream()
                .collect(Collectors.groupingBy(Room::getRoomType, Collectors.counting()));
            
            StringBuilder json = new StringBuilder("{");
            json.append("\"totalRevenue\":").append(totalRevenue).append(",");
            json.append("\"averageBookingValue\":").append(averageBookingValue).append(",");
            json.append("\"totalBookings\":").append(bookings.size()).append(",");
            json.append("\"activeBookings\":").append(activeBookings).append(",");
            json.append("\"cancelledBookings\":").append(cancelledBookings).append(",");
            json.append("\"occupancyRate\":").append(hotel.getOccupancyRate()).append(",");
            json.append("\"occupiedRooms\":").append(occupiedRooms).append(",");
            json.append("\"availableRooms\":").append(availableRooms).append(",");
            json.append("\"totalRooms\":").append(rooms.size()).append(",");
            json.append("\"totalCustomers\":").append(customers.size()).append(",");
            json.append("\"roomTypeDistribution\":{");
            boolean first = true;
            for (Map.Entry<String, Long> entry : roomTypeDistribution.entrySet()) {
                if (!first) json.append(",");
                json.append("\"").append(entry.getKey()).append("\":").append(entry.getValue());
                first = false;
            }
            json.append("}}");
            
            sendJSON(exchange, 200, json.toString());
        }
    }
    
    // Billing strategy handler
    static class BillingStrategyHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                setCORSHeaders(exchange);
                exchange.sendResponseHeaders(204, -1);
                return;
            }
            
            if ("POST".equals(exchange.getRequestMethod())) {
                InputStreamReader isr = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8);
                BufferedReader br = new BufferedReader(isr);
                String body = br.lines().collect(Collectors.joining());
                
                String strategy = extractString(body, "strategy");
                
                if ("seasonal".equals(strategy)) {
                    bookingManager.setBillingStrategy(new SeasonalDiscountBilling());
                } else {
                    bookingManager.setBillingStrategy(new PerNightBilling());
                }
                
                sendJSON(exchange, 200, "{\"success\":true,\"strategy\":\"" + strategy + "\"}");
            } else {
                String current = bookingManager.getBillingStrategy().getStrategyName();
                sendJSON(exchange, 200, "{\"strategy\":\"" + current + "\"}");
            }
        }
    }
    
    // Health check handler
    static class HealthCheckHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                setCORSHeaders(exchange);
                exchange.sendResponseHeaders(204, -1);
                return;
            }
            
            String json = "{\"status\":\"ok\",\"totalRooms\":" + hotel.getTotalRooms() + 
                         ",\"occupancyRate\":" + hotel.getOccupancyRate() + "}";
            sendJSON(exchange, 200, json);
        }
    }
    
    // Static file handler
    static class StaticFileHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            if ("/".equals(path)) {
                path = "/index.html";
            }
            
            File file = new File("web" + path);
            if (!file.exists() || file.isDirectory()) {
                String response = "404 Not Found";
                exchange.sendResponseHeaders(404, response.length());
                exchange.getResponseBody().write(response.getBytes());
                exchange.getResponseBody().close();
                return;
            }
            
            String contentType = getContentType(path);
            exchange.getResponseHeaders().set("Content-Type", contentType);
            
            byte[] fileBytes = java.nio.file.Files.readAllBytes(file.toPath());
            exchange.sendResponseHeaders(200, fileBytes.length);
            exchange.getResponseBody().write(fileBytes);
            exchange.getResponseBody().close();
        }
        
        private String getContentType(String path) {
            if (path.endsWith(".html")) return "text/html";
            if (path.endsWith(".css")) return "text/css";
            if (path.endsWith(".js")) return "application/javascript";
            if (path.endsWith(".json")) return "application/json";
            if (path.endsWith(".png")) return "image/png";
            if (path.endsWith(".jpg") || path.endsWith(".jpeg")) return "image/jpeg";
            return "text/plain";
        }
    }
    
    // Simple JSON parsing helpers
    private static int extractInt(String json, String key) {
        String search = "\"" + key + "\":";
        int start = json.indexOf(search) + search.length();
        int end = json.indexOf(",", start);
        if (end == -1) end = json.indexOf("}", start);
        return Integer.parseInt(json.substring(start, end).trim());
    }
    
    private static String extractString(String json, String key) {
        String search = "\"" + key + "\":\"";
        int start = json.indexOf(search) + search.length();
        int end = json.indexOf("\"", start);
        return json.substring(start, end);
    }
}
