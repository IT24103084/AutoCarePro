package com.sliit.autocarepro.Repository;

import com.sliit.autocarepro.Model.MaintenanceSchedule;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScheduleRepository extends MongoRepository<MaintenanceSchedule, String> {}