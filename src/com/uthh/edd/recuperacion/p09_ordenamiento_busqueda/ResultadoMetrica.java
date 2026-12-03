package com.uthh.edd.recuperacion.p09_ordenamiento_busqueda;

public class ResultadoMetrica {

    private String algoritmo;
    private long comparaciones;
    private long intercambios;
    private String complejidad;

    public ResultadoMetrica(String algoritmo, long comparaciones, long intercambios, String complejidad) {
        this.algoritmo = algoritmo;
        this.comparaciones = comparaciones;
        this.intercambios = intercambios;
        this.complejidad = complejidad;
    }

    public String getAlgoritmo() {
        return algoritmo;
    }

    public long getComparaciones() {
        return comparaciones;
    }

    public long getIntercambios() {
        return intercambios;
    }

    public String getComplejidad() {
        return complejidad;
    }
}
