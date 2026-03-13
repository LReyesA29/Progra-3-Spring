package com.test.demo.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "estudiantes")
public class EstudianteEntity {
    @Id
    //@Column(name = "idEstudiante")
    // para evitar que busque id_estudiante en la base
    //genera espacio al atributo
    private int idEstudiante;
    private String nombreEstudiante;
    private int edad;

    public EstudianteEntity() {

    }

    public EstudianteEntity(int id, String nombreEstudiante, int edad) {
        this.idEstudiante = id;
        this.nombreEstudiante = nombreEstudiante;
        this.edad = edad;
    }

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(int id) {
        this.idEstudiante = id;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombre) {
        this.nombreEstudiante = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int nombre) {
        this.edad = nombre;
    }

    @Override
    public String toString() {
        return "EstudianteEntity [id=" + idEstudiante + ", nombreEstudiante=" + nombreEstudiante + ", edad="
                + edad + "]";
    }

}
