package com.sliit.autocarepro.Service;

import com.sliit.autocarepro.Model.Vehicle;
import com.sliit.autocarepro.Repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleServiceImpl implements VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    public String registerVehicle(Vehicle vehicle) {
        vehicleRepository.save(vehicle);
        return "Vehicle Registration Successful";
    }

    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    public String updateVehicle(Vehicle vehicle, String vehicleId) {
        vehicleRepository.findById(vehicleId).ifPresent(existing -> {
            existing.setMake(vehicle.getMake());
            existing.setModel(vehicle.getModel());
            existing.setYear(vehicle.getYear());
            existing.setColor(vehicle.getColor());
            existing.setPlateNumber(vehicle.getPlateNumber());
            existing.setVIN(vehicle.getVIN());
            vehicleRepository.save(existing);
        });
        return "Update Successful";
    }

    public void deleteVehicle(String vehicleId) {
        vehicleRepository.deleteById(vehicleId);
    }
}