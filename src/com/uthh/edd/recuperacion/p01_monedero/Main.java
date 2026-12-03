package com.uthh.edd.recuperacion.p01_monedero;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("=== PRÁCTICA 1: MONEDERO ESCOLAR (TDA) ===");
        System.out.print("Matrícula del estudiante: ");
        String matricula = teclado.nextLine();
        System.out.print("Nombre del titular: ");
        String titular = teclado.nextLine();
        double saldoInicial = leerDouble(teclado, "Saldo inicial: ");

        MonederoEscolar monedero = new MonederoEscolar(matricula, titular, saldoInicial);
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero(teclado, "Selecciona una opción: ");

            try {
                switch (opcion) {
                    case 1:
                        System.out.printf("Saldo disponible: $%.2f%n", monedero.consultarSaldo());
                        break;
                    case 2:
                        double recarga = leerDouble(teclado, "Monto a recargar: ");
                        monedero.recargar(recarga);
                        System.out.printf("Recarga exitosa. Nuevo saldo: $%.2f%n", monedero.consultarSaldo());
                        break;
                    case 3:
                        double pago = leerDouble(teclado, "Monto a pagar en cafetería: ");
                        monedero.pagar(pago);
                        System.out.printf("Pago realizado. Saldo restante: $%.2f%n", monedero.consultarSaldo());
                        break;
                    case 4:
                        monedero.bloquear();
                        System.out.println("Monedero bloqueado.");
                        break;
                    case 5:
                        monedero.desbloquear();
                        System.out.println("Monedero desbloqueado.");
                        break;
                    case 6:
                        System.out.println(monedero);
                        break;
                    case 0:
                        System.out.println("Saliendo del sistema.");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (IllegalArgumentException | IllegalStateException ex) {
                System.out.println("Operación rechazada: " + ex.getMessage());
            }
            System.out.println();
        } while (opcion != 0);

        teclado.close();
    }

    private static void mostrarMenu() {
        System.out.println("--- MENÚ MONEDERO ---");
        System.out.println("1. Consultar saldo");
        System.out.println("2. Recargar saldo");
        System.out.println("3. Pagar consumo");
        System.out.println("4. Bloquear monedero");
        System.out.println("5. Desbloquear monedero");
        System.out.println("6. Ver estado completo");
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
