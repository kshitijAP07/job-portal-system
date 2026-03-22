package com.jobportal.jobportal.application;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "applications")
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int jobId;
    private int seekerId;

    @Column(length = 2000)
    private String coverLetter;

    private LocalDateTime appliedAt;

    private String status;

    public Application() {
        this.appliedAt = LocalDateTime.now();
        this.status = "PENDING";
    }

    // getters + setters
}