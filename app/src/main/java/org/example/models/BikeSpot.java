package org.example.models;

public class BikeSpot extends ParkingSpot {
    public BikeSpot(int spotNumber) {
        super(spotNumber);
    }

    @Override
    public SpotType getSpotType() {
        return SpotType.BIKE;
    }
}

