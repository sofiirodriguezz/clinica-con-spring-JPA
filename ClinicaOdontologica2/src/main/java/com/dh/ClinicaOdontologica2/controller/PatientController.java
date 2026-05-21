package com.dh.ClinicaOdontologica2.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dh.ClinicaOdontologica2.entities.Patient;
import com.dh.ClinicaOdontologica2.service.PatientService;

@RestController
@RequestMapping("/patient")
public class PatientController {
    
    private final PatientService patientService;

    @Autowired
    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }
// crea un paciente
    @PostMapping("/save")
    public Patient save(@RequestBody Patient patient){
        return patientService.save(patient);
    }
// lista los pacientes
    @GetMapping("/all")
    public List<Patient> getAll(){
        return patientService.findAll();
    }
    // actualizar un paciente

    @PutMapping("/update")
    public Patient update(@RequestBody Patient patient){
        Optional<Patient> optionalPatient = patientService.findById(patient.getId());
        if(optionalPatient.isPresent()){
            patientService.update(patient);
            return patient;
        }else{
            return patient;
        }

    }
    @GetMapping("/id/")
    public Patient findById(@RequestParam Integer id){
        Optional<Patient> optionalPatient = patientService.findById(id);
        if(optionalPatient.isPresent()){
            return optionalPatient.get();
        }
        else{
            return null;
        }
    }
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id){
        Optional<Patient> optionalPatient = patientService.findById(id);
        if(optionalPatient.isPresent()){
            patientService.delete(id);
            return "Se ha borrado el paciente con id: " + id;
        }else{
            return "No existe el paciente con id:" + id;
        }

    }

    // vamos a consultar paciente por apellido
    @GetMapping("/lastname/{lastname}")
    public Patient findByLastname(@PathVariable String lastname){
       Optional<Patient> patient = patientService.findByLastname(lastname);
       if(patient.isPresent()){
        return patient.get();
       }
       return null;
    }

    @GetMapping("/name/{name}")
    public Patient findByName(@PathVariable String name){
        Optional<Patient> patient = patientService.findByName(name);
        if(patient.isPresent()){
            return patient.get();
        }

        return null;

    }
}
