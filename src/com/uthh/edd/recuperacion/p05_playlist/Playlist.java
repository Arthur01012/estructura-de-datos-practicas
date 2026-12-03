package com.uthh.edd.recuperacion.p05_playlist;

public class Playlist {

    private Nodo cabeza;
    private int tamano;

    public Playlist() {
        this.cabeza = null;
        this.tamano = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int getTamano() {
        return tamano;
    }

    public void insertarAlInicio(Cancion cancion) {
        cabeza = new Nodo(cancion, cabeza);
        tamano++;
    }

    public void insertarAlFinal(Cancion cancion) {
        Nodo nuevo = new Nodo(cancion, null);
        if (estaVacia()) {
            cabeza = nuevo;
        } else {
            Nodo aux = cabeza;
            while (aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(nuevo);
        }
        tamano++;
    }

    public void insertarEnPosicion(int indice, Cancion cancion) {
        if (indice < 0 || indice > tamano) {
            throw new IndexOutOfBoundsException("Índice fuera de rango (0 a " + tamano + ").");
        }
        if (indice == 0) {
            insertarAlInicio(cancion);
            return;
        }
        Nodo aux = cabeza;
        for (int i = 0; i < indice - 1; i++) {
            aux = aux.getSiguiente();
        }
        Nodo nuevo = new Nodo(cancion, aux.getSiguiente());
        aux.setSiguiente(nuevo);
        tamano++;
    }

    public Cancion eliminarPorPosicion(int indice) {
        if (estaVacia()) {
            throw new IllegalStateException("La playlist está vacía.");
        }
        if (indice < 0 || indice >= tamano) {
            throw new IndexOutOfBoundsException("Índice fuera de rango (0 a " + (tamano - 1) + ").");
        }
        if (indice == 0) {
            Cancion eliminada = cabeza.getDato();
            cabeza = cabeza.getSiguiente();
            tamano--;
            return eliminada;
        }
        Nodo aux = cabeza;
        for (int i = 0; i < indice - 1; i++) {
            aux = aux.getSiguiente();
        }
        Nodo objetivo = aux.getSiguiente();
        aux.setSiguiente(objetivo.getSiguiente());
        tamano--;
        return objetivo.getDato();
    }

    public boolean eliminarPorTitulo(String titulo) {
        if (estaVacia() || titulo == null) {
            return false;
        }
        if (cabeza.getDato().getTitulo().equalsIgnoreCase(titulo.trim())) {
            cabeza = cabeza.getSiguiente();
            tamano--;
            return true;
        }
        Nodo aux = cabeza;
        while (aux.getSiguiente() != null) {
            if (aux.getSiguiente().getDato().getTitulo().equalsIgnoreCase(titulo.trim())) {
                aux.setSiguiente(aux.getSiguiente().getSiguiente());
                tamano--;
                return true;
            }
            aux = aux.getSiguiente();
        }
        return false;
    }

    public Cancion buscarPorTitulo(String titulo) {
        if (titulo == null) {
            return null;
        }
        Nodo aux = cabeza;
        while (aux != null) {
            if (aux.getDato().getTitulo().equalsIgnoreCase(titulo.trim())) {
                return aux.getDato();
            }
            aux = aux.getSiguiente();
        }
        return null;
    }

    public String getDuracionTotalFormateada() {
        int totalSegundos = 0;
        Nodo aux = cabeza;
        while (aux != null) {
            totalSegundos += aux.getDato().getDuracionSegundos();
            aux = aux.getSiguiente();
        }
        return String.format("%02d:%02d", totalSegundos / 60, totalSegundos % 60);
    }

    public void mostrarPlaylist() {
        if (estaVacia()) {
            System.out.println("La playlist está vacía.");
            return;
        }
        Nodo aux = cabeza;
        int i = 0;
        while (aux != null) {
            System.out.println("  [" + i + "] " + aux.getDato());
            aux = aux.getSiguiente();
            i++;
        }
        System.out.println("Total de canciones: " + tamano + " | Duración total: " + getDuracionTotalFormateada());
    }
}
