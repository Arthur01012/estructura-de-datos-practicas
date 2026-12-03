package com.uthh.edd.recuperacion.p10_restaurante;

public class PilaPedidos {

    private static class Nodo {
        Pedido dato;
        Nodo siguiente;

        Nodo(Pedido dato, Nodo siguiente) {
            this.dato = dato;
            this.siguiente = siguiente;
        }
    }

    private Nodo tope;
    private int tamano;

    public boolean estaVacia() {
        return tope == null;
    }

    public int getTamano() {
        return tamano;
    }

    public void push(Pedido pedido) {
        tope = new Nodo(pedido, tope);
        tamano++;
    }

    public Pedido pop() {
        if (estaVacia()) {
            throw new IllegalStateException("No hay pedidos entregados en el historial.");
        }
        Pedido dato = tope.dato;
        tope = tope.siguiente;
        tamano--;
        return dato;
    }

    public Pedido peek() {
        if (estaVacia()) {
            throw new IllegalStateException("No hay pedidos entregados en el historial.");
        }
        return tope.dato;
    }

    /**
     * Calcula el total de ventas de forma recursiva recorriendo los nodos de la pila.
     */
    public double calcularVentasTotalesRecursivo() {
        return sumarRecursivo(tope);
    }

    private double sumarRecursivo(Nodo nodo) {
        if (nodo == null) {
            return 0.0;
        }
        return nodo.dato.getTotal() + sumarRecursivo(nodo.siguiente);
    }

    public void mostrar() {
        if (estaVacia()) {
            System.out.println("  [Sin pedidos entregados]");
            return;
        }
        Nodo aux = tope;
        while (aux != null) {
            System.out.println("  • " + aux.dato);
            aux = aux.siguiente;
        }
    }
}
