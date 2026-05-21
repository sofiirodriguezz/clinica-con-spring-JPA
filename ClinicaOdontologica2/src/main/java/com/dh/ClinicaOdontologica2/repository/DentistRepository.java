package com.dh.ClinicaOdontologica2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dh.ClinicaOdontologica2.entities.Dentist;

// capa que se conecta a la base de datos
@Repository
public interface  DentistRepository extends JpaRepository<Dentist,Integer> {
    

}
