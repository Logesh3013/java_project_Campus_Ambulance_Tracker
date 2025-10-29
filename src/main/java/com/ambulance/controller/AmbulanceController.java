package com.ambulance.controller;

import com.ambulance.model.AmbulanceRequest;
import com.ambulance.service.AmbulanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import java.util.List;

@Controller
public class AmbulanceController {

    @Autowired
    private AmbulanceService ambulanceService;

    // Serve index.html
    @GetMapping("/")
    public String homePage() {
        return "index";
    }

    // REST Endpoints
    @GetMapping("/api/requests")
    @ResponseBody
    public List<AmbulanceRequest> getAllRequests() {
        return ambulanceService.getAllRequests();
    }

    @GetMapping("/api/requests/{id}")
    @ResponseBody
    public AmbulanceRequest getRequest(@PathVariable Long id) {
        return ambulanceService.getRequestById(id);
    }

    @PostMapping("/api/requests")
    @ResponseBody
    public AmbulanceRequest addRequest(@RequestBody AmbulanceRequest request) {
        return ambulanceService.saveRequest(request);
    }

    @PutMapping("/api/requests/{id}")
    @ResponseBody
    public AmbulanceRequest updateRequest(@PathVariable Long id, @RequestBody AmbulanceRequest request) {
        AmbulanceRequest existing = ambulanceService.getRequestById(id);
        if (existing != null) {
            existing.setRequesterName(request.getRequesterName());
            existing.setContactNumber(request.getContactNumber());
            existing.setLocation(request.getLocation());
            existing.setStatus(request.getStatus());
            return ambulanceService.saveRequest(existing);
        }
        return null;
    }

    @DeleteMapping("/api/requests/{id}")
    @ResponseBody
    public void deleteRequest(@PathVariable Long id) {
        ambulanceService.deleteRequest(id);
    }
}
