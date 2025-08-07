package org.example.models;

public class Bike extends Vehicle {
    public Bike(String licensePlateNumber) {
        super(licensePlateNumber);
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.BIKE;
    }
}
