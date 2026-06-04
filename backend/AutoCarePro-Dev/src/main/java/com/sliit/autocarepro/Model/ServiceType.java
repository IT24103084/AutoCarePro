package com.sliit.autocarepro.Model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "service_types")
public class ServiceType {

    @Id
    private String id;
    private String service;
    private String description;
    private String timeRequired;
    private String priceRange;

    public ServiceType() {}

    public ServiceType(String service, String description, String timeRequired, String priceRange) {
        this.service = service;
        this.description = description;
        this.timeRequired = timeRequired;
        this.priceRange = priceRange;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getService() { return service; }
    public void setService(String service) { this.service = service; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTimeRequired() { return timeRequired; }
    public void setTimeRequired(String timeRequired) { this.timeRequired = timeRequired; }

    public String getPriceRange() { return priceRange; }
    public void setPriceRange(String priceRange) { this.priceRange = priceRange; }
}