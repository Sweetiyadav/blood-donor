package com.example.donor.service;

import com.example.donor.entity.Donor;
import com.example.donor.entity.DonorRequest;
import com.example.donor.repository.DonorRepository;
import com.example.donor.repository.DonorRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;

@Service
public class DonorService {
    
    @Autowired
    private DonorRepository donorRepository;
    
    @Autowired
    private DonorRequestRepository donorRequestRepository;
    
    @Autowired
    private OtpService otpService;
    
    @Autowired
    private EmailService emailService;
    
    // Register new donor with OTP verification
    public String registerDonor(Donor donor, boolean sendOtp) {
        try {
            // Check if donor already exists
            Optional<Donor> existingDonor = donorRepository.findByMobile(donor.getMobile());
            if (existingDonor.isPresent()) {
                return "DONOR_EXISTS";
            }
            
            // Save donor with unverified status
            donor.setIsVerified(false);
            donor.setRegistrationDate(LocalDateTime.now());
            
            donorRepository.save(donor);
            
            // Send OTP if requested
            if (sendOtp) {
                otpService.sendOtp(donor.getMobile());
                return "OTP_SENT";
            }
            
            return "REGISTRATION_SUCCESS";
        } catch (Exception e) {
            return "REGISTRATION_FAILED";
        }
    }
    
    // Verify OTP and activate donor
    public boolean verifyOtpAndActivate(String mobile, String otp) {
        if (otpService.verifyOtp(mobile, otp)) {
            Optional<Donor> donorOpt = donorRepository.findByMobile(mobile);
            if (donorOpt.isPresent()) {
                Donor donor = donorOpt.get();
                donor.setIsVerified(true);
                donorRepository.save(donor);
                return true;
            }
        }
        return false;
    }
    
    // Update donor profile
    public Donor updateDonorProfile(Long donorId, Donor updatedDonor) {
        Optional<Donor> existingDonorOpt = donorRepository.findById(donorId);
        if (existingDonorOpt.isPresent()) {
            Donor existingDonor = existingDonorOpt.get();
            
            // Update fields
            existingDonor.setName(updatedDonor.getName());
            existingDonor.setEmail(updatedDonor.getEmail());
            existingDonor.setAddress(updatedDonor.getAddress());
            existingDonor.setCity(updatedDonor.getCity());
            existingDonor.setState(updatedDonor.getState());
            existingDonor.setPincode(updatedDonor.getPincode());
            existingDonor.setAge(updatedDonor.getAge());
            existingDonor.setGender(updatedDonor.getGender());
            existingDonor.setBloodGroup(updatedDonor.getBloodGroup());
            existingDonor.setIsBloodGroupKnown(updatedDonor.getIsBloodGroupKnown());
            existingDonor.setWillingToDonate(updatedDonor.getWillingToDonate());
            existingDonor.setEmergencyContact(updatedDonor.getEmergencyContact());
            existingDonor.setMedicalHistory(updatedDonor.getMedicalHistory());
            
            if (updatedDonor.getProfilePhoto() != null) {
                existingDonor.setProfilePhoto(updatedDonor.getProfilePhoto());
            }
            
            return donorRepository.save(existingDonor);
        }
        return null;
    }
    
    // Send blood request to donor
    public boolean sendBloodRequest(DonorRequest request) {
        try {
            // Save the request
            DonorRequest savedRequest = donorRequestRepository.save(request);
            
            // Send email to donor
            String subject = "Blood Donation Request - " + request.getBloodGroup() + " Blood Group";
            String emailBody = buildRequestEmailBody(request);
            
            emailService.sendEmail(request.getDonor().getEmail(), subject, emailBody);
            
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Search donors with enhanced filters
    public List<Donor> searchDonorsEnhanced(String bloodGroup, String city, String pincode, Boolean willingToDonate) {
        if (pincode != null && !pincode.isEmpty()) {
            return donorRepository.findByPincodeAndBloodGroup(pincode, bloodGroup);
        } else if (willingToDonate != null && willingToDonate) {
            return donorRepository.findWillingDonors(bloodGroup);
        } else {
            return donorRepository.searchDonors(bloodGroup, null, city);
        }
    }
    
    // Get donors with unknown blood group
    public List<Donor> getDonorsWithUnknownBloodGroup() {
        return donorRepository.findDonorsWithUnknownBloodGroup();
    }
    
    // Build email body for blood request
    private String buildRequestEmailBody(DonorRequest request) {
        StringBuilder body = new StringBuilder();
        body.append("Dear ").append(request.getDonor().getName()).append(",\n\n");
        body.append("You have received a blood donation request:\n\n");
        body.append("Blood Group Required: ").append(request.getBloodGroup()).append("\n");
        body.append("Urgency Level: ").append(request.getUrgency()).append("\n");
        body.append("Requester Contact: ").append(request.getRequesterPhone()).append("\n");
        body.append("Requester Email: ").append(request.getRequesterEmail()).append("\n");
        body.append("Address: ").append(request.getRequesterAddress()).append("\n\n");
        
        if (request.getMessage() != null && !request.getMessage().isEmpty()) {
            body.append("Message: ").append(request.getMessage()).append("\n\n");
        }
        
        body.append("Please consider helping if you are available and healthy.\n");
        body.append("Contact the requester directly for further coordination.\n\n");
        body.append("Thank you for being a life saver!\n");
        body.append("Blood Donation Management System");
        
        return body.toString();
    }
}