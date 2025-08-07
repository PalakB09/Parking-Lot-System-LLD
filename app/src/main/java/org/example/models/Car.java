package org.example.models;

public class Car extends Vehicle {
    public Car(String licensePlateNumber) {
        super(licensePlateNumber);
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.CAR;
    }
}
