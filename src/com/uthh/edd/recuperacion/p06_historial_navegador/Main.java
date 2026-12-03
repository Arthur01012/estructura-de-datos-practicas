package com.uthh.edd.recuperacion.p06_historial_navegador;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        HistorialNavegador navegador = new HistorialNavegador();
        int opcion;

        do {
            System.out.println("=== PRÁCTICA 6: HISTORIAL DE NAVEGADOR (LISTA DOBLE) ===");
            System.out.println("Página actual: " + navegador.getUrlActual());
            System.out.println("1. Visitar nueva URL");
            System.out.println("2. Ir atrás");
            System.out.println("3. Ir adelante");
            System.out.println("4. Mostrar historial (inicio -> fin)");
            System.out.println("5. Mostrar historial (fin -> inicio)");
            System.out.println("0. Salir");
            opcion = leerEntero(teclado, "Selecciona una opción: ");

            try {
                switch (opcion) {
                    case 1:
                        System.out.print("Ingresa URL (ej. uthh.edu.mx): ");
                        navegador.visitar(teclado.nextLine());
                        System.out.println("Navegando a: " + navegador.getUrlActual());
                        break;
                    case 2:
                        System.out.println("Retrocediste a: " + navegador.atras());
                        break;
                    case 3:
                        System.out.println("Avanzaste a: " + navegador.adelante());
                        break;
                    case 4:
                        navegador.mostrarHistorialAdelante();
                        break;
                    case 5:
                        navegador.mostrarHistorialAtras();
                        break;
                    case 0:
                        System.out.println("Cerrando navegador.");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (IllegalArgumentException | IllegalStateException ex) {
                System.out.println("Aviso: " + ex.getMessage());
            }
            System.out.println();
        } while (opcion != 0);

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
}
