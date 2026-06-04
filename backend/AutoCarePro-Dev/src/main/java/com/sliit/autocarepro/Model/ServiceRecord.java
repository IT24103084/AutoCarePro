package com.sliit.autocarepro.Model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.Date;

@Document(collection = "service_records")
public class ServiceRecord {

    @Id
    private String recordID;
    private Date date;
    private String customer;
    private String vehicle;
    private String service;
    private int cost;
    private String status;

    public ServiceRecord() {}

    public ServiceRecord(Date date, String customer, String vehicle, String service, int cost, String status) {
        this.date = date;
        this.customer = customer;
        this.vehicle = vehicle;
        this.service = service;
        this.cost = cost;
        this.status = status;
    }

    public String getRecordID() { return recordID; }
    public void setRecordID(String recordID) { this.recordID = recordID; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getCustomer() { return customer; }
    public void setCustomer(String customer) { this.customer = customer; }

    public String getVehicle() { return vehicle; }
    public void setVehicle(String vehicle) { this.vehicle = vehicle; }

    public String getService() { return service; }
    public void setService(String service) { this.service = service; }

    public int getCost() { return cost; }
    public void setCost(int cost) { this.cost = cost; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}