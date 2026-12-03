package com.uthh.edd.recuperacion.p08_cola_ventanilla;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Cola<Turno> fila = new Cola<>();
        int siguienteNumero = 1;
        int opcion;

        do {
            System.out.println("=== PRÁCTICA 8: VENTANILLA ESCOLAR (COLA - FIFO) ===");
            System.out.println("1. Registrar nuevo turno");
            System.out.println("2. Atender siguiente alumno (dequeue)");
            System.out.println("3. Consultar quién sigue (verFrente)");
            System.out.println("4. Ver cuántos esperan y listar fila");
            System.out.println("0. Salir");
            opcion = leerEntero(teclado, "Selecciona una opción: ");

            try {
                switch (opcion) {
                    case 1:
                        System.out.print("Nombre del alumno: ");
                        String nombre = teclado.nextLine();
                        System.out.print("Trámite a realizar: ");
                        String tramite = teclado.nextLine();
                        Turno turno = new Turno(siguienteNumero++, nombre, tramite);
                        fila.enqueue(turno);
                        System.out.println("Registrado: " + turno);
                        break;
                    case 2:
                        System.out.println("Atendiendo a -> " + fila.dequeue());
                        break;
                    case 3:
                        System.out.println("Siguiente en turno -> " + fila.verFrente());
                        break;
                    case 4:
                        System.out.println("Alumnos en espera: " + fila.getTamano());
                        fila.mostrar();
                        break;
                    case 0:
                        System.out.println("Cerrando ventanilla.");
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
