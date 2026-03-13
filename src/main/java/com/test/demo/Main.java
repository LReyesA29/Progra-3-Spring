package com.test.demo;

import com.test.demo.Logic.ArbolBinarioEstudiante;
import com.test.demo.Logic.NodoArbol;
import com.test.demo.Model.Estudiante;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        ArbolBinarioEstudiante arbol = new ArbolBinarioEstudiante();

        arbol.insertar(new Estudiante(103, "Carlos", 4.5));
        arbol.insertar(new Estudiante(101, "Ana", 3.8));
        arbol.insertar(new Estudiante(105, "Pedor", 4.2));
        arbol.insertar(new Estudiante(102, "Luisa", 3.9));
        arbol.insertar(new Estudiante(100, "Luisa", 3.9));
        System.out.println("Hay "+arbol.contarNodos(arbol.getRaiz())+" Nodos");
        System.out.println("La altura es: "+arbol.calcularAltura());
        arbol.eliminar(103);
        

        // System.out.println("Arbol En orden: ");
        arbol.inOrden();

        // System.out.println("\nArbol despues de la eliminacion");
        // arbol.inOrden();

    }
}
