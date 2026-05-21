package com.dh.ClinicaOdontologica2.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.dh.ClinicaOdontologica2.entities.Patient;


@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer>{

    @Query("SELECT p from Patient p where p.lastname =?1")
    Optional<Patient> findByLastname(String lastname);

    // no hace falta el query porq escribimos correctamente el metodo del nombre
    Optional<Patient> findByName(String name);
    
}
