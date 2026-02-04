package com.example.vehiclerentalapi.controller;

import com.example.vehiclerentalapi.model.Car;
import com.example.vehiclerentalapi.model.Motorbike;
import com.example.vehiclerentalapi.model.Vehicle;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {

    private final List<Vehicle> vehicles = new ArrayList<>();

    public VehicleController() {
        vehicles.add(new Car("C1", "Toyota", "Camry", 50, 5));
        vehicles.add(new Motorbike("B1", "Yamaha", "R3", 35, 300));
    }

    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicles;
    }

    @GetMapping("/available")
    public List<Vehicle> getAvailableVehicles() {
        return vehicles.stream()
                .filter(Vehicle::isAvailable)
                .toList();
    }
}
