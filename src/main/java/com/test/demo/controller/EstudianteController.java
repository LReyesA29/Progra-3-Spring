package com.test.demo.controller;

import com.test.demo.Entities.EstudianteEntity;
import com.test.demo.Model.Estudiante;
import com.test.demo.implementation.ImplementacionEstudiante;
import com.test.demo.service.EstudianteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/estudiante")
@CrossOrigin("*")
public class EstudianteController {
    @Autowired// estaba comentado prueba 1 
    //funciona/ necesario
    @Qualifier("estudianteServiceImplementation")
    ImplementacionEstudiante impEst;

    @GetMapping(path="/listar",produces=MediaType.APPLICATION_JSON_VALUE)
    public List<EstudianteEntity> listar(){
        return impEst.listar();
    }

    // private final EstudianteService service;

    // public EstudianteController(EstudianteService service) {
    //     this.service = service;
    // }

    // @GetMapping
    // public List<Estudiante> listar() {
    //     return service.listar();
    // }

    // @PostMapping
    // public Estudiante guardar(@RequestBody Estudiante estudiante) {
    //     return service.guardar(estudiante);
    // }
}