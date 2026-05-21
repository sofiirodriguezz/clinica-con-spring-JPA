package com.dh.ClinicaOdontologica2.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dh.ClinicaOdontologica2.entities.Dentist;
import com.dh.ClinicaOdontologica2.service.DentistService;

@RestController
@RequestMapping("/dentist")
public class DentistController {
    
    private final DentistService dentistService;

    @Autowired
    public DentistController(DentistService dentistService) {
        this.dentistService = dentistService;
    }
//  vamos a crear un dentista
    @PostMapping("/save")
    public Dentist save(@RequestBody Dentist dentist){ // el odontologo va a venir en el body de la peticion
        return dentistService.save(dentist);
    }
// vamos a listar todos los dentistas
    @GetMapping("/all")
    public List<Dentist> getAll(){
        return dentistService.findAll();
    }
// buscar dentista por id
    @GetMapping("/id/{id}")
    public ResponseEntity<Dentist> findById(@PathVariable Integer id){
        Optional<Dentist> dentistWanted= dentistService.findById(id);
        if(dentistWanted.isPresent()){
            return ResponseEntity.ok(dentistWanted.get());
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

    }
// actualizar un dentista
    @PutMapping("/update")
    public Dentist update(@RequestBody Dentist dentist){
        // vamos a buscar el odonotologo del parametro a ver si existe:
        Optional<Dentist> optionalDentist = dentistService.findById(dentist.getId());
        if(optionalDentist.isPresent()){
            dentistService.update(dentist);
            return dentist;
        }else{
            return dentist;
        }
    }
//  borrar dentista por id
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id){
        Optional<Dentist> optionalDentist =dentistService.findById(id);
        if(optionalDentist.isPresent()){
            dentistService.delete(id);
            return "Se elimino el odontologo con id: " + id;
        }else{
            return "No se encontro el odontologo con id:" + id;
        }

    }

}
