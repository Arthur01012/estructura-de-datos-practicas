package com.uthh.edd.recuperacion.p02_recursividad;

public class UtilidadesRecursivas {

    /**
     * Suma los dígitos de un entero positivo.
     * Caso base: si n < 10, devuelve n.
     * Caso recursivo: (n % 10) + sumarDigitos(n / 10).
     */
    public static int sumarDigitos(int n) {
        if (n < 0) {
            n = -n;
        }
        if (n < 10) {
            return n;
        }
        return (n % 10) + sumarDigitos(n / 10);
    }

    /**
     * Calcula base^exp para exponentes enteros >= 0.
     * Caso base: si exp == 0, devuelve 1.
     * Caso recursivo: base * potencia(base, exp - 1).
     */
    public static long potencia(int base, int exp) {
        if (exp < 0) {
            throw new IllegalArgumentException("El exponente debe ser mayor o igual a 0.");
        }
        if (exp == 0) {
            return 1;
        }
        return base * potencia(base, exp - 1);
    }

    /**
     * Cuenta cuántas veces aparece un carácter en una cadena.
     * Caso base: si texto está vacío, devuelve 0.
     * Caso recursivo: (primer carácter == objetivo ? 1 : 0) + contarCaracter(resto).
     */
    public static int contarCaracter(String texto, char objetivo) {
        if (texto == null || texto.isEmpty()) {
            return 0;
        }
        int suma = (texto.charAt(0) == objetivo) ? 1 : 0;
        return suma + contarCaracter(texto.substring(1), objetivo);
    }

    /**
     * Busca un valor en un arreglo a partir de un índice dado.
     * Caso base 1: si indice >= arr.length, no se encontró (-1).
     * Caso base 2: si arr[indice] == valor, devuelve indice.
     * Caso recursivo: buscarEnArreglo(arr, valor, indice + 1).
     */
    public static int buscarEnArreglo(int[] arr, int valor, int indice) {
        if (arr == null || indice >= arr.length) {
            return -1;
        }
        if (arr[indice] == valor) {
            return indice;
        }
        return buscarEnArreglo(arr, valor, indice + 1);
    }
}
