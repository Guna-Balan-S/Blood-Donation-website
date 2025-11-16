package com.bloodlife.app.service;

import com.bloodlife.app.model.Donor;
import com.bloodlife.app.repository.DonorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DonorService {
    @Autowired private DonorRepository donorRepository;

    public Donor add(Donor d){ return donorRepository.save(d); }
    public List<Donor> byGroup(String g){ return donorRepository.findByBloodGroupIgnoreCase(g); }
    public List<Donor> byCity(String city){ return donorRepository.findByCityIgnoreCase(city); }
}
