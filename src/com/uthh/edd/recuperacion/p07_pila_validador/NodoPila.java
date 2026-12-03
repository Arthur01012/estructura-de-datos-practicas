package com.uthh.edd.recuperacion.p07_pila_validador;

public class NodoPila<T> {

    private T dato;
    private NodoPila<T> siguiente;

    public NodoPila(T dato, NodoPila<T> siguiente) {
        this.dato = dato;
        this.siguiente = siguiente;
    }

    public T getDato() {
        return dato;
    }

    public NodoPila<T> getSiguiente() {
        return siguiente;
    }
}
