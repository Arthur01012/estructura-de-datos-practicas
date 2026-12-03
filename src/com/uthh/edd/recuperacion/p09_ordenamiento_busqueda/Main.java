package com.uthh.edd.recuperacion.p09_ordenamiento_busqueda;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] original = {42, 17, 8, 99, 23, 5, 61, 14, 35, 2};

        System.out.println("=== PRÁCTICA 9: LABORATORIO DE ORDENAMIENTO Y BÚSQUEDA ===");
        System.out.println("Arreglo original: " + Arrays.toString(original) + "\n");

        int[] copiaBurbuja = original.clone();
        int[] copiaSeleccion = original.clone();
        int[] copiaInsercion = original.clone();

        ResultadoMetrica[] resultados = {
            AlgoritmosLaboratorio.burbuja(copiaBurbuja),
            AlgoritmosLaboratorio.seleccion(copiaSeleccion),
            AlgoritmosLaboratorio.insercion(copiaInsercion)
        };

        System.out.println("Arreglo ordenado: " + Arrays.toString(copiaInsercion) + "\n");
        System.out.printf("%-12s %15s %15s   %-22s%n",
                "Algoritmo", "Comparaciones", "Intercambios", "Complejidad Big-O");
        System.out.println("---------------------------------------------------------------------");
        for (ResultadoMetrica r : resultados) {
            System.out.printf("%-12s %15d %15d   %-22s%n",
                    r.getAlgoritmo(), r.getComparaciones(), r.getIntercambios(), r.getComplejidad());
        }

        System.out.println("\n--- COMPARATIVA DE BÚSQUEDA ---");
        int objetivo = leerEntero(teclado, "Ingresa un número a buscar en el arreglo ordenado: ");

        int[] resLineal = AlgoritmosLaboratorio.busquedaLineal(copiaInsercion, objetivo);
        int[] resBinaria = AlgoritmosLaboratorio.busquedaBinaria(copiaInsercion, objetivo);

        System.out.printf("Búsqueda Lineal  [O(n)]     -> %s | Iteraciones: %d%n",
                resLineal[0] != -1 ? "Índice " + resLineal[0] : "No encontrado", resLineal[1]);
        System.out.printf("Búsqueda Binaria [O(log n)] -> %s | Iteraciones: %d%n",
                resBinaria[0] != -1 ? "Índice " + resBinaria[0] : "No encontrado", resBinaria[1]);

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
