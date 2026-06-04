package com.sliit.autocarepro.Service;

import com.sliit.autocarepro.Model.ServiceType;
import com.sliit.autocarepro.Repository.ServiceTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceTypeService {

    @Autowired
    private ServiceTypeRepository serviceTypeRepository;

    public String registerServiceType(ServiceType serviceType) {
        serviceTypeRepository.save(serviceType);
        return "Service Type Registered Successfully";
    }

    public List<ServiceType> getAllServiceTypes() {
        return serviceTypeRepository.findAll();
    }

    public boolean updateServiceType(String id, ServiceType serviceType) {
        serviceTypeRepository.findById(id).ifPresent(existing -> {
            existing.setService(serviceType.getService());
            existing.setDescription(serviceType.getDescription());
            existing.setTimeRequired(serviceType.getTimeRequired());
            existing.setPriceRange(serviceType.getPriceRange());
            serviceTypeRepository.save(existing);
        });
        return true;
    }

    public boolean deleteServiceType(String id) {
        serviceTypeRepository.deleteById(id);
        return true;
    }
}