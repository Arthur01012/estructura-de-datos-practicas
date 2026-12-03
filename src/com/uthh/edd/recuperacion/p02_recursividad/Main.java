package com.uthh.edd.recuperacion.p02_recursividad;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] arregloDemo = {14, 7, 23, 4, 19, 8, 42};
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero(teclado, "Selecciona una opción: ");

            try {
                switch (opcion) {
                    case 1:
                        int num = leerEntero(teclado, "Ingresa un número entero: ");
                        System.out.println("Suma de dígitos: " + UtilidadesRecursivas.sumarDigitos(num));
                        break;
                    case 2:
                        int base = leerEntero(teclado, "Base: ");
                        int exp = leerEntero(teclado, "Exponente (>= 0): ");
                        System.out.println(base + "^" + exp + " = " + UtilidadesRecursivas.potencia(base, exp));
                        break;
                    case 3:
                        System.out.print("Ingresa una cadena de texto: ");
                        String texto = teclado.nextLine();
                        System.out.print("Carácter a contar: ");
                        String entrada = teclado.nextLine();
                        if (entrada.isEmpty()) {
                            System.out.println("Debes ingresar al menos un carácter.");
                        } else {
                            char objetivo = entrada.charAt(0);
                            System.out.println("Apariciones de '" + objetivo + "': "
                                    + UtilidadesRecursivas.contarCaracter(texto, objetivo));
                        }
                        break;
                    case 4:
                        System.out.println("Arreglo actual: " + Arrays.toString(arregloDemo));
                        int buscado = leerEntero(teclado, "Valor a buscar: ");
                        int pos = UtilidadesRecursivas.buscarEnArreglo(arregloDemo, buscado, 0);
                        System.out.println(pos != -1
                                ? "Encontrado en el índice: " + pos
                                : "El valor no se encuentra en el arreglo.");
                        break;
                    case 0:
                        System.out.println("Saliendo del programa.");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
            System.out.println();
        } while (opcion != 0);

        teclado.close();
    }

    private static void mostrarMenu() {
        System.out.println("=== PRÁCTICA 2: CAJA DE HERRAMIENTAS RECURSIVA ===");
        System.out.println("1. Sumar dígitos de un número");
        System.out.println("2. Calcular potencia (base^exponente)");
        System.out.println("3. Contar apariciones de un carácter");
        System.out.println("4. Buscar elemento en arreglo");
        System.out.println("0. Salir");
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
