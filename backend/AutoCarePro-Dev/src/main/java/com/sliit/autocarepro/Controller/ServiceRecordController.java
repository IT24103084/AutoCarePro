package com.sliit.autocarepro.Controller;

import com.sliit.autocarepro.Model.ServiceRecord;
import com.sliit.autocarepro.Service.SRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/service-record")
public class ServiceRecordController {

    @Autowired
    private SRecordService sRecordService;

    @PostMapping
    public String registerServiceRecord(@RequestBody ServiceRecord serviceRecord) {
        return sRecordService.registerServiceRecord(serviceRecord);
    }

    @GetMapping
    public List<ServiceRecord> getAllServiceRecord() {
        return sRecordService.getAllServiceRecord();
    }

    @PutMapping("/{recordID}")
    public ResponseEntity<String> updateServiceRecord(@PathVariable String recordID, @RequestBody ServiceRecord serviceRecord) {
        sRecordService.updateServiceRecord(serviceRecord, recordID);
        return ResponseEntity.ok("Service Record Updated");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteServiceRecord(@PathVariable String id) {
        sRecordService.deleteServiceRecord(id);
        return ResponseEntity.ok("Service Record Deleted");
    }
}