package com.example.donor.service;

import com.example.donor.entity.BloodRequest;
import com.example.donor.entity.Donor;
import com.example.donor.entity.User;
import com.example.donor.repository.BloodRequestRepository;
import com.example.donor.repository.DonorRepository;
import com.example.donor.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BloodRequestService {

    @Autowired
    private BloodRequestRepository bloodRequestRepository;
    
    @Autowired
    private DonorRepository donorRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private EmailService emailService;

    // ✅ Save or send a new request with email notification
    public BloodRequest sendRequest(BloodRequest request) {
        BloodRequest savedRequest = bloodRequestRepository.save(request);
        
        // Send email notifications
        try {
            Donor donor = donorRepository.findById(request.getReceiverId()).orElse(null);
            User requester = userRepository.findById(request.getSenderId()).orElse(null);
            
            if (donor != null && requester != null) {
                // Send notification to donor
                if (donor.getEmail() != null && !donor.getEmail().isEmpty()) {
                    emailService.sendBloodRequestNotification(
                        donor.getEmail(),
                        donor.getName(),
                        requester.getName(),
                        request.getBloodGroup(),
                        requester.getPhone()
                    );
                }
                
                // Send confirmation to requester
                if (requester.getEmail() != null && !requester.getEmail().isEmpty()) {
                    emailService.sendRequestConfirmation(
                        requester.getEmail(),
                        requester.getName(),
                        donor.getName(),
                        request.getBloodGroup()
                    );
                }
            }
        } catch (Exception e) {
            System.out.println("Error sending email notifications: " + e.getMessage());
        }
        
        return savedRequest;
    }

    // ✅ Get all requests for a specific receiver (donor)
    public List<BloodRequest> getRequestsByReceiver(Long receiverId) {
        return bloodRequestRepository.findByReceiverId(receiverId);
    }

    // ✅ Get all requests sent by a specific sender (patient)
    public List<BloodRequest> getRequestsBySender(Long senderId) {
        return bloodRequestRepository.findBySenderId(senderId);
    }
}
