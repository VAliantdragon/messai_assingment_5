package org.example.model;

public class TwoWheeler extends Vehicle {
    public TwoWheeler(String ownerName, String vehicleNumber, String mobileNumber) {
        super(ownerName, vehicleNumber, mobileNumber);
    }
    @Override
    public double calculateFee(long durationInMinutes) {
        return Math.ceil(durationInMinutes / 60.0) * 20;
    }
    @Override
    public String getType() { return "Two-wheeler"; }
}

