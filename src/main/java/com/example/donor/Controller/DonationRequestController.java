// package com.example.donor.Controller;


// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.PutMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.bind.annotation.RestController;

// import com.example.donor.entity.DonationRequest;
// import com.example.donor.service.DonationRequestService;

// @RestController
// @RequestMapping("/api/requests")
// public class DonationRequestController {
//     @Autowired
//     private DonationRequestService requestService;

//     @PostMapping
//     public DonationRequest createRequest(@RequestBody DonationRequest request) {
//         return requestService.createRequest(request);
//     }

//     @PutMapping("/{id}/status")
//     public DonationRequest updateStatus(@PathVariable Long id, @RequestParam DonationRequest.Status status) {
//         return requestService.updateStatus(id, status);
//     }
// }