package org.example.model;

public class FourWheeler extends Vehicle {
    public FourWheeler(String ownerName, String vehicleNumber, String mobileNumber) {
        super(ownerName, vehicleNumber, mobileNumber);
    }
    @Override
    public double calculateFee(long durationInMinutes) {
        return Math.ceil(durationInMinutes / 60.0) * 40;
    }
    @Override
    public String getType() { return "Four-wheeler"; }
}