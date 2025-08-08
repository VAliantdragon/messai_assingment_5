package org.example.model;

import java.time.LocalDateTime;

public class ParkingDetails {
    private Vehicle vehicle;
    private ParkingSlot parkingSlot;
    private LocalDateTime entryTime;

    public ParkingDetails(Vehicle vehicle, ParkingSlot parkingSlot) {
        this.vehicle = vehicle;
        this.parkingSlot = parkingSlot;
        this.entryTime = LocalDateTime.now();
    }

    public Vehicle getVehicle() { return vehicle; }
    public ParkingSlot getParkingSlot() { return parkingSlot; }
    public LocalDateTime getEntryTime() { return entryTime; }
}