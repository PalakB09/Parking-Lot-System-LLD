package org.example;

import org.example.models.*;
import org.example.services.*;

import java.util.*;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ParkingLot lot = ParkingLot.getInstance();


        lot.addParkingSpot(ParkingSpotFactory.createParkingSpot(SpotType.CAR, 1));
        lot.addParkingSpot(ParkingSpotFactory.createParkingSpot(SpotType.BIKE, 2));
        lot.addParkingSpot(ParkingSpotFactory.createParkingSpot(SpotType.TRUCK, 3));


        Map<String, ParkingTicket> activeTickets = new HashMap<>();

        boolean exit = false;
        while (!exit) {
            System.out.println("\n===== Parking Lot Menu =====");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Exit Vehicle");
            System.out.println("3. View Active Tickets");
            System.out.println("4. Exit App");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: {
                    System.out.print("Enter vehicle type (CAR/BIKE/TRUCK): ");
                    String type = scanner.nextLine().toUpperCase();
                    System.out.print("Enter vehicle number: ");
                    String number = scanner.nextLine();

                    Vehicle vehicle;
                    switch (type) {
                        case "CAR":
                            vehicle = new Car(number);
                            break;
                        case "BIKE":
                            vehicle = new Bike(number);
                            break;
                        case "TRUCK":
                            vehicle = new Truck(number);
                            break;
                        default:
                            System.out.println("Invalid vehicle type.");
                            break;
                    }

                    vehicle = switch (type) {
                        case "CAR" -> new Car(number);
                        case "BIKE" -> new Bike(number);
                        case "TRUCK" -> new Truck(number);
                        default -> null;
                    };

                    if (vehicle == null) break;

                    boolean parked = lot.parkVehicle(vehicle);
                    if (!parked) {
                        System.out.println("No available parking spot for this vehicle type.");
                    } else {
                        ParkingSpot spot = lot.getSpotForVehicle(vehicle);
                        ParkingTicket ticket = new ParkingTicket(vehicle, spot);
                        activeTickets.put(number, ticket);
                        System.out.println("Vehicle Parked. Ticket Issued:\n" + ticket);
                    }
                    break;
                }

                case 2: {
                    System.out.print("Enter vehicle number to exit: ");
                    String number = scanner.nextLine();
                    ParkingTicket ticket = activeTickets.get(number);
                    if (ticket == null) {
                        System.out.println("No active ticket found for this vehicle.");
                    } else {
                        ticket.markExit();
                        PricingService pricingService = new PricingService();
                        double price = pricingService.calculatePrice(ticket);
                        ticket.setPrice(price);

                        lot.removeVehicle(ticket.getVehicle());

                        System.out.println("Vehicle Exited. Exit Time: " + ticket.getExitTime());
                        System.out.println("Amount to Pay: " + ticket.getPrice());
                        System.out.println("Final Ticket:\n" + ticket);
                        activeTickets.remove(number);
                    }
                    break;
                }

                case 3: {
                    if (activeTickets.isEmpty()) {
                        System.out.println("No active parked vehicles.");
                    } else {
                        System.out.println("Active Tickets:");
                        for (ParkingTicket t : activeTickets.values()) {
                            System.out.println(t);
                        }
                    }
                    break;
                }

                case 4: {
                    exit = true;
                    System.out.println("Exiting Parking Lot App.");
                    break;
                }

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }
}
