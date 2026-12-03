package com.uthh.edd.recuperacion.p06_historial_navegador;

public class HistorialNavegador {

    private NodoDoble cabeza;
    private NodoDoble cola;
    private NodoDoble actual;

    public HistorialNavegador() {
        this.cabeza = null;
        this.cola = null;
        this.actual = null;
    }

    public boolean estaVacio() {
        return cabeza == null;
    }

    public void visitar(String url) {
        if (url == null || url.trim().isEmpty()) {
            throw new IllegalArgumentException("La URL no puede estar vacía.");
        }
        NodoDoble nuevo = new NodoDoble(url.trim());
        if (estaVacio()) {
            cabeza = nuevo;
            cola = nuevo;
            actual = nuevo;
            return;
        }
        // Si se visita una nueva página desde un punto intermedio, se descarta el historial futuro.
        if (actual.getSiguiente() != null) {
            actual.getSiguiente().setAnterior(null);
            actual.setSiguiente(null);
        }
        actual.setSiguiente(nuevo);
        nuevo.setAnterior(actual);
        actual = nuevo;
        cola = nuevo;
    }

    public String atras() {
        if (actual == null || actual.getAnterior() == null) {
            throw new IllegalStateException("No hay página anterior en el historial.");
        }
        actual = actual.getAnterior();
        return actual.getUrl();
    }

    public String adelante() {
        if (actual == null || actual.getSiguiente() == null) {
            throw new IllegalStateException("No hay página siguiente en el historial.");
        }
        actual = actual.getSiguiente();
        return actual.getUrl();
    }

    public String getUrlActual() {
        if (actual == null) {
            return "(sin páginas visitadas)";
        }
        return actual.getUrl();
    }

    public void mostrarHistorialAdelante() {
        if (estaVacio()) {
            System.out.println("Historial vacío.");
            return;
        }
        System.out.println("Historial (inicio -> fin):");
        NodoDoble aux = cabeza;
        while (aux != null) {
            String marcador = (aux == actual) ? "  <-- [ACTUAL]" : "";
            System.out.println("  • " + aux.getUrl() + marcador);
            aux = aux.getSiguiente();
        }
    }

    public void mostrarHistorialAtras() {
        if (estaVacio()) {
            System.out.println("Historial vacío.");
            return;
        }
        System.out.println("Historial (fin -> inicio):");
        NodoDoble aux = cola;
        while (aux != null) {
            String marcador = (aux == actual) ? "  <-- [ACTUAL]" : "";
            System.out.println("  • " + aux.getUrl() + marcador);
            aux = aux.getAnterior();
        }
    }
}
