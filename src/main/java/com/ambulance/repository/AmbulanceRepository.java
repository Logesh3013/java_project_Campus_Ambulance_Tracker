package com.ambulance.repository;

import com.ambulance.model.AmbulanceRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AmbulanceRepository extends JpaRepository<AmbulanceRequest, Long> {
    List<AmbulanceRequest> findByStatus(String status);
}
