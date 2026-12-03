package com.uthh.edd.recuperacion.p08_cola_ventanilla;

public class Cola<T> {

    private NodoCola<T> frente;
    private NodoCola<T> fin;
    private int tamano;

    public Cola() {
        this.frente = null;
        this.fin = null;
        this.tamano = 0;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public int getTamano() {
        return tamano;
    }

    public void enqueue(T dato) {
        NodoCola<T> nuevo = new NodoCola<>(dato);
        if (estaVacia()) {
            frente = nuevo;
            fin = nuevo;
        } else {
            fin.setSiguiente(nuevo);
            fin = nuevo;
        }
        tamano++;
    }

    public T dequeue() {
        if (estaVacia()) {
            throw new IllegalStateException("La cola está vacía.");
        }
        T dato = frente.getDato();
        frente = frente.getSiguiente();
        if (frente == null) {
            fin = null;
        }
        tamano--;
        return dato;
    }

    public T verFrente() {
        if (estaVacia()) {
            throw new IllegalStateException("La cola está vacía.");
        }
        return frente.getDato();
    }

    public void mostrar() {
        if (estaVacia()) {
            System.out.println("[Cola vacía]");
            return;
        }
        NodoCola<T> aux = frente;
        int pos = 1;
        while (aux != null) {
            System.out.println("  " + pos + ". " + aux.getDato());
            aux = aux.getSiguiente();
            pos++;
        }
    }
}
