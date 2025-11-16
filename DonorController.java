package com.bloodlife.app.controller;

import com.bloodlife.app.model.Donor;
import com.bloodlife.app.service.DonorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/donor")
@CrossOrigin(origins="*")
public class DonorController {
    @Autowired private DonorService donorService;

    @PostMapping("/add")
    public Donor add(@RequestBody Donor d){ return donorService.add(d); }

    @GetMapping("/search/{group}")
    public List<Donor> search(@PathVariable String group){ return donorService.byGroup(group); }

    @GetMapping("/city/{city}")
    public List<Donor> byCity(@PathVariable String city){ return donorService.byCity(city); }
}
