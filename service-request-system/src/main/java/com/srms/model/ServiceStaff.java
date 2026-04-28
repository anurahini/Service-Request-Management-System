package com.srms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "service_staff")
@Getter
@Setter
public class ServiceStaff {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String contactNumber;
    private String email;
    private String specialization; // IT, Plumbing, Electrical
    private Integer experienceYears;
    private String availabilityStatus; // AVAILABLE, BUSY, ON_LEAVE
    private String shiftTiming; // 9AM-5PM, Night Shift
    private Double rating; // Out of 5.0
    private Integer currentWorkload; // number of active tasks
    private LocalDate joiningDate;

    public ServiceStaff() {
        this.availabilityStatus = "AVAILABLE";
        this.currentWorkload = 0;
        this.rating = 0.0;
        this.joiningDate = LocalDate.now();
    }

    public ServiceStaff(String name, String contactNumber, String email, 
                        String specialization, Integer experienceYears, String shiftTiming) {
        this();
        this.name = name;
        this.contactNumber = contactNumber;
        this.email = email;
        this.specialization = specialization;
        this.experienceYears = experienceYears;
        this.shiftTiming = shiftTiming;
    }

    public void display() {
        System.out.println("Staff ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Specialization: " + specialization);
        System.out.println("Status: " + availabilityStatus);
        System.out.println("Workload: " + currentWorkload + " active tasks");
        System.out.println("Rating: " + rating + " / 5.0");
    }
}
