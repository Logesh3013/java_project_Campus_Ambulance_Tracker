package com.ambulance.service;

import com.ambulance.model.AmbulanceRequest;
import com.ambulance.repository.AmbulanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AmbulanceService {

    @Autowired
    private AmbulanceRepository ambulanceRepository;

    public List<AmbulanceRequest> getAllRequests() {
        return ambulanceRepository.findAll();
    }

    public AmbulanceRequest getRequestById(Long id) {
        return ambulanceRepository.findById(id).orElse(null);
    }

    public AmbulanceRequest saveRequest(AmbulanceRequest request) {
        return ambulanceRepository.save(request);
    }

    public void deleteRequest(Long id) {
        ambulanceRepository.deleteById(id);
    }

    public List<AmbulanceRequest> getRequestsByStatus(String status) {
        return ambulanceRepository.findByStatus(status);
    }
}
