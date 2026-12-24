package com.example.donor.repository;

import com.example.donor.entity.DonorRequest;
import com.example.donor.entity.Donor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface DonorRequestRepository extends JpaRepository<DonorRequest, Long> {
    
    // Find requests by donor
    List<DonorRequest> findByDonor(Donor donor);
    
    // Find requests by requester
    List<DonorRequest> findByRequester(Donor requester);
    
    // Find pending requests for a donor
    @Query("SELECT dr FROM DonorRequest dr WHERE dr.donor = :donor AND dr.status = 'PENDING'")
    List<DonorRequest> findPendingRequestsForDonor(@Param("donor") Donor donor);
    
    // Find requests by status
    List<DonorRequest> findByStatus(DonorRequest.RequestStatus status);
    
    // Find requests by blood group
    List<DonorRequest> findByBloodGroup(String bloodGroup);
    
    // Find urgent requests
    @Query("SELECT dr FROM DonorRequest dr WHERE dr.urgency IN ('HIGH', 'CRITICAL') AND dr.status = 'PENDING'")
    List<DonorRequest> findUrgentRequests();
}