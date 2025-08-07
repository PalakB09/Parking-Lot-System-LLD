package org.example.models;

import java.time.LocalDateTime;
import java.util.UUID;

public class ParkingTicket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final ParkingSpot spot;
    private final LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double price;

    public ParkingTicket(Vehicle vehicle, ParkingSpot spot) {
        this.ticketId = UUID.randomUUID().toString();
        this.vehicle = vehicle;
        this.spot = spot;
        this.entryTime = LocalDateTime.now();
        this.exitTime = null;
        this.price = 0.0;
    }

    public void markExit() {
        this.exitTime = LocalDateTime.now();
    }

    public long getDurationInMinutes() {
        if (exitTime == null) {
            return 0;
        }
        return java.time.Duration.between(entryTime, exitTime).toMinutes();
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getSpot() {
        return spot;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Ticket ID: " + ticketId +
                ", Vehicle: " + vehicle.getLicensePlateNumber() +
                ", Spot: " + spot.getSpotNumber() +
                ", Entry: " + entryTime +
                ", Exit: " + (exitTime != null ? exitTime : "In Progress") +
                ", Price: " + price;
    }
}
