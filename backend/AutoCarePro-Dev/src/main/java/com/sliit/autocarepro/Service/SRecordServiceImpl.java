package com.sliit.autocarepro.Service;

import com.sliit.autocarepro.Model.ServiceRecord;
import com.sliit.autocarepro.Repository.ServiceRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SRecordServiceImpl implements SRecordService {

    @Autowired
    private ServiceRecordRepository serviceRecordRepository;

    @Override
    public String registerServiceRecord(ServiceRecord serviceRecord) {
        serviceRecordRepository.save(serviceRecord);
        return "Service Record Registered Successfully";
    }

    @Override
    public List<ServiceRecord> getAllServiceRecord() {
        return serviceRecordRepository.findAll();
    }

    @Override
    public String updateServiceRecord(ServiceRecord serviceRecord, String recordID) {
        serviceRecordRepository.findById(recordID).ifPresent(existing -> {
            existing.setDate(serviceRecord.getDate());
            existing.setCustomer(serviceRecord.getCustomer());
            existing.setVehicle(serviceRecord.getVehicle());
            existing.setService(serviceRecord.getService());
            existing.setCost(serviceRecord.getCost());
            existing.setStatus(serviceRecord.getStatus());
            serviceRecordRepository.save(existing);
        });
        return "Update Successful";
    }

    @Override
    public void deleteServiceRecord(String recordID) {
        serviceRecordRepository.deleteById(recordID);
    }
}