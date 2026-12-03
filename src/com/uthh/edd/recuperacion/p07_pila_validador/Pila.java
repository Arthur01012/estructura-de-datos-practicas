package com.uthh.edd.recuperacion.p07_pila_validador;

public class Pila<T> {

    private NodoPila<T> tope;
    private int tamano;

    public Pila() {
        this.tope = null;
        this.tamano = 0;
    }

    public boolean estaVacia() {
        return tope == null;
    }

    public int getTamano() {
        return tamano;
    }

    public void push(T dato) {
        tope = new NodoPila<>(dato, tope);
        tamano++;
    }

    public T pop() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila está vacía.");
        }
        T dato = tope.getDato();
        tope = tope.getSiguiente();
        tamano--;
        return dato;
    }

    public T peek() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila está vacía.");
        }
        return tope.getDato();
    }

    public void mostrar() {
        if (estaVacia()) {
            System.out.println("[Pila vacía]");
            return;
        }
        NodoPila<T> aux = tope;
        System.out.println("Tope ->");
        while (aux != null) {
            System.out.println("  | " + aux.getDato());
            aux = aux.getSiguiente();
        }
    }
}
