package com.uthh.edd.recuperacion.p05_playlist;

public class Cancion {

    private String titulo;
    private String artista;
    private int duracionSegundos;

    public Cancion(String titulo, String artista, int duracionSegundos) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede estar vacío.");
        }
        if (duracionSegundos <= 0) {
            throw new IllegalArgumentException("La duración debe ser mayor a 0 segundos.");
        }
        this.titulo = titulo.trim();
        this.artista = (artista == null || artista.trim().isEmpty()) ? "Desconocido" : artista.trim();
        this.duracionSegundos = duracionSegundos;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getArtista() {
        return artista;
    }

    public int getDuracionSegundos() {
        return duracionSegundos;
    }

    public String getDuracionFormateada() {
        int min = duracionSegundos / 60;
        int seg = duracionSegundos % 60;
        return String.format("%02d:%02d", min, seg);
    }

    @Override
    public String toString() {
        return titulo + " - " + artista + " (" + getDuracionFormateada() + ")";
    }
}
