package com.sliit.autocarepro.Service;

import com.sliit.autocarepro.Model.ServiceRecord;
import java.util.List;

public interface SRecordService {
    String registerServiceRecord(ServiceRecord serviceRecord);
    List<ServiceRecord> getAllServiceRecord();
    String updateServiceRecord(ServiceRecord serviceRecord, String recordID);
    void deleteServiceRecord(String recordID);
}