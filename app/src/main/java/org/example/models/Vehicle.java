package org.example.models;

public abstract class Vehicle {
    protected String licensePlateNumber;

    public Vehicle(String licensePlateNumber) {
        this.licensePlateNumber = licensePlateNumber;
    }

    public String getLicensePlateNumber() {
        return licensePlateNumber;
    }

    public abstract VehicleType getVehicleType();
}
