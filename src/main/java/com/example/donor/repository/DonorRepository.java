package com.example.donor.repository;

import com.example.donor.entity.Donor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface DonorRepository extends JpaRepository<Donor, Long> {

    @Query("SELECT d FROM Donor d WHERE " +
           "(:bloodGroup IS NULL OR d.bloodGroup = :bloodGroup) AND " +
           "(:gender IS NULL OR d.gender = :gender) AND " +
           "(:city IS NULL OR LOWER(d.city) LIKE LOWER(CONCAT('%', :city, '%')))")
    List<Donor> searchDonors(@Param("bloodGroup") String bloodGroup, 
                            @Param("gender") String gender, 
                            @Param("city") String city);

    @Query("SELECT d FROM Donor d WHERE " +
           "(:bloodGroup IS NULL OR d.bloodGroup = :bloodGroup) AND " +
           "(:gender IS NULL OR d.gender = :gender) AND " +
           "(:city IS NULL OR LOWER(d.city) LIKE LOWER(CONCAT('%', :city, '%'))) AND " +
           "(:address IS NULL OR LOWER(d.address) LIKE LOWER(CONCAT('%', :address, '%')))")
    List<Donor> searchDonorsWithAddress(@Param("bloodGroup") String bloodGroup,
                                       @Param("gender") String gender,
                                       @Param("city") String city,
                                       @Param("address") String address);

    @Query("SELECT d FROM Donor d WHERE " +
           "d.bloodGroup = :bloodGroup AND " +
           "(LOWER(d.city) LIKE LOWER(CONCAT('%', :location, '%')) OR " +
           "LOWER(d.address) LIKE LOWER(CONCAT('%', :location, '%')))")
    List<Donor> findNearbyDonors(@Param("bloodGroup") String bloodGroup,
                                @Param("location") String location);

    // Find donors by mobile number
    Optional<Donor> findByMobile(String mobile);
    
    // Find donors by email
    Optional<Donor> findByEmail(String email);
    
    // Find verified donors
    @Query("SELECT d FROM Donor d WHERE d.isVerified = true")
    List<Donor> findVerifiedDonors();
    
    // Search by pincode for nearby donors
    @Query("SELECT d FROM Donor d WHERE d.pincode = :pincode AND d.bloodGroup = :bloodGroup")
    List<Donor> findByPincodeAndBloodGroup(@Param("pincode") String pincode, @Param("bloodGroup") String bloodGroup);
    
    // Find donors willing to donate
    @Query("SELECT d FROM Donor d WHERE d.willingToDonate = true AND " +
           "(:bloodGroup IS NULL OR d.bloodGroup = :bloodGroup)")
    List<Donor> findWillingDonors(@Param("bloodGroup") String bloodGroup);
    
    // Find donors with unknown blood group
    @Query("SELECT d FROM Donor d WHERE d.isBloodGroupKnown = false")
    List<Donor> findDonorsWithUnknownBloodGroup();
}
