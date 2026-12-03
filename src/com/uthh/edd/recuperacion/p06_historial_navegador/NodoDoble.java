package com.uthh.edd.recuperacion.p06_historial_navegador;

public class NodoDoble {

    private String url;
    private NodoDoble anterior;
    private NodoDoble siguiente;

    public NodoDoble(String url) {
        this.url = url;
        this.anterior = null;
        this.siguiente = null;
    }

    public String getUrl() {
        return url;
    }

    public NodoDoble getAnterior() {
        return anterior;
    }

    public void setAnterior(NodoDoble anterior) {
        this.anterior = anterior;
    }

    public NodoDoble getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoDoble siguiente) {
        this.siguiente = siguiente;
    }
}
