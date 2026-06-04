package com.sliit.autocarepro.Repository;

import com.sliit.autocarepro.Model.ServiceType;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServiceTypeRepository extends MongoRepository<ServiceType, String> {}