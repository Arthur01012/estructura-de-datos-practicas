package com.uthh.edd.recuperacion.p10_restaurante;

public class ColaGenerica<T> {

    private static class Nodo<E> {
        E dato;
        Nodo<E> siguiente;

        Nodo(E dato) {
            this.dato = dato;
        }
    }

    private Nodo<T> frente;
    private Nodo<T> fin;
    private int tamano;

    public boolean estaVacia() {
        return frente == null;
    }

    public int getTamano() {
        return tamano;
    }

    public void enqueue(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (estaVacia()) {
            frente = nuevo;
            fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }
        tamano++;
    }

    public T dequeue() {
        if (estaVacia()) {
            throw new IllegalStateException("No hay pedidos pendientes en cocina.");
        }
        T dato = frente.dato;
        frente = frente.siguiente;
        if (frente == null) {
            fin = null;
        }
        tamano--;
        return dato;
    }

    public void mostrar() {
        if (estaVacia()) {
            System.out.println("  [Sin pedidos pendientes]");
            return;
        }
        Nodo<T> aux = frente;
        while (aux != null) {
            System.out.println("  • " + aux.dato);
            aux = aux.siguiente;
        }
    }
}
