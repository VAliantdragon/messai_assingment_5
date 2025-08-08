package org.example.model;

public class ElectricVehicle extends Vehicle {
    public ElectricVehicle(String ownerName, String vehicleNumber, String mobileNumber) {
        super(ownerName, vehicleNumber, mobileNumber);
    }
    @Override
    public double calculateFee(long durationInMinutes) {
        return Math.ceil(durationInMinutes / 60.0) * 30;
    }
    @Override
    public String getType() { return "Electric"; }
}