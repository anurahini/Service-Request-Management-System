package com.srms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "feedbacks")
@Getter
@Setter
public class Feedback {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long requestId;
    private Long userId;
    private Double rating; // Out of 5.0
    private String comments;
    private LocalDateTime feedbackDate;
    private String improvementsSuggested;
    private boolean isResolved;
    private boolean followUpRequired;
    private String reviewedByAdmin;
    private String resolutionNotes;

    public Feedback() {
        this.feedbackDate = LocalDateTime.now();
        this.isResolved = false;
        this.followUpRequired = false;
    }

    public Feedback(Long requestId, Long userId, Double rating, String comments, 
                    String improvementsSuggested, boolean followUpRequired) {
        this();
        this.requestId = requestId;
        this.userId = userId;
        this.rating = rating;
        this.comments = comments;
        this.improvementsSuggested = improvementsSuggested;
        this.followUpRequired = followUpRequired;
    }

    public void display() {
        System.out.println("Feedback ID: " + id);
        System.out.println("Request ID: " + requestId);
        System.out.println("Rating: " + rating + " / 5.0");
        System.out.println("Comments: " + comments);
        System.out.println("Follow up: " + followUpRequired);
    }
}
