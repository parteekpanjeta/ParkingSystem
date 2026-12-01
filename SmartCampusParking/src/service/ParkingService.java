package service;

import model.Vehicle;
import model.VehicleType;
import model.ParkingSlot;
import model.ParkingRecord;

import exception.ParkingFullException;
import exception.VehicleNotFoundException;

import java.util.ArrayList;
import java.util.Locale;

public class ParkingService {

    private static final int SLOTS_PER_ZONE = 40;

    private ArrayList<ParkingSlot> parkingSlots;
    private ArrayList<ParkingRecord> parkingRecords;

    private int recordCounter;

    // Constructor
    public ParkingService() {
        parkingSlots = new ArrayList<>();
        parkingRecords = new ArrayList<>();
        recordCounter = 1;
        initializePredefinedSlots();
    }

    // Load 40 predefined slots in each vehicle-specific zone.
    private void initializePredefinedSlots() {

        String[] zones = {"A", "B", "C"};
        VehicleType[] vehicleTypes = {
                VehicleType.CAR,
                VehicleType.BIKE,
                VehicleType.ELECTRIC_CAR
        };

        for (int zoneIndex = 0; zoneIndex < zones.length; zoneIndex++) {
            for (int slotNumber = 1; slotNumber <= SLOTS_PER_ZONE; slotNumber++) {
                String slotId = String.format("%s-%02d", zones[zoneIndex], slotNumber);
                parkingSlots.add(new ParkingSlot(
                        slotId,
                        zones[zoneIndex],
                        vehicleTypes[zoneIndex]
                ));
            }
        }
    }

    // Add parking slot
    public void addParkingSlot(ParkingSlot slot) {

        for (int i = 0; i < parkingSlots.size(); i++) {

            if (parkingSlots.get(i).getSlotId()
                    .equalsIgnoreCase(slot.getSlotId())) {

                System.out.println("Slot already exists!");
                return;
            }
        }

        parkingSlots.add(slot);

        System.out.println("Parking slot added successfully!");
    }

    // Display all parking slots
    public void displayAllSlots() {

        if (parkingSlots.isEmpty()) {
            System.out.println("No parking slots available.");
            return;
        }

        for (int i = 0; i < parkingSlots.size(); i++) {
            parkingSlots.get(i).displaySlotDetails();
        }
    }

    // Display available slots
    public void displayAvailableSlots() {

        boolean found = false;

        for (int i = 0; i < parkingSlots.size(); i++) {

            ParkingSlot slot = parkingSlots.get(i);

            if (slot.isAvailable()) {
                slot.displaySlotDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available parking slots!");
        }
    }

    // Park vehicle
    public void parkVehicle(Vehicle vehicle)
            throws ParkingFullException {

        // Check whether vehicle is already parked
        for (int i = 0; i < parkingRecords.size(); i++) {

            ParkingRecord record = parkingRecords.get(i);

            if (record.getVehicle().getVehicleNumber()
                    .equals(vehicle.getVehicleNumber())
                    && record.getExitTime() == null) {

                System.out.println("Vehicle is already parked!");
                return;
            }
        }

        // Find suitable parking slot
        for (int i = 0; i < parkingSlots.size(); i++) {

            ParkingSlot slot = parkingSlots.get(i);

            if (slot.isAvailable()
                    && slot.getAllowedVehicleType() == vehicle.getVehicleType()) {

                slot.occupySlot();

                ParkingRecord record = new ParkingRecord(
                        recordCounter,
                        vehicle,
                        slot
                );

                parkingRecords.add(record);

                recordCounter++;

                System.out.println("Vehicle parked successfully!");
                System.out.println("Allocated Slot: " + slot.getSlotId());

                return;
            }
        }

        throw new ParkingFullException(
                "No suitable parking slot available for "
                        + vehicle.getVehicleType()
        );
    }

    // Release vehicle
    public void releaseVehicle(String vehicleNumber)
            throws VehicleNotFoundException {

        vehicleNumber = vehicleNumber.toUpperCase(Locale.ROOT);

        for (int i = 0; i < parkingRecords.size(); i++) {

            ParkingRecord record = parkingRecords.get(i);

            if (record.getVehicle().getVehicleNumber()
                    .equals(vehicleNumber)
                    && record.getExitTime() == null) {

                record.recordExit();

                System.out.println("Parking slot released successfully!");

                return;
            }
        }

        throw new VehicleNotFoundException(
                "No active parking record found for " + vehicleNumber
        );
    }

    // Find parked vehicle
    public void findParkedVehicle(String vehicleNumber)
            throws VehicleNotFoundException {

        vehicleNumber = vehicleNumber.toUpperCase(Locale.ROOT);

        for (int i = 0; i < parkingRecords.size(); i++) {

            ParkingRecord record = parkingRecords.get(i);

            if (record.getVehicle().getVehicleNumber()
                    .equals(vehicleNumber)
                    && record.getExitTime() == null) {

                record.displayRecord();

                return;
            }
        }

        throw new VehicleNotFoundException(
                "Vehicle is not currently parked: " + vehicleNumber
        );
    }

    // Display parking history
    public void displayParkingHistory() {

        if (parkingRecords.isEmpty()) {
            System.out.println("No parking history available.");
            return;
        }

        for (int i = 0; i < parkingRecords.size(); i++) {
            parkingRecords.get(i).displayRecord();
        }
    }

    // Count available slots
    public int getAvailableSlotCount() {

        int count = 0;

        for (int i = 0; i < parkingSlots.size(); i++) {

            if (parkingSlots.get(i).isAvailable()) {
                count++;
            }
        }

        return count;
    }

    // Count occupied slots
    public int getOccupiedSlotCount() {

        int count = 0;

        for (int i = 0; i < parkingSlots.size(); i++) {

            if (parkingSlots.get(i).isOccupied()) {
                count++;
            }
        }

        return count;
    }
}
