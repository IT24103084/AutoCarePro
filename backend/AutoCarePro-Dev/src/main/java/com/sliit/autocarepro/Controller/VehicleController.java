package com.sliit.autocarepro.Controller;

import com.sliit.autocarepro.Model.Vehicle;
import com.sliit.autocarepro.Service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicle")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @PostMapping
    public String registerVehicle(@RequestBody Vehicle vehicle) {
        return vehicleService.registerVehicle(vehicle);
    }

    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }

    @PutMapping("/{vehicleId}")
    public ResponseEntity<String> updateVehicle(@PathVariable String vehicleId, @RequestBody Vehicle vehicle) {
        vehicleService.updateVehicle(vehicle, vehicleId);
        return ResponseEntity.ok("Update Successful");
    }

    @DeleteMapping("/{vehicleId}")
    public ResponseEntity<String> deleteVehicle(@PathVariable String vehicleId) {
        vehicleService.deleteVehicle(vehicleId);
        return ResponseEntity.ok("Vehicle Deleted");
    }
}