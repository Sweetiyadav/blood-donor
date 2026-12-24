package com.example.donor.repository; 

import com.example.donor.entity.BloodRequest; 
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BloodRequestRepository extends JpaRepository<BloodRequest, Long> {
    List<BloodRequest> findByReceiverId(Long receiverId);
    List<BloodRequest> findBySenderId(Long senderId);
}