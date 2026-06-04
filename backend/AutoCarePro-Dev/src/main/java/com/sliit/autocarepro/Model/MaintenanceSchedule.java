package com.sliit.autocarepro.Model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.sql.Time;
import java.util.Date;

@Document(collection = "maintenance_schedules")
public class MaintenanceSchedule {

    @Id
    private String scheduleId;
    private Date date;
    private String time;        // Changed from Time to String for easier MongoDB storage
    private String plateNumber;
    private String serviceType;
    private String status;

    public MaintenanceSchedule() {}

    public MaintenanceSchedule(Date date, String time, String plateNumber, String serviceType, String status) {
        this.date = date;
        this.time = time;
        this.plateNumber = plateNumber;
        this.serviceType = serviceType;
        this.status = status;
    }

    public String getScheduleId() { return scheduleId; }
    public void setScheduleId(String scheduleId) { this.scheduleId = scheduleId; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getPlateNumber() { return plateNumber; }
    public void setPlateNumber(String plateNumber) { this.plateNumber = plateNumber; }

    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}