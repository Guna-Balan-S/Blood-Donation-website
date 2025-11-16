package com.bloodlife.app.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class BloodRequest {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String patientName;
    private String bloodGroup;
    private String hospital;
    private String city;
    private String status; // NEW, CONTACTED, FULFILLED

    private LocalDateTime createdAt;

    public BloodRequest(){ this.createdAt = LocalDateTime.now(); }

    // getters & setters
    public Integer getId(){return id;}
    public void setId(Integer id){this.id=id;}
    public String getPatientName(){return patientName;}
    public void setPatientName(String patientName){this.patientName=patientName;}
    public String getBloodGroup(){return bloodGroup;}
    public void setBloodGroup(String bloodGroup){this.bloodGroup=bloodGroup;}
    public String getHospital(){return hospital;}
    public void setHospital(String hospital){this.hospital=hospital;}
    public String getCity(){return city;}
    public void setCity(String city){this.city=city;}
    public String getStatus(){return status;}
    public void setStatus(String status){this.status=status;}
    public LocalDateTime getCreatedAt(){return createdAt;}
    public void setCreatedAt(LocalDateTime createdAt){this.createdAt=createdAt;}
}
