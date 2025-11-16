package com.bloodlife.app.controller;

import com.bloodlife.app.model.BloodRequest;
import com.bloodlife.app.repository.BloodRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/request")
@CrossOrigin(origins="*")
public class RequestController {
    @Autowired private BloodRequestRepository repo;

    @PostMapping("/create")
    public BloodRequest create(@RequestBody BloodRequest br){
        br.setStatus("NEW");
        return repo.save(br);
    }

    @GetMapping("/all")
    public List<BloodRequest> all(){ return repo.findAll(); }

    @GetMapping("/status/{status}")
    public List<BloodRequest> byStatus(@PathVariable String status){ return repo.findByStatus(status); }

    @PutMapping("/update/{id}")
    public BloodRequest update(@PathVariable Integer id, @RequestBody BloodRequest br){
        return repo.findById(id).map(existing -> {
            existing.setStatus(br.getStatus());
            return repo.save(existing);
        }).orElseThrow();
    }
}
