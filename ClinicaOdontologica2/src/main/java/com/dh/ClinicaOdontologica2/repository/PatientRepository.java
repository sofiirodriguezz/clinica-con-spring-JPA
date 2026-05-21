package com.dh.ClinicaOdontologica2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dh.ClinicaOdontologica2.entities.Patient;


@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer>{
    
}
