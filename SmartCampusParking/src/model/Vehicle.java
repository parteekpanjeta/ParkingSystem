package model;

import java.util.Locale;

public abstract class Vehicle {

    // Private data members (Encapsulation)
    private String vehicleNumber;
    private String ownerName;
    private String studentId;

    // Constructor
    public Vehicle(String vehicleNumber, String ownerName, String studentId) {

        this.vehicleNumber = vehicleNumber.toUpperCase(Locale.ROOT);
        this.ownerName = ownerName;
        this.studentId = studentId;
    }

    // Getters
    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getStudentId() {
        return studentId;
    }

    // Abstract method (Abstraction)
    public abstract VehicleType getVehicleType();

    // Display vehicle details
    public void displayDetails() {

        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Student ID: " + studentId);
        System.out.println("Vehicle Type: " + getVehicleType());
    }
}
