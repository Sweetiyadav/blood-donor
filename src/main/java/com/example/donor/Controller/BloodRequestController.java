package com.example.donor.Controller;

import com.example.donor.entity.BloodRequest;
import com.example.donor.service.BloodRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/requests")
public class BloodRequestController {

    @Autowired
    private BloodRequestService bloodRequestService;

    @PostMapping("/send")
    public BloodRequest sendRequest(@RequestBody BloodRequest request) {
        return bloodRequestService.sendRequest(request);
    }

    @GetMapping("/receiver/{id}")
    public List<BloodRequest> getRequestsForReceiver(@PathVariable Long id) {
        return bloodRequestService.getRequestsByReceiver(id);
    }

    @GetMapping("/sender/{id}")
    public List<BloodRequest> getRequestsBySender(@PathVariable Long id) {
        return bloodRequestService.getRequestsBySender(id);
    }
}
