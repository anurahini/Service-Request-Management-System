package com.srms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "assignments")
@Getter
@Setter
public class RequestAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long requestId;
    private Long staffId;
    private LocalDateTime assignedDate;
    private LocalDateTime expectedCompletionDate;
    private String status; // ASSIGNED, IN_PROGRESS, COMPLETED, CANCELLED
    private String remarks;
    private Double timeSpentHours;
    private String assignmentType; // AUTO, MANUAL
    private boolean isUrgent;
    private String assignedByAdmin;

    public RequestAssignment() {
        this.assignedDate = LocalDateTime.now();
        this.status = "ASSIGNED";
        this.timeSpentHours = 0.0;
        this.isUrgent = false;
    }

    public RequestAssignment(Long requestId, Long staffId, LocalDateTime expectedCompletionDate, 
                             String assignmentType, boolean isUrgent, String assignedByAdmin) {
        this();
        this.requestId = requestId;
        this.staffId = staffId;
        this.expectedCompletionDate = expectedCompletionDate;
        this.assignmentType = assignmentType;
        this.isUrgent = isUrgent;
        this.assignedByAdmin = assignedByAdmin;
    }

    public void display() {
        System.out.println("Assignment ID: " + id);
        System.out.println("Request ID: " + requestId);
        System.out.println("Staff ID: " + staffId);
        System.out.println("Status: " + status);
        System.out.println("Urgent: " + isUrgent);
        System.out.println("Assigned By: " + assignedByAdmin);
    }
}
