package model;

public enum VehicleType {
    CAR("Car"),
    BIKE("Bike"),
    ELECTRIC_CAR("Electric Car");

    private final String displayName;

    VehicleType(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
