package com.srms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "service_categories")
@Getter
@Setter
public class ServiceCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private boolean activeStatus;
    private LocalDateTime createdDate;
    private String createdBy;
    private Integer maxResolutionHours;
    private String defaultPriority; // LOW, MEDIUM, HIGH
    private Double expectedCost;
    private String categoryCode; // e.g., IT-HW, IT-SW, MT-ELEC

    public ServiceCategory() {
        this.createdDate = LocalDateTime.now();
        this.activeStatus = true;
    }

    public ServiceCategory(String name, String description, String createdBy, 
                           Integer maxResolutionHours, String defaultPriority, String categoryCode) {
        this();
        this.name = name;
        this.description = description;
        this.createdBy = createdBy;
        this.maxResolutionHours = maxResolutionHours;
        this.defaultPriority = defaultPriority;
        this.categoryCode = categoryCode;
        this.expectedCost = 0.0;
    }

    public void display() {
        System.out.println("Category ID: " + id);
        System.out.println("Name: " + name + " (" + categoryCode + ")");
        System.out.println("Description: " + description);
        System.out.println("Default Priority: " + defaultPriority);
        System.out.println("Max Resolution: " + maxResolutionHours + " hours");
        System.out.println("Status: " + (activeStatus ? "Active" : "Inactive"));
    }
}
