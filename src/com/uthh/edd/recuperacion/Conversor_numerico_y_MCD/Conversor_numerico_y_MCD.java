//* Objetivo: Resolver problemas matemáticos clásicos sin usar ciclos (for, while, do-while).
//* Requisitos: Implementar en una clase MatematicasRecursivas:
//* aBinario(int n): devuelve una String con la representación binaria de un entero positivo.
//* mcd(int a, int b): máximo común divisor usando el algoritmo de Euclides.
//* esPalindromo(String palabra, int inicio, int fin): verifica si una cadena se lee igual al derecho y al revés.
public class Conversor_numerico_y_MCD {
    public static String aBinario(int n) {
        if (n <= 0) {
            return "0";
        }
        if (n == 1) {
            return "1";
        }
        return aBinario(n / 2) + (n % 2);
    }

    public static int mcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return mcd(b, a % b);
    }

    public static boolean esPalindromo(String palabra, int inicio, int fin) {
        if (inicio >= fin) {
            return true;
        }
        if (palabra.charAt(inicio) != palabra.charAt(fin)) {
            return false;
        }
        return esPalindromo(palabra, inicio + 1, fin - 1);
    }
    
}
