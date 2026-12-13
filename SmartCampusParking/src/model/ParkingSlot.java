package model;

public class ParkingSlot {

    // Private variables (Encapsulation)
    private String slotId;
    private String zone;
    private VehicleType allowedVehicleType;
    private boolean isOccupied;

    // Constructor
    public ParkingSlot(String slotId, String zone,
                       VehicleType allowedVehicleType) {

        this.slotId = slotId;
        this.zone = zone;
        this.allowedVehicleType = allowedVehicleType;

        // Initially every slot is available
        this.isOccupied = false;
    }

    // Getters
    public String getSlotId() {
        return slotId;
    }

    public String getZone() {
        return zone;
    }

    public VehicleType getAllowedVehicleType() {
        return allowedVehicleType;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    // Check availability
    public boolean isAvailable() {
        return !isOccupied;
    }

    // Occupy slot
    public void occupySlot() {

        if (!isOccupied) {

            isOccupied = true;

            System.out.println("Slot " + slotId + " occupied successfully.");

        } else {

            System.out.println("Slot is already occupied!");

        }
    }

    // Release slot
    public void releaseSlot() {

        if (isOccupied) {

            isOccupied = false;

            System.out.println("Slot " + slotId + " released successfully.");

        } else {

            System.out.println("Slot is already available!");

        }
    }

    // Display slot information
    public void displaySlotDetails() {

        System.out.println("----------------------------");

        System.out.println("Slot ID: " + slotId);
        System.out.println("Zone: " + zone);
        System.out.println("Vehicle Type: " + allowedVehicleType);

        System.out.println("Status: " +
                (isOccupied ? "Occupied" : "Available"));

        System.out.println("----------------------------");
    }
}
