package com.test.demo.Model;

public class Estudiante {
    private int identificacion;
    private String nombre;
    private double promedio;
    
    public Estudiante(int identificacion, String nombre, double promedio){
        setIdentificacion(identificacion);
        setNombre(nombre);
        setPromedio(promedio);

    }
    public int getIdentificacion() {
        return identificacion;
    }
    public void setIdentificacion(int identificacion) {
        this.identificacion = identificacion;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public double getPromedio() {
        return promedio;
    }
    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    
}
