import java.util.Scanner;
import java.util.Locale;

import model.*;
import service.*;
import exception.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Creating objects of all services
        Admin admin = new Admin("A101", "admin", "admin123");

        VehicleService vehicleService = new VehicleService();

        ParkingService parkingService = new ParkingService();

        ReportService reportService =
                new ReportService(parkingService);

        System.out.println("======================================");
        System.out.println("   SMART CAMPUS PARKING SYSTEM");
        System.out.println("======================================");

        // Admin login
        if (!adminLogin(admin)) {
            System.out.println("Maximum login attempts reached.");
            System.out.println("Exiting application...");
            return;
        }

        System.out.println("\nWelcome, " + admin.getUsername() + "!");
        System.out.println("120 predefined parking slots loaded:");
        System.out.println("Zone A: 40 Car slots | Zone B: 40 Bike slots | Zone C: 40 Electric Car slots");

        // Main application loop
        displayMenu();

        while (true) {

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    registerVehicle(vehicleService);
                    break;

                case 2:
                    vehicleService.displayAllVehicles();
                    break;

                case 3:
                    searchVehicle(vehicleService);
                    break;

                case 4:
                    addParkingSlot(parkingService);
                    break;

                case 5:
                    parkingService.displayAllSlots();
                    break;

                case 6:
                    parkingService.displayAvailableSlots();
                    break;

                case 7:
                    parkVehicle(vehicleService, parkingService);
                    break;

                case 8:
                    releaseVehicle(parkingService);
                    break;

                case 9:
                    findVehicle(parkingService);
                    break;

                case 10:
                    parkingService.displayParkingHistory();
                    break;

                case 11:
                    reportService.displayOccupancyReport();
                    break;

                case 12:
                    reportService.displayParkingSummary();
                    break;

                case 0:
                    System.out.println("\nThank you for using Smart Campus Parking System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

            if (choice != 0) {
                System.out.println("\nReturning to Main Menu...\n");
            }
        }
    }

    // Admin login
    public static boolean adminLogin(Admin admin) {

        int attempts = 3;

        while (attempts > 0) {

            System.out.print("\nEnter Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            if (admin.login(username, password)) {

                System.out.println("\nLogin Successful!");
                return true;
            }

            attempts--;

            System.out.println("Invalid credentials!");

            if (attempts > 0) {
                System.out.println("Attempts remaining: " + attempts);
            }
        }

        return false;
    }

    // Display menu
    public static void displayMenu() {

        System.out.println("\n========== MAIN MENU ==========");

        System.out.println("1. Register Vehicle");
        System.out.println("2. Display All Vehicles");
        System.out.println("3. Search Vehicle");

        System.out.println("4. Add Parking Slot");
        System.out.println("5. Display All Parking Slots");
        System.out.println("6. Display Available Slots");

        System.out.println("7. Park Vehicle");
        System.out.println("8. Release Vehicle");
        System.out.println("9. Find Parked Vehicle");

        System.out.println("10. Display Parking History");

        System.out.println("11. Occupancy Report");
        System.out.println("12. Parking Summary");

        System.out.println("0. Exit");

        System.out.println("===============================");
    }

    // Register vehicle
    public static void registerVehicle(VehicleService service) {

        System.out.println("\n========== VEHICLE REGISTRATION ==========");

        System.out.print("Enter Vehicle Number: ");
        String number = readVehicleNumber();

        System.out.print("Enter Owner Name: ");
        String owner = readNonEmpty();

        System.out.print("Enter Student ID: ");
        String studentId = readNonEmpty();

        System.out.println("1. Car");
        System.out.println("2. Bike");
        System.out.println("3. Electric Car");

        int type = readInt("Select Vehicle Type: ");

        Vehicle vehicle;

        if (type == 1) {

            vehicle = new Car(number, owner, studentId);

        } else if (type == 2) {

            vehicle = new Bike(number, owner, studentId);

        } else if (type == 3) {

            vehicle = new ElectricCar(number, owner, studentId);

        } else {

            System.out.println("Invalid vehicle type!");
            return;
        }

        service.registerVehicle(vehicle);
    }

    // Search registered vehicle
    public static void searchVehicle(VehicleService service) {

        System.out.print("\nEnter Vehicle Number: ");
        String number = readVehicleNumber();

        Vehicle vehicle = service.searchByVehicleNumber(number);

        if (vehicle != null) {

            System.out.println("\nVehicle Found!");
            vehicle.displayDetails();

        } else {

            System.out.println("Vehicle not registered!");
        }
    }

    // Add parking slot
    public static void addParkingSlot(ParkingService service) {

        System.out.println("\n========== ADD PARKING SLOT ==========");

        System.out.print("Enter Slot ID: ");
        String slotId = readNonEmpty();

        System.out.print("Enter Zone: ");
        String zone = readNonEmpty();

        System.out.println("1. Car");
        System.out.println("2. Bike");
        System.out.println("3. Electric Car");

        int type = readInt("Allowed Vehicle Type: ");

        VehicleType vehicleType;

        if (type == 1) {

            vehicleType = VehicleType.CAR;

        } else if (type == 2) {

            vehicleType = VehicleType.BIKE;

        } else if (type == 3) {

            vehicleType = VehicleType.ELECTRIC_CAR;

        } else {

            System.out.println("Invalid vehicle type!");
            return;
        }

        ParkingSlot slot = new ParkingSlot(
                slotId,
                zone,
                vehicleType
        );

        service.addParkingSlot(slot);
    }

    // Park vehicle
    public static void parkVehicle(
            VehicleService vehicleService,
            ParkingService parkingService) {

        System.out.print("\nEnter Vehicle Number: ");

        String number = readVehicleNumber();

        // First check registration
        Vehicle vehicle =
                vehicleService.searchByVehicleNumber(number);

        if (vehicle == null) {

            System.out.println("Vehicle is not registered!");
            return;
        }

        // Then allocate parking
        try {

            parkingService.parkVehicle(vehicle);

        } catch (ParkingFullException e) {

            System.out.println("Parking Error: " + e.getMessage());
        }
    }

    // Release vehicle
    public static void releaseVehicle(ParkingService service) {

        System.out.print("\nEnter Vehicle Number: ");

        String number = readVehicleNumber();

        try {

            service.releaseVehicle(number);

        } catch (VehicleNotFoundException e) {

            System.out.println("Exit Error: " + e.getMessage());
        }
    }

    // Find parked vehicle
    public static void findVehicle(ParkingService service) {

        System.out.print("\nEnter Vehicle Number: ");

        String number = readVehicleNumber();

        try {

            service.findParkedVehicle(number);

        } catch (VehicleNotFoundException e) {

            System.out.println("Search Error: " + e.getMessage());
        }
    }

    // Read integer safely
    public static int readInt(String message) {

        while (true) {

            System.out.print(message);

            String input = sc.nextLine();

            try {

                return Integer.parseInt(input);

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number!");
            }
        }
    }

    // Read non-empty String
    public static String readNonEmpty() {

        while (true) {

            String input = sc.nextLine().trim();

            if (!input.isEmpty()) {

                return input;
            }

            System.out.print("Input cannot be empty. Enter again: ");
        }
    }

    // Read a vehicle number and normalize it for storage and lookup
    public static String readVehicleNumber() {
        return readNonEmpty().toUpperCase(Locale.ROOT);
    }
}
