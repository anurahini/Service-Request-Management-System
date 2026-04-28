package com.srms.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "it_requests")
@Getter
@Setter
public class ITServiceRequest extends ServiceRequest {
    private String hardwareType; // Laptop, Desktop, Printer, etc.
    private String softwareName;
    private String errorCodes;
    private String ipAddress;
    private String macAddress;
    private boolean isRemoteSupport;
    private String remoteTool; // AnyDesk, TeamViewer
    private String osVersion;
    private String warrantyStatus;
    private String itDepartment; // Network, Hardware, Software

    public ITServiceRequest() {
        super();
    }

    public ITServiceRequest(String title, String description, String priority, Long userId,
                            String hardwareType, String softwareName, String errorCodes,
                            String ipAddress, boolean isRemoteSupport, String osVersion, String itDepartment) {
        super(title, description, priority, userId);
        this.hardwareType = hardwareType;
        this.softwareName = softwareName;
        this.errorCodes = errorCodes;
        this.ipAddress = ipAddress;
        this.isRemoteSupport = isRemoteSupport;
        this.osVersion = osVersion;
        this.itDepartment = itDepartment;
    }

    @Override
    public void display() {
        System.out.println("--- IT Service Request ---");
        super.displayBaseInfo();
        System.out.println("Hardware: " + hardwareType);
        System.out.println("Software: " + softwareName);
        System.out.println("Error Codes: " + errorCodes);
        System.out.println("Remote Support: " + isRemoteSupport);
        System.out.println("IT Dept: " + itDepartment);
    }
}
