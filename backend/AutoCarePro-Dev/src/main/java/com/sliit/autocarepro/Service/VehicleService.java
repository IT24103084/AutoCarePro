package com.sliit.autocarepro.Service;

import com.sliit.autocarepro.Model.Vehicle;
import java.util.List;

public interface VehicleService {
    String registerVehicle(Vehicle vehicle);
    List<Vehicle> getAllVehicles();
    String updateVehicle(Vehicle vehicle, String vehicleId);
    void deleteVehicle(String vehicleId);
}