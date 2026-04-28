package com.srms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Getter
@Setter
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String message;
    private String type; // ALERT, INFO, REMINDER, WARNING
    private boolean isRead;
    private LocalDateTime sentDate;
    private Long relatedRequestId;
    private String channel; // EMAIL, SMS, PUSH, IN_APP
    private String deliveryStatus; // SENT, DELIVERED, FAILED
    private String priority; // HIGH, NORMAL
    private String senderSystem;

    public Notification() {
        this.sentDate = LocalDateTime.now();
        this.isRead = false;
        this.deliveryStatus = "SENT";
        this.senderSystem = "SRMS_CORE";
    }

    public Notification(Long userId, String message, String type, Long relatedRequestId, 
                        String channel, String priority) {
        this();
        this.userId = userId;
        this.message = message;
        this.type = type;
        this.relatedRequestId = relatedRequestId;
        this.channel = channel;
        this.priority = priority;
    }

    public void display() {
        System.out.println("Notification ID: " + id);
        System.out.println("User ID: " + userId);
        System.out.println("Message: " + message);
        System.out.println("Read: " + isRead);
        System.out.println("Channel: " + channel);
    }
}
