package com.sliit.autocarepro.Repository;

import com.sliit.autocarepro.Model.Vehicle;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VehicleRepository extends MongoRepository<Vehicle, String> {
    // MongoDB automatically provides: save, findAll, findById, deleteById
}