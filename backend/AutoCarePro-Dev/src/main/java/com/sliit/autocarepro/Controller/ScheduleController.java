package com.sliit.autocarepro.Controller;

import com.sliit.autocarepro.Model.MaintenanceSchedule;
import com.sliit.autocarepro.Service.ScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/schedules")
public class ScheduleController {

    @Autowired
    private ScheduleService scheduleService;

    @PostMapping
    public String registerSchedule(@RequestBody MaintenanceSchedule schedule) {
        return scheduleService.registerSchedule(schedule);
    }

    @GetMapping
    public List<MaintenanceSchedule> getAllSchedules() {
        return scheduleService.getAllSchedules();
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateSchedule(@PathVariable String id, @RequestBody MaintenanceSchedule schedule) {
        scheduleService.updateSchedule(id, schedule);
        return ResponseEntity.ok("Schedule Updated");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSchedule(@PathVariable String id) {
        scheduleService.deleteSchedule(id);
        return ResponseEntity.ok("Schedule Deleted");
    }
}