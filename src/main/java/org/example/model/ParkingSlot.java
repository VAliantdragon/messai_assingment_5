package org.example.model;

public class ParkingSlot {
    private String slotNumber;
    private boolean isOccupied;
    private String assignedVehicleNumber;

    public ParkingSlot(String slotNumber) {
        this.slotNumber = slotNumber;
        this.isOccupied = false;
    }
    // Getters and Setters
    public String getSlotNumber() { return slotNumber; }
    public boolean isOccupied() { return isOccupied; }
    public void setOccupied(boolean occupied) { isOccupied = occupied; }
    public String getAssignedVehicleNumber() { return assignedVehicleNumber; }
    public void setAssignedVehicleNumber(String assignedVehicleNumber) { this.assignedVehicleNumber = assignedVehicleNumber; }
}