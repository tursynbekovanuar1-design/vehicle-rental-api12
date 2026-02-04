package com.example.vehiclerentalapi.model;

public class Car extends Vehicle {

    private int seats;

    public Car(String id, String brand, String model, double pricePerDay, int seats) {
        super(id, brand, model, pricePerDay);
        this.seats = seats;
    }

    public int getSeats() {
        return seats;
    }
}
