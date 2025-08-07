package org.example.services;

import org.example.models.*;

public class ParkingSpotFactory {

    public static ParkingSpot createParkingSpot(SpotType type, int spotNumber) {
        return switch (type) {
            case CAR -> new CarSpot(spotNumber);
            case BIKE -> new BikeSpot(spotNumber);
            case TRUCK -> new TruckSpot(spotNumber);
            default -> throw new IllegalArgumentException("Invalid Spot Type: " + type);
        };
    }
}
