package org.example.services;

import org.example.models.ParkingTicket;

public class PricingService {

    // Basic rate (e.g., ₹0.2 per minute)
    private static final double RATE_PER_MINUTE = 0.2;

    public double calculatePrice(ParkingTicket ticket) {
        long duration = ticket.getDurationInMinutes();

        // Minimum 1 minute charge if duration is zero (instant exit)
        if (duration == 0) {
            duration = 1;
        }

        return duration * RATE_PER_MINUTE;
    }
}
