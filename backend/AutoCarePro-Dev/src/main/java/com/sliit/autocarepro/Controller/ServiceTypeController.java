package com.sliit.autocarepro.Controller;

import com.sliit.autocarepro.Model.ServiceType;
import com.sliit.autocarepro.Service.ServiceTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/service-types")
public class ServiceTypeController {

    @Autowired
    private ServiceTypeService serviceTypeService;

    @PostMapping
    public String registerServiceType(@RequestBody ServiceType serviceType) {
        return serviceTypeService.registerServiceType(serviceType);
    }

    @GetMapping
    public List<ServiceType> getAllServiceTypes() {
        return serviceTypeService.getAllServiceTypes();
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateServiceType(@PathVariable String id, @RequestBody ServiceType serviceType) {
        serviceTypeService.updateServiceType(id, serviceType);
        return ResponseEntity.ok("Service Type Updated");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteServiceType(@PathVariable String id) {
        serviceTypeService.deleteServiceType(id);
        return ResponseEntity.ok("Service Type Deleted");
    }
}