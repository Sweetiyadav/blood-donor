package com.example.donor.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "donor_requests")
public class DonorRequest {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "requester_id")
    private Donor requester; // Person requesting blood
    
    @ManyToOne
    @JoinColumn(name = "donor_id")
    private Donor donor; // Potential donor
    
    private String bloodGroup;
    private String message;
    private String urgency; // LOW, MEDIUM, HIGH, CRITICAL
    
    @Enumerated(EnumType.STRING)
    private RequestStatus status = RequestStatus.PENDING;
    
    private LocalDateTime requestDate = LocalDateTime.now();
    private LocalDateTime responseDate;
    
    private String requesterEmail;
    private String requesterPhone;
    private String requesterAddress;
    
    public enum RequestStatus {
        PENDING, ACCEPTED, DECLINED, COMPLETED
    }
    
    // Constructors
    public DonorRequest() {}
    
    public DonorRequest(Donor requester, Donor donor, String bloodGroup, String message, String urgency) {
        this.requester = requester;
        this.donor = donor;
        this.bloodGroup = bloodGroup;
        this.message = message;
        this.urgency = urgency;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Donor getRequester() { return requester; }
    public void setRequester(Donor requester) { this.requester = requester; }
    
    public Donor getDonor() { return donor; }
    public void setDonor(Donor donor) { this.donor = donor; }
    
    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    public String getUrgency() { return urgency; }
    public void setUrgency(String urgency) { this.urgency = urgency; }
    
    public RequestStatus getStatus() { return status; }
    public void setStatus(RequestStatus status) { this.status = status; }
    
    public LocalDateTime getRequestDate() { return requestDate; }
    public void setRequestDate(LocalDateTime requestDate) { this.requestDate = requestDate; }
    
    public LocalDateTime getResponseDate() { return responseDate; }
    public void setResponseDate(LocalDateTime responseDate) { this.responseDate = responseDate; }
    
    public String getRequesterEmail() { return requesterEmail; }
    public void setRequesterEmail(String requesterEmail) { this.requesterEmail = requesterEmail; }
    
    public String getRequesterPhone() { return requesterPhone; }
    public void setRequesterPhone(String requesterPhone) { this.requesterPhone = requesterPhone; }
    
    public String getRequesterAddress() { return requesterAddress; }
    public void setRequesterAddress(String requesterAddress) { this.requesterAddress = requesterAddress; }
}