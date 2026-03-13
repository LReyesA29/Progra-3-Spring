package com.test.demo.Logic;

import javax.crypto.KEM.Encapsulated;

import com.test.demo.Model.*;

public class ArbolBinarioEstudiante {
    private NodoArbol raiz;

    public ArbolBinarioEstudiante() {
        this.raiz = null;

    }
    // En orden inorder, inorden I-R-D
    // Preorden R-I_D
    // postorden I-D-R

    public void insertar(Estudiante estudiante) {
        raiz = insertarRec(raiz, estudiante);
    }

    private NodoArbol insertarRec(NodoArbol raiz, Estudiante estudiante) {
        if (raiz == null) {
            return new NodoArbol(estudiante);
        }
        if (estudiante.getIdentificacion() < raiz.estudiante.getIdentificacion()) {
            raiz.izquierdo = insertarRec(raiz.izquierdo, estudiante);

        } else if (estudiante.getIdentificacion() > raiz.estudiante.getIdentificacion()) {
            raiz.derecho = insertarRec(raiz.derecho, estudiante);
        }
        return raiz;
    }

    public void inOrden() {
        inOrdenRec(raiz);
    }

    private void inOrdenRec(NodoArbol raiz) {
        if (raiz != null) {
            inOrdenRec(raiz.izquierdo);
            System.out.println(raiz.estudiante.getNombre());
            inOrdenRec(raiz.derecho);
        }
    }

    public void preOrden() {
        preOrdenRec(raiz);
    }

    private void preOrdenRec(NodoArbol raiz) {
        if (raiz != null) {
            System.out.println(raiz.estudiante.getNombre());
            preOrdenRec(raiz.izquierdo);
            preOrdenRec(raiz.derecho);
        }
    }

    public void postOrden() {
        postOrdenRec(raiz);
    }

    private void postOrdenRec(NodoArbol raiz) {
        if (raiz != null) {
            postOrdenRec(raiz.izquierdo);
            postOrdenRec(raiz.derecho);
            System.out.println(raiz.estudiante.getNombre());

        }
    }

    public Estudiante buscarNodo(int identificacion) {
        NodoArbol actual = raiz;
        while (actual != null) {
            if (identificacion == actual.estudiante.getIdentificacion()) {
                return actual.estudiante;
            }
            if (identificacion < actual.estudiante.getIdentificacion()) {
                actual = actual.izquierdo;
            } else {
                actual = actual.derecho;
            }
        }
        return null;
    }

    private Estudiante obtenerPadreRecursivo(NodoArbol actual, NodoArbol padre, int identificacion) {
        if (actual == null) {
            return null;
        }
        if (identificacion == actual.estudiante.getIdentificacion()) {
            return padre != null ? padre.estudiante : null;
        }
        if (identificacion < actual.estudiante.getIdentificacion()) {
            return obtenerPadreRecursivo(actual.izquierdo, actual, identificacion);
        } else {
            return obtenerPadreRecursivo(actual.derecho, actual, identificacion);

        }
    }

    public Estudiante obtenerPadre(int identificacion) {
        return obtenerPadreRecursivo(raiz, null, identificacion);
    }

    private int calcularAlturaRec(NodoArbol raiz) {
        if (raiz == null) {
            return 0;
        }
        int recorridoIzq = calcularAlturaRec(raiz.izquierdo);
        int recorridoDer = calcularAlturaRec(raiz.derecho);
        return 1 + Math.max(recorridoIzq, recorridoDer);
    }

    public int calcularAltura() {
        return calcularAlturaRec(raiz);
    }

    public int contarNodos(NodoArbol raiz) {
        if (raiz == null) {
            return 0;
        }

        int recorridoIzq = contarNodos(raiz.izquierdo);
        int recorridoDer = contarNodos(raiz.derecho);

        return 1 + recorridoIzq + recorridoDer;
    }

    // objeto = 0
    // no cortar hijos sino remplazarlos al "abuelo"
    // si tiene dos hijos el izquierdo toma su lugar
    public void eliminar(int identificacion) {
        raiz = eliminarRec(raiz, identificacion);
    }

    private NodoArbol eliminarRec(NodoArbol raiz, int identificacion) {

        if (raiz == null) {
            return null;
        }
        if (identificacion < raiz.estudiante.getIdentificacion()) {
            raiz.izquierdo = eliminarRec(raiz.izquierdo, identificacion);
        } else if (identificacion > raiz.estudiante.getIdentificacion()) {
            raiz.derecho = eliminarRec(raiz.derecho, identificacion);
        } else {
            // validar nodo hoja
            if (raiz.izquierdo == null && raiz.derecho == null) {
                return null;
            }
            // solo hijo der
            if (raiz.izquierdo == null) {
                return raiz.derecho;
            }
            // hijo izq
            if (raiz.derecho == null) {
                return raiz.izquierdo;
            }
            // dos hijos
            NodoArbol mayorIzq = obtenerMayor(raiz.izquierdo);
            raiz.estudiante = mayorIzq.estudiante;
            raiz.izquierdo = eliminarRec(
                    raiz.izquierdo,
                    mayorIzq.estudiante.getIdentificacion());
        }
        return raiz;
    }

    private NodoArbol obtenerMayor(NodoArbol nodo) {
        while (nodo.derecho != null) {
            nodo = nodo.derecho;
        }
        return nodo;
    }

    public NodoArbol getRaiz() {
        return raiz;
    }

}
