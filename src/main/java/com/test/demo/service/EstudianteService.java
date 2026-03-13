package com.test.demo.service;

import com.test.demo.Model.Estudiante;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Service
public class EstudianteService {

    private List<Estudiante> estudiantes = new ArrayList<>();

    public List<Estudiante> listar() {
        return estudiantes;
    }

    public Estudiante guardar(Estudiante estudiante) {
        estudiantes.add(estudiante);
        return estudiante;
    }

@RequestMapping("/ejemplos")
@CrossOrigin(origins="*")
	

	@GetMapping(path="/listarEjemplo/",produces= MediaType.APPLICATION_JSON_VALUE)

	public List<Estudiante> listarEstudiantes(){

		List<Estudiante> estudiantes = new ArrayList<>();

		estudiantes.add(new Estudiante(22,"aaaasd",30.0));

		return estudiantes;

	}

	

	// @GetMapping(path="/sumarEjemplo/", consumes = MediaType.APPLICATION_JSON_VALUE,produces= MediaType.APPLICATION_JSON_VALUE)

	// public RespuestaSumaDTO obtenerResultadoSuma(@RequestBody SumaDTO EstructuraSuma){

		

	// 	int resultado = EstructuraSuma.getNumero1() + EstructuraSuma.getNumero2();

	// 	String mensaje = "El resultado es exitoso prueba";

	// 	RespuestaSumaDTO res = new RespuestaSumaDTO(mensaje,resultado,EstructuraSuma.getNumero1(),EstructuraSuma.getNumero2());

	// 	return res;

	// }    
}