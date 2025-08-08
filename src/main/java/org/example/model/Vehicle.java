package org.example.model;

import java.time.LocalDateTime;

public abstract class Vehicle {
    private String ownerName;
    private String vehicleNumber;
    private String mobileNumber;
    private LocalDateTime entryTime;

    public Vehicle(String ownerName, String vehicleNumber, String mobileNumber) {
        this.ownerName = ownerName;
        this.vehicleNumber = vehicleNumber;
        this.mobileNumber = mobileNumber;
        this.entryTime = LocalDateTime.now();
    }

    public String getOwnerName() { return ownerName; }
    public String getVehicleNumber() { return vehicleNumber; }
    public String getMobileNumber() { return mobileNumber; }
    public LocalDateTime getEntryTime() { return entryTime; }

    public abstract double calculateFee(long durationInMinutes);
    public abstract String getType();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle vehicle = (Vehicle) o;
        return vehicleNumber.equals(vehicle.vehicleNumber);
    }

    @Override
    public int hashCode() {
        return vehicleNumber.hashCode();
    }
}