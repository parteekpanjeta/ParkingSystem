package service;

public class ReportService {

    private ParkingService parkingService;

    // Constructor
    public ReportService(ParkingService parkingService) {
        this.parkingService = parkingService;
    }

    // Display parking occupancy report
    public void displayOccupancyReport() {

        int available = parkingService.getAvailableSlotCount();
        int occupied = parkingService.getOccupiedSlotCount();

        int total = available + occupied;

        System.out.println("\n========== PARKING OCCUPANCY REPORT ==========");

        System.out.println("Total Parking Slots: " + total);
        System.out.println("Available Slots: " + available);
        System.out.println("Occupied Slots: " + occupied);

        if (total > 0) {

            double occupancyPercentage =
                    (occupied * 100.0) / total;

            double availabilityPercentage =
                    (available * 100.0) / total;

            System.out.printf("Occupancy Percentage: %.2f%%\n",
                    occupancyPercentage);

            System.out.printf("Availability Percentage: %.2f%%\n",
                    availabilityPercentage);

        } else {

            System.out.println("No parking slots have been added yet.");
        }

        System.out.println("==============================================");
    }

    // Display parking availability summary
    public void displayParkingSummary() {

        System.out.println("\n========== PARKING SUMMARY ==========");

        System.out.println("Available Parking: "
                + parkingService.getAvailableSlotCount());

        System.out.println("Occupied Parking: "
                + parkingService.getOccupiedSlotCount());

        System.out.println("=====================================");
    }
}