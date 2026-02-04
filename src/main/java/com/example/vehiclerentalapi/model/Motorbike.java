package com.example.vehiclerentalapi.model;

public class Motorbike extends Vehicle {

    private int maxSpeed;

    public Motorbike(String id, String brand, String model, double pricePerDay, int maxSpeed) {
        super(id, brand, model, pricePerDay);
        this.maxSpeed = maxSpeed;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }
}
