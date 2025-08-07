package org.example.models;

public class CarSpot extends ParkingSpot {
    public CarSpot(int spotNumber) {
        super(spotNumber);
    }

    @Override
    public SpotType getSpotType() {
        return SpotType.CAR;
    }
}
