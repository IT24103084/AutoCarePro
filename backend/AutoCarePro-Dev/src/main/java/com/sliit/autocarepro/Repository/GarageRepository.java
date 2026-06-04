package com.sliit.autocarepro.Repository;

import com.sliit.autocarepro.Model.Garage;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GarageRepository extends MongoRepository<Garage, String> {}