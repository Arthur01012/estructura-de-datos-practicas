//* Objetivo: Simular el tanque de un vehículo con capacidad máxima fija.
//* Requisitos:
//* Atributos privados: capacidadMaxima (litros), nivelActual, reservaActiva (boolean).
//* Métodos: cargar(double litros), consumir(double litros), porcentajeLlenado(), estaEnReserva() (<= 15% de la capacidad).
//* No permitir cargas que excedan capacidadMaxima ni consumos mayores al nivel actual.
package com.uthh.edd.recuperacion.TanqueCombustible;
public class TanqueCombustible {

    private double capacidadMaxima;
    private double nivelActual;
    private boolean reservaActiva;

    public TanqueCombustible(double capacidadMaxima, double par1) {
        this.capacidadMaxima = capacidadMaxima;
        this.nivelActual = 0;
        this.reservaActiva = false;
    }

    public void cargar(double litros) {
        if (litros < 0) {
            System.out.println("No se puede cargar una cantidad negativa de combustible.");
            return;
        }
        if (nivelActual + litros > capacidadMaxima) {
            System.out.println("No se puede cargar más de la capacidad máxima del tanque.");
            nivelActual = capacidadMaxima;
        } else {
            nivelActual += litros;
        }
    }

    public void descargar(double litros) {
        if (litros < 0) {
            System.out.println("No se puede descargar una cantidad negativa de combustible.");
            return;
        }
        if (nivelActual - litros < 0) {
            System.out.println("No se puede descargar más de lo que hay en el tanque.");
            nivelActual = 0;
        } else {
            nivelActual -= litros;
        }
    }

    public void porcentajeLlenado() {
        double porcentaje = (nivelActual / capacidadMaxima) * 100;
        System.out.printf("El tanque está lleno al %.2f%%\n", porcentaje);
    }

    public void estaEnReserva() {//(<= 15% de la capacidad máxima)
        if (nivelActual <= capacidadMaxima * 0.15) {
            reservaActiva = true;
            System.out.println("El tanque está en reserva.");
        } else {
            reservaActiva = false;
            System.out.println("El tanque no está en reserva.");
        }
    }

}
