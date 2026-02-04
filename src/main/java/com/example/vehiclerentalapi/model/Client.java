package com.example.vehiclerentalapi.model;

public class Client {

    private String id;
    private String name;
    private String driverLicense;

    public Client(String id, String name, String driverLicense) {
        this.id = id;
        this.name = name;
        this.driverLicense = driverLicense;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDriverLicense() {
        return driverLicense;
    }
}
