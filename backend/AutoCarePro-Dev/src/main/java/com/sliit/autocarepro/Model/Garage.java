package com.sliit.autocarepro.Model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "garages")
public class Garage {

    @Id
    private String id;
    private String customId;    // e.g. GAR-001
    private String branch;
    private String location;
    private String managerName;

    public Garage() {}

    public Garage(String branch, String location, String managerName) {
        this.branch = branch;
        this.location = location;
        this.managerName = managerName;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCustomId() { return customId; }
    public void setCustomId(String customId) { this.customId = customId; }

    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getManagerName() { return managerName; }
    public void setManagerName(String managerName) { this.managerName = managerName; }
}