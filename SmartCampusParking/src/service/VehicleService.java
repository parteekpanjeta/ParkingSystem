package service;

import model.Vehicle;
import java.util.ArrayList;
import java.util.Locale;

public class VehicleService {

    // Stores all registered vehicles
    private ArrayList<Vehicle> vehicles;

    // Constructor
    public VehicleService() {
        vehicles = new ArrayList<>();
    }

    // Register a new vehicle
    public void registerVehicle(Vehicle vehicle) {

        // Check whether vehicle is already registered
        for (int i = 0; i < vehicles.size(); i++) {

            if (vehicles.get(i).getVehicleNumber()
                    .equals(vehicle.getVehicleNumber())) {

                System.out.println("Vehicle is already registered!");
                return;
            }
        }

        vehicles.add(vehicle);

        System.out.println("Vehicle registered successfully!");
    }

    // Display all registered vehicles
    public void displayAllVehicles() {

        if (vehicles.isEmpty()) {
            System.out.println("No vehicles registered yet.");
            return;
        }

        System.out.println("\n========== REGISTERED VEHICLES ==========");

        for (int i = 0; i < vehicles.size(); i++) {

            vehicles.get(i).displayDetails();
            System.out.println("-----------------------------------");
        }
    }

    // Search vehicle using vehicle number
    public Vehicle searchByVehicleNumber(String vehicleNumber) {

        vehicleNumber = vehicleNumber.toUpperCase(Locale.ROOT);

        for (int i = 0; i < vehicles.size(); i++) {

            Vehicle vehicle = vehicles.get(i);

            if (vehicle.getVehicleNumber()
                    .equals(vehicleNumber)) {

                return vehicle;
            }
        }

        return null;
    }

    // Search vehicles using student ID
    public void searchByStudentId(String studentId) {

        boolean found = false;

        for (int i = 0; i < vehicles.size(); i++) {

            Vehicle vehicle = vehicles.get(i);

            if (vehicle.getStudentId().equalsIgnoreCase(studentId)) {

                vehicle.displayDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No vehicle found for this Student ID.");
        }
    }

    // Return total number of registered vehicles
    public int getTotalVehicles() {
        return vehicles.size();
    }
}
