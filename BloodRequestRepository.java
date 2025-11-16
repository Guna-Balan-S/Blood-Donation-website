package com.bloodlife.app.repository;

import com.bloodlife.app.model.BloodRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BloodRequestRepository extends JpaRepository<BloodRequest,Integer> {
    List<BloodRequest> findByStatus(String status);
}
