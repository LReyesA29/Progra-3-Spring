package com.test.demo.Logic;

import com.test.demo.Model.Estudiante;
//relacion reflexiva en la clase
public class NodoArbol {
    Estudiante estudiante;
    NodoArbol izquierdo, derecho;

    public NodoArbol(Estudiante estudiante){
        this.estudiante = estudiante;
        this.izquierdo = null;
        this.derecho = null;
    }
}
