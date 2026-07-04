package model;

import java.time.LocalDateTime;
import java.util.List;

public class Ticket {
    private String ticketId;
    private String trainNumber;
    private String userId; // The primary user who booked the ticket
    private List<PassengerDetail> passengers; // Changed from single PassengerDetail
    private LocalDateTime bookingTime;
    private String status;
    private double price;
    private String source;
    private String destination;

    public Ticket(String id, String tn, String userId, List<PassengerDetail> passengers, LocalDateTime bt, String src, String dest, String status, double price) {
        this.ticketId = id;
        this.trainNumber = tn;
        this.userId = userId;
        this.passengers = passengers; // Updated constructor
        this.bookingTime = bt;
        this.source = src;
        this.destination = dest;
        this.status = status;
        this.price = price;
    }

    public String getTicketId() { return ticketId; }
    public String getTrainNumber() { return trainNumber; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public String getStatus() { return status; }
    public double getPrice() { return price; }
    public String getUserId() { return userId; }

    // Updated getter to return a list
    public List<PassengerDetail> getPassengers() { return passengers; }
}