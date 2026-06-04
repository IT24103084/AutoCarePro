package com.sliit.autocarepro.Controller;

import com.sliit.autocarepro.Model.Garage;
import com.sliit.autocarepro.Service.GarageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/garages")
public class GarageController {

    @Autowired
    private GarageService garageService;

    @PostMapping
    public String registerGarage(@RequestBody Garage garage) {
        return garageService.registerGarage(garage);
    }

    @GetMapping
    public List<Garage> getAllGarages() {
        return garageService.getAllGarages();
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateGarage(@PathVariable String id, @RequestBody Garage garage) {
        garageService.updateGarage(id, garage);
        return ResponseEntity.ok("Garage Updated");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteGarage(@PathVariable String id) {
        garageService.deleteGarage(id);
        return ResponseEntity.ok("Garage Deleted");
    }
}