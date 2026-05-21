package com.dh.ClinicaOdontologica2.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="Address")
public class Address {

    @Id
    @SequenceGenerator(name="adress_sequence", sequenceName="address_sequence", allocationSize=1) //allocation dice q la secuencia vaya de uno en uno
    @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="address_sequence")
    private Integer id;

    private String street;
    private String location;
    private String province;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }
    
}
