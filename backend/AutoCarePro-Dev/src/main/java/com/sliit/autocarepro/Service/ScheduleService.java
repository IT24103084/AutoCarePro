package com.sliit.autocarepro.Service;

import com.sliit.autocarepro.Model.MaintenanceSchedule;
import com.sliit.autocarepro.Repository.ScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScheduleService {

    @Autowired
    private ScheduleRepository scheduleRepository;

    public String registerSchedule(MaintenanceSchedule schedule) {
        scheduleRepository.save(schedule);
        return "Schedule Saved Successfully";
    }

    public List<MaintenanceSchedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }

    public boolean updateSchedule(String id, MaintenanceSchedule schedule) {
        scheduleRepository.findById(id).ifPresent(existing -> {
            existing.setDate(schedule.getDate());
            existing.setTime(schedule.getTime());
            existing.setPlateNumber(schedule.getPlateNumber());
            existing.setServiceType(schedule.getServiceType());
            existing.setStatus(schedule.getStatus());
            scheduleRepository.save(existing);
        });
        return true;
    }

    public boolean deleteSchedule(String id) {
        scheduleRepository.deleteById(id);
        return true;
    }
}