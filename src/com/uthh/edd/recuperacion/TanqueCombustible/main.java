package com.uthh.edd.recuperacion.TanqueCombustible;
public class main {

    public static void main(String[] args) {
        TanqueCombustible tanque = new TanqueCombustible(50.0, 10.0);
        System.out.println("Capacidad del tanque: " + tanque.getCapacidad() + " litros");
        System.out.println("Nivel actual del tanque: " + tanque.getNivelActual() + " litros");
        tanque.cargar(20.0);
        System.out.println("Nivel actual del tanque después de cargar 20 litros: " + tanque.getNivelActual() + " litros");
        tanque.descargar(15.0);
        System.out.println("Nivel actual del tanque después de descargar 15 litros: " + tanque.getNivelActual() + " litros");
        tanque.porcentajeLlenado();
        tanque.estaEnReserva();
    }
}
