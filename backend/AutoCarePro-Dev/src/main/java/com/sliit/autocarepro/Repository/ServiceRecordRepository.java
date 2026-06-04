package com.sliit.autocarepro.Repository;

import com.sliit.autocarepro.Model.ServiceRecord;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServiceRecordRepository extends MongoRepository<ServiceRecord, String> {}