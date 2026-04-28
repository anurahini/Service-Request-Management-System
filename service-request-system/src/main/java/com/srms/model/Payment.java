package com.srms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Getter
@Setter
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long requestId;
    private Long userId;
    private Double amount;
    private LocalDateTime paymentDate;
    private String paymentMethod; // Credit Card, Debit Card, UPI, Cash
    private String transactionId;
    private String status; // SUCCESS, FAILED, PENDING, REFUNDED
    private Double discountApplied;
    private Double taxAmount;
    private String billingAddress;

    public Payment() {
        this.paymentDate = LocalDateTime.now();
        this.status = "PENDING";
        this.discountApplied = 0.0;
        this.taxAmount = 0.0;
    }

    public Payment(Long requestId, Long userId, Double amount, String paymentMethod, 
                   Double discountApplied, Double taxAmount, String billingAddress) {
        this();
        this.requestId = requestId;
        this.userId = userId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.discountApplied = discountApplied;
        this.taxAmount = taxAmount;
        this.billingAddress = billingAddress;
        this.transactionId = "TXN" + System.currentTimeMillis();
    }

    public void display() {
        System.out.println("Payment ID: " + id);
        System.out.println("Request ID: " + requestId);
        System.out.println("Amount: $" + amount);
        System.out.println("Status: " + status);
        System.out.println("Transaction ID: " + transactionId);
    }
}
