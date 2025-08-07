package org.example.models;

public class Truck extends Vehicle {
    public Truck(String licensePlateNumber) {
        super(licensePlateNumber);
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.TRUCK;
    }
}
