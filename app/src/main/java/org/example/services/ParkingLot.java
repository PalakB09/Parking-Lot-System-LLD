package org.example.services;

import org.example.models.ParkingSpot;
import org.example.models.SpotType;
import org.example.models.Vehicle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLot {
    private static ParkingLot instance;

    private List<ParkingSpot> spots;
    private Map<Vehicle, ParkingSpot> vehicleSpotMap;

    // Private constructor
    private ParkingLot() {
        spots = new ArrayList<>();
        vehicleSpotMap = new HashMap<>();
    }

    // Singleton instance method
    public static ParkingLot getInstance() {
        if (instance == null) {
            instance = new ParkingLot();
        }
        return instance;
    }

    public void addParkingSpot(ParkingSpot spot) {
        spots.add(spot);
    }

    public boolean parkVehicle(Vehicle vehicle) {
        for (ParkingSpot spot : spots) {
            // ✅ Fixed duplicate and malformed for-loop and logic
            if (spot.isAvailable() && canFitVehicle(vehicle, spot)) {
                spot.assignVehicle(vehicle);  // ⛳ This method should mark spot as full and associate the vehicle
                vehicleSpotMap.put(vehicle, spot);
                System.out.println("Parked: " + vehicle.getLicensePlateNumber() + " at Spot " + spot.getSpotNumber());
                return true;
            }
        }
        System.out.println("No available spot for " + vehicle.getLicensePlateNumber());
        return false;
    }

    public void removeVehicle(Vehicle vehicle) {
        if (!vehicleSpotMap.containsKey(vehicle)) {
            System.out.println("Vehicle not found in parking.");
            return;
        }
        ParkingSpot spot = vehicleSpotMap.get(vehicle);
        spot.removeVehicle();  // ⛳ This should mark spot as available again
        vehicleSpotMap.remove(vehicle);
        System.out.println("Vehicle " + vehicle.getLicensePlateNumber() + " left spot " + spot.getSpotNumber());
    }

    public int getAvailableSpots() {
        int count = 0;
        for (ParkingSpot spot : spots) {
            if (spot.isAvailable()) count++;
        }
        return count;
    }

    private boolean canFitVehicle(Vehicle vehicle, ParkingSpot spot) {
        // This method assumes only exact type match, can be modified for more flexibility
        switch (vehicle.getVehicleType()) {
            case CAR:
                return spot.getSpotType() == SpotType.CAR;
            case BIKE:
                return spot.getSpotType() == SpotType.BIKE;
            case TRUCK:
                return spot.getSpotType() == SpotType.TRUCK;
            default:
                return false;
        }
    }
    public ParkingSpot getSpotForVehicle(Vehicle vehicle) {
        return vehicleSpotMap.get(vehicle);
    }

}
