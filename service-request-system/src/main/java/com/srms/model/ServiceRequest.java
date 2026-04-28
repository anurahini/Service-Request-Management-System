package com.srms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "requests")
@Inheritance(strategy = InheritanceType.JOINED)
@Getter
@Setter
public abstract class ServiceRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String status; // OPEN, IN_PROGRESS, CLOSED
    private String priority; // LOW, MEDIUM, HIGH, CRITICAL
    private LocalDateTime requestDate;
    private LocalDateTime resolutionDate;
    private Long userId; // Foreign key conceptually, using Long for simplicity
    private Long assignedStaffId;
    private Double cost;
    private boolean isPaid;
    private String remarks;

    public ServiceRequest() {
        this.requestDate = LocalDateTime.now();
        this.status = "OPEN";
        this.isPaid = false;
        this.cost = 0.0;
    }

    public ServiceRequest(String title, String description, String priority, Long userId) {
        this();
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.userId = userId;
    }

    public abstract void display();
    
    // Default implementation that can be called by children
    protected void displayBaseInfo() {
        System.out.println("Request ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Status: " + status);
        System.out.println("Priority: " + priority);
        System.out.println("User ID: " + userId);
        System.out.println("Assigned Staff ID: " + (assignedStaffId != null ? assignedStaffId : "Unassigned"));
        System.out.println("Cost: $" + cost + " (Paid: " + isPaid + ")");
    }
}
