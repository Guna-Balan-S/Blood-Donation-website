package com.bloodlife.app.model;

import javax.persistence.*;

@Entity
public class Donor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String bloodGroup;
    private String phone;
    private String city;

    public Donor(){}

    // getters & setters
    public Integer getId(){return id;}
    public void setId(Integer id){this.id=id;}
    public String getName(){return name;}
    public void setName(String name){this.name=name;}
    public String getBloodGroup(){return bloodGroup;}
    public void setBloodGroup(String bloodGroup){this.bloodGroup=bloodGroup;}
    public String getPhone(){return phone;}
    public void setPhone(String phone){this.phone=phone;}
    public String getCity(){return city;}
    public void setCity(String city){this.city=city;}
}
