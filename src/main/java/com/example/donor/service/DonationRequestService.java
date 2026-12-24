// package com.example.donor.service;



// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import com.example.donor.entity.DonationRequest;
// import com.example.donor.repository.DonationRequestRepository;

// @Service
// public class DonationRequestService {
//     @Autowired
//     private DonationRequestRepository requestRepository;

//     public DonationRequest createRequest(DonationRequest request) {
//         return requestRepository.save(request);
//     }

//     public DonationRequest updateStatus(Long id, DonationRequest.Status status) {
//         DonationRequest request = requestRepository.findById(id).orElseThrow();
//         request.setStatus(status);
//         return requestRepository.save(request);
//     }
// }