package com.srms.controller;

import com.srms.model.ServiceRequest;
import com.srms.model.User;
import com.srms.service.AdminService;
import com.srms.service.FileHandlingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private FileHandlingService fileHandlingService;

    @GetMapping("/users/{username}")
    public ResponseEntity<User> getUserByUsername(@PathVariable String username) {
        User user = adminService.getUserByUsername(username);
        if (user != null) {
            return ResponseEntity.ok(user);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/requests/active")
    public ResponseEntity<List<ServiceRequest>> getActiveRequests() {
        return ResponseEntity.ok(adminService.getActiveRequestsFromCache());
    }

    @PostMapping("/refresh-cache")
    public ResponseEntity<String> refreshCache() {
        adminService.refreshCache();
        return ResponseEntity.ok("Cache refreshed successfully");
    }

    @GetMapping("/logs")
    public ResponseEntity<List<String>> getSystemLogs() {
        return ResponseEntity.ok(fileHandlingService.readLogs());
    }
}
