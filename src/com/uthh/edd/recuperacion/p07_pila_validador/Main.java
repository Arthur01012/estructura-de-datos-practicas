package com.uthh.edd.recuperacion.p07_pila_validador;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Pila<String> historialAcciones = new Pila<>();
        int opcion;

        do {
            System.out.println("=== PRÁCTICA 7: PILA (LIFO) - VALIDADOR Y DESHACER ===");
            System.out.println("1. Módulo A: Validar expresión con paréntesis/corchetes/llaves");
            System.out.println("2. Módulo B: Registrar acción en editor");
            System.out.println("3. Módulo B: Deshacer última acción (pop)");
            System.out.println("4. Módulo B: Ver última acción (peek)");
            System.out.println("5. Módulo B: Mostrar pila de acciones");
            System.out.println("0. Salir");
            opcion = leerEntero(teclado, "Selecciona una opción: ");

            try {
                switch (opcion) {
                    case 1:
                        System.out.print("Ingresa la expresión (ej. {[2 + (3 * 4)]}): ");
                        String exp = teclado.nextLine();
                        System.out.println(ValidadorExpresiones.estaBalanceada(exp)
                                ? "Expresión VÁLIDA (símbolos balanceados)."
                                : "Expresión INVÁLIDA (símbolos desbalanceados).");
                        break;
                    case 2:
                        System.out.print("Describe la acción realizada (ej. 'Escribir título'): ");
                        String accion = teclado.nextLine();
                        historialAcciones.push(accion);
                        System.out.println("Acción apilada.");
                        break;
                    case 3:
                        System.out.println("Se deshizo la acción: " + historialAcciones.pop());
                        break;
                    case 4:
                        System.out.println("Última acción registrada: " + historialAcciones.peek());
                        break;
                    case 5:
                        historialAcciones.mostrar();
                        break;
                    case 0:
                        System.out.println("Saliendo del programa.");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (IllegalStateException ex) {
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
