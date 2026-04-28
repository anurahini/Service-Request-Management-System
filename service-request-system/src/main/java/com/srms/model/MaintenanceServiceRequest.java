package com.srms.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "maintenance_requests")
@Getter
@Setter
public class MaintenanceServiceRequest extends ServiceRequest {
    private String location; // Building A, Floor 2, Room 101
    private String propertyType; // Electrical, Plumbing, HVAC, Carpentry
    private String severity; // High, Medium, Low
    private String toolsRequired;
    private boolean safetyHazard;
    private String contractorName;
    private Double materialsCost;
    private Integer estimatedHours;
    private String propertyId; // Asset ID
    private String maintenanceType; // Preventive, Corrective

    public MaintenanceServiceRequest() {
        super();
        this.materialsCost = 0.0;
        this.estimatedHours = 0;
    }

    public MaintenanceServiceRequest(String title, String description, String priority, Long userId,
                                     String location, String propertyType, String severity,
                                     boolean safetyHazard, String maintenanceType) {
        super(title, description, priority, userId);
        this.location = location;
        this.propertyType = propertyType;
        this.severity = severity;
        this.safetyHazard = safetyHazard;
        this.maintenanceType = maintenanceType;
        this.materialsCost = 0.0;
        this.estimatedHours = 0;
    }

    @Override
    public void display() {
        System.out.println("--- Maintenance Service Request ---");
        super.displayBaseInfo();
        System.out.println("Location: " + location);
        System.out.println("Type: " + propertyType);
        System.out.println("Severity: " + severity);
        System.out.println("Safety Hazard: " + safetyHazard);
        System.out.println("Maintenance Type: " + maintenanceType);
    }
}
