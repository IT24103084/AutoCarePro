package com.sliit.autocarepro.Model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.Date;

@Document(collection = "vehicles")
public class Vehicle {

    @Id
    private String vehicleId;   // MongoDB uses String IDs
    private String make;
    private String model;
    private String color;
    private Date year;
    private String plateNumber;
    private String VIN;

    public Vehicle() {}

    public Vehicle(String make, String model, String color, Date year, String plateNumber, String VIN) {
        this.make = make;
        this.model = model;
        this.color = color;
        this.year = year;
        this.plateNumber = plateNumber;
        this.VIN = VIN;
    }

    public String getVehicleId() { return vehicleId; }
    public void setVehicleId(String vehicleId) { this.vehicleId = vehicleId; }

    public String getMake() { return make; }
    public void setMake(String make) { this.make = make; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public Date getYear() { return year; }
    public void setYear(Date year) { this.year = year; }

    public String getPlateNumber() { return plateNumber; }
    public void setPlateNumber(String plateNumber) { this.plateNumber = plateNumber; }

    public String getVIN() { return VIN; }
    public void setVIN(String VIN) { this.VIN = VIN; }
}