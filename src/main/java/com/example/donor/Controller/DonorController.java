package com.example.donor.Controller;

import com.example.donor.entity.Donor;
import com.example.donor.entity.DonorRequest;
import com.example.donor.repository.DonorRepository;
import com.example.donor.service.DonorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Base64;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/donors")
public class DonorController {

    @Autowired
    private DonorRepository donorRepository;
    
    @Autowired
    private DonorService donorService;

    // Register new donor with OTP
    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> registerDonor(@RequestBody Donor donor) {
        Map<String, String> response = new HashMap<>();
        
        String result = donorService.registerDonor(donor, true);
        
        switch (result) {
            case "DONOR_EXISTS":
                response.put("status", "error");
                response.put("message", "Donor with this mobile number already exists");
                return ResponseEntity.badRequest().body(response);
            case "OTP_SENT":
                response.put("status", "success");
                response.put("message", "OTP sent to your mobile number. Please verify to complete registration.");
                return ResponseEntity.ok(response);
            default:
                response.put("status", "error");
                response.put("message", "Registration failed. Please try again.");
                return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Verify OTP
    @PostMapping("/verify-otp")
    public ResponseEntity<Map<String, String>> verifyOtp(@RequestBody Map<String, String> request) {
        Map<String, String> response = new HashMap<>();
        String mobile = request.get("mobile");
        String otp = request.get("otp");
        
        if (donorService.verifyOtpAndActivate(mobile, otp)) {
            response.put("status", "success");
            response.put("message", "Registration completed successfully");
            return ResponseEntity.ok(response);
        } else {
            response.put("status", "error");
            response.put("message", "Invalid OTP or verification failed");
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Upload profile photo
    @PostMapping("/{id}/upload-photo")
    public ResponseEntity<Map<String, String>> uploadProfilePhoto(
            @PathVariable Long id, 
            @RequestParam("photo") MultipartFile file) {
        Map<String, String> response = new HashMap<>();
        
        try {
            if (file.isEmpty()) {
                response.put("status", "error");
                response.put("message", "No file uploaded");
                return ResponseEntity.badRequest().body(response);
            }
            
            // Convert file to base64 string
            byte[] photoBytes = file.getBytes();
            String base64Photo = Base64.getEncoder().encodeToString(photoBytes);
            
            Donor donor = donorRepository.findById(id).orElse(null);
            if (donor != null) {
                donor.setProfilePhoto(base64Photo);
                donorRepository.save(donor);
                
                response.put("status", "success");
                response.put("message", "Profile photo uploaded successfully");
                return ResponseEntity.ok(response);
            } else {
                response.put("status", "error");
                response.put("message", "Donor not found");
                return ResponseEntity.badRequest().body(response);
            }
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to upload photo: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Update donor profile
    @PutMapping("/{id}/profile")
    public ResponseEntity<Donor> updateProfile(@PathVariable Long id, @RequestBody Donor donor) {
        Donor updatedDonor = donorService.updateDonorProfile(id, donor);
        if (updatedDonor != null) {
            return ResponseEntity.ok(updatedDonor);
        }
        return ResponseEntity.notFound().build();
    }
    
    // Send blood request to donor
    @PostMapping("/send-request")
    public ResponseEntity<Map<String, String>> sendBloodRequest(@RequestBody DonorRequest request) {
        Map<String, String> response = new HashMap<>();
        
        if (donorService.sendBloodRequest(request)) {
            response.put("status", "success");
            response.put("message", "Blood request sent successfully. The donor will be notified via email.");
            return ResponseEntity.ok(response);
        } else {
            response.put("status", "error");
            response.put("message", "Failed to send blood request");
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping("/add")
    public Donor addDonor(@RequestBody Donor donor) {
        return donorRepository.save(donor);
    }

    @GetMapping("/search")
    public List<Donor> searchDonors(
            @RequestParam(required = false) String bloodGroup,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) String city
    ) {
        return donorRepository.searchDonors(bloodGroup, gender, city);
    }

    @GetMapping("/search/advanced")
    public List<Donor> searchDonorsAdvanced(
            @RequestParam(required = false) String bloodGroup,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String address
    ) {
        return donorRepository.searchDonorsWithAddress(bloodGroup, gender, city, address);
    }

    @GetMapping("/search/nearby")
    public List<Donor> searchNearbyDonors(
            @RequestParam String bloodGroup,
            @RequestParam String location
    ) {
        return donorRepository.findNearbyDonors(bloodGroup, location);
    }
    
    // Enhanced search with more filters
    @GetMapping("/search/enhanced")
    public List<Donor> searchDonorsEnhanced(
            @RequestParam(required = false) String bloodGroup,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String pincode,
            @RequestParam(required = false) Boolean willingToDonate
    ) {
        return donorService.searchDonorsEnhanced(bloodGroup, city, pincode, willingToDonate);
    }
    
    // Get donors with unknown blood group
    @GetMapping("/unknown-blood-group")
    public List<Donor> getDonorsWithUnknownBloodGroup() {
        return donorService.getDonorsWithUnknownBloodGroup();
    }

    @GetMapping("/{id}")
    public Donor getDonorById(@PathVariable Long id) {
        return donorRepository.findById(id).orElse(null);
    }

    @GetMapping("/profile/{id}")
    public Donor getDonorProfile(@PathVariable Long id) {
        return donorRepository.findById(id).orElse(null);
    }

    @GetMapping("/all")
    public List<Donor> getAllDonors() {
        return donorRepository.findAll();
    }
}

