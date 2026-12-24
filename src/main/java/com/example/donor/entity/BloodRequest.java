package com.example.donor.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "blood_requests")
public class BloodRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long senderId;   // jinhone request bheji (patient/user)
    private Long receiverId; // jisko request gayi (donor)
    private String bloodGroup;
    private String status;   // e.g. "Pending", "Accepted", "Rejected"
    private LocalDateTime requestTime;

    public BloodRequest() {}

    public BloodRequest(Long senderId, Long receiverId, String bloodGroup, String status) {
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.bloodGroup = bloodGroup;
        this.status = status;
        this.requestTime = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public Long getSenderId() { return senderId; }
    public void setSenderId(Long senderId) { this.senderId = senderId; }

    public Long getReceiverId() { return receiverId; }
    public void setReceiverId(Long receiverId) { this.receiverId = receiverId; }

    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getRequestTime() { return requestTime; }
    public void setRequestTime(LocalDateTime requestTime) { this.requestTime = requestTime; }
}
