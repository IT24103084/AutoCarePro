package com.sliit.autocarepro.Service;

import com.sliit.autocarepro.Model.Garage;
import com.sliit.autocarepro.Repository.GarageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GarageService {

    @Autowired
    private GarageRepository garageRepository;

    public String registerGarage(Garage garage) {
        // ✅ Auto-generate customId like GAR-001
        long count = garageRepository.count() + 1;
        garage.setCustomId(String.format("GAR-%03d", count));
        garageRepository.save(garage);
        return "Garage Registered Successfully";
    }

    public List<Garage> getAllGarages() {
        return garageRepository.findAll();
    }

    public boolean updateGarage(String garageId, Garage garage) {
        garageRepository.findById(garageId).ifPresent(existing -> {
            existing.setBranch(garage.getBranch());
            existing.setLocation(garage.getLocation());
            existing.setManagerName(garage.getManagerName());
            garageRepository.save(existing);
        });
        return true;
    }

    public boolean deleteGarage(String garageId) {
        garageRepository.deleteById(garageId);
        return true;
    }
}