package com.srms.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "admins")
@Getter
@Setter
public class Admin extends User {
    private String adminLevel; // Super, Moderator, etc.
    private String department;
    private LocalDateTime lastLogin;
    private String createdByAdmin;
    private String permissions; // CSV string of permissions
    private String accessKey;
    private String shift; // Morning, Evening, Night
    private int reportsManagedCount;
    private String region;
    private int maxApprovalsPerDay;

    public Admin() {
        super();
        this.setRole("ADMIN");
        this.lastLogin = LocalDateTime.now();
    }

    public Admin(String username, String password, String email, String phone, String address, 
                 String adminLevel, String department, String permissions, String shift, String region) {
        super(username, password, email, phone, address, "ADMIN");
        this.adminLevel = adminLevel;
        this.department = department;
        this.permissions = permissions;
        this.shift = shift;
        this.region = region;
        this.lastLogin = LocalDateTime.now();
        this.reportsManagedCount = 0;
        this.maxApprovalsPerDay = 50;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("--- Admin Details ---");
        System.out.println("Admin Level: " + adminLevel);
        System.out.println("Department: " + department);
        System.out.println("Permissions: " + permissions);
        System.out.println("Shift: " + shift);
        System.out.println("Region: " + region);
    }
}
