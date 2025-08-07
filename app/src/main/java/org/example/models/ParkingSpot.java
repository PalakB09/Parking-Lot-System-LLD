package org.example.models;

public abstract class ParkingSpot {
    protected int spotNumber;
    protected boolean isOccupied;
    protected Vehicle currentVehicle;

    public ParkingSpot(int spotNumber) {
        this.spotNumber = spotNumber;
        this.isOccupied = false;
        this.currentVehicle = null;
    }

    public boolean isAvailable() {
        return !isOccupied;
    }

    public void assignVehicle(Vehicle vehicle) {
        this.currentVehicle = vehicle;
        this.isOccupied = true;
    }

    public void removeVehicle() {
        this.currentVehicle = null;
        this.isOccupied = false;
    }

    public abstract SpotType getSpotType();

    public int getSpotNumber() {
        return spotNumber;
    }

    public Vehicle getCurrentVehicle() {
        return currentVehicle;
    }
}
