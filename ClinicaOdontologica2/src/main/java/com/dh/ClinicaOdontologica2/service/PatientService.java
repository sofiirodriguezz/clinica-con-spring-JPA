package com.dh.ClinicaOdontologica2.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dh.ClinicaOdontologica2.entities.Patient;
import com.dh.ClinicaOdontologica2.repository.PatientRepository;


@Service
public class PatientService {

    private PatientRepository repository;

    @Autowired
    public PatientService(PatientRepository repository) {
        this.repository = repository;
    }

    public Patient save(Patient patient){
        return repository.save(patient);
    }

    public Optional<Patient> findById(Integer id){
        return repository.findById(id);
    }
    public void update(Patient patient){
        repository.save(patient);
    }
    public void delete(Integer id){
        repository.deleteById(id);
    }
    public List<Patient> findAll(){
        return repository.findAll();
    }
    public Optional<Patient> findByLastname(String lastname){
        return repository.findByLastname(lastname);
    }
    public Optional<Patient> findByName(String name){
        return repository.findByName(name);
    }



    
    
}
