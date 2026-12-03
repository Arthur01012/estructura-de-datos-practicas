package com.uthh.edd.recuperacion.p03_tablero_calificaciones;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("=== PRÁCTICA 3: TABLERO DE CALIFICACIONES (ARREGLOS Y MATRICES) ===");

        int n;
        while (true) {
            n = leerEntero(teclado, "¿Cuántos estudiantes vas a registrar? ");
            if (n > 0) {
                break;
            }
            System.out.println("Ingresa una cantidad mayor a 0.");
        }

        TableroCalificaciones tablero = new TableroCalificaciones(n);

        for (int i = 0; i < n; i++) {
            System.out.println("\nEstudiante #" + (i + 1));
            while (true) {
                System.out.print("Nombre: ");
                String nombre = teclado.nextLine();
                try {
                    tablero.registrarEstudiante(i, nombre);
                    break;
                } catch (IllegalArgumentException ex) {
                    System.out.println(ex.getMessage());
                }
            }

            for (int p = 0; p < TableroCalificaciones.PARCIALES; p++) {
                while (true) {
                    double nota = leerDouble(teclado, "Calificación Parcial " + (p + 1) + " (0 - 10): ");
                    try {
                        tablero.registrarCalificacion(i, p, nota);
                        break;
                    } catch (IllegalArgumentException ex) {
                        System.out.println(ex.getMessage());
                    }
                }
            }
        }

        tablero.imprimirReporte();
        teclado.close();
    }

    private static int leerEntero(Scanner teclado, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (teclado.hasNextInt()) {
                int valor = teclado.nextInt();
                teclado.nextLine();
                return valor;
            }
            System.out.println("Entrada inválida. Ingresa un número entero.");
            teclado.nextLine();
        }
    }

    private static double leerDouble(Scanner teclado, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (teclado.hasNextDouble()) {
                double valor = teclado.nextDouble();
                teclado.nextLine();
                return valor;
            }
            System.out.println("Entrada inválida. Ingresa un número válido.");
            teclado.nextLine();
        }
    }
}
