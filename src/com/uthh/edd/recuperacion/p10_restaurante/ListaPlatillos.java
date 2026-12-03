package com.uthh.edd.recuperacion.p10_restaurante;

public class ListaPlatillos {

    private static class Nodo {
        Platillo dato;
        Nodo siguiente;

        Nodo(Platillo dato, Nodo siguiente) {
            this.dato = dato;
            this.siguiente = siguiente;
        }
    }

    private Nodo cabeza;
    private int tamano;

    public boolean estaVacia() {
        return cabeza == null;
    }

    public void agregar(Platillo platillo) {
        Nodo nuevo = new Nodo(platillo, null);
        if (estaVacia()) {
            cabeza = nuevo;
        } else {
            Nodo aux = cabeza;
            while (aux.siguiente != null) {
                aux = aux.siguiente;
            }
            aux.siguiente = nuevo;
        }
        tamano++;
    }

    public Platillo buscarPorId(int id) {
        Nodo aux = cabeza;
        while (aux != null) {
            if (aux.dato.getId() == id) {
                return aux.dato;
            }
            aux = aux.siguiente;
        }
        return null;
    }

    public Platillo buscarPorNombre(String nombre) {
        if (nombre == null) {
            return null;
        }
        Nodo aux = cabeza;
        while (aux != null) {
            if (aux.dato.getNombre().equalsIgnoreCase(nombre.trim())) {
                return aux.dato;
            }
            aux = aux.siguiente;
        }
        return null;
    }

    /**
     * Ordena el catálogo de menor a mayor precio usando ordenamiento burbuja sobre los nodos.
     */
    public void ordenarPorPrecio() {
        if (tamano <= 1) {
            return;
        }
        boolean huboCambio;
        do {
            huboCambio = false;
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                if (actual.dato.getPrecio() > actual.siguiente.dato.getPrecio()) {
                    Platillo temp = actual.dato;
                    actual.dato = actual.siguiente.dato;
                    actual.siguiente.dato = temp;
                    huboCambio = true;
                }
                actual = actual.siguiente;
            }
        } while (huboCambio);
    }

    public void mostrar() {
        if (estaVacia()) {
            System.out.println("El catálogo está vacío.");
            return;
        }
        Nodo aux = cabeza;
        while (aux != null) {
            System.out.println("  " + aux.dato);
            aux = aux.siguiente;
        }
    }
}
