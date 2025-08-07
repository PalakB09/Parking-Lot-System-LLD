package org.example.models;

public class TruckSpot extends ParkingSpot {
    public TruckSpot(int spotNumber) {
        super(spotNumber);
    }

    @Override
    public SpotType getSpotType() {
        return SpotType.TRUCK;
    }
}
