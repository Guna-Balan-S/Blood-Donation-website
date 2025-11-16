package com.bloodlife.app.repository;

import com.bloodlife.app.model.Donor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DonorRepository extends JpaRepository<Donor,Integer> {
    List<Donor> findByBloodGroupIgnoreCase(String bloodGroup);
    List<Donor> findByCityIgnoreCase(String city);
}
