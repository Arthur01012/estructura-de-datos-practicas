package com.uthh.edd.recuperacion.p04_contenedor_generico;

public class Registro<T> {

    private Object[] elementos;
    private int tamano;

    public Registro(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor a 0.");
        }
        this.elementos = new Object[capacidad];
        this.tamano = 0;
    }

    public void agregar(T elemento) {
        if (tamano >= elementos.length) {
            throw new IllegalStateException("El registro está lleno (capacidad máxima: " + elementos.length + ").");
        }
        elementos[tamano++] = elemento;
    }

    @SuppressWarnings("unchecked")
    public T obtener(int indice) {
        validarIndice(indice);
        return (T) elementos[indice];
    }

    public void reemplazar(int indice, T nuevoElemento) {
        validarIndice(indice);
        elementos[indice] = nuevoElemento;
    }

    public boolean contiene(T elemento) {
        for (int i = 0; i < tamano; i++) {
            if (elementos[i] != null && elementos[i].equals(elemento)) {
                return true;
            }
        }
        return false;
    }

    public int getTamano() {
        return tamano;
    }

    public int getCapacidad() {
        return elementos.length;
    }

    public void mostrarTodos() {
        if (tamano == 0) {
            System.out.println("[Registro vacío]");
            return;
        }
        for (int i = 0; i < tamano; i++) {
            System.out.println("  [" + i + "] " + elementos[i]);
        }
    }

    private void validarIndice(int indice) {
        if (indice < 0 || indice >= tamano) {
            throw new IndexOutOfBoundsException("Índice fuera de rango: " + indice);
        }
    }
}
