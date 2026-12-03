package com.uthh.edd.recuperacion.p09_ordenamiento_busqueda;

public class AlgoritmosLaboratorio {

    public static ResultadoMetrica burbuja(int[] arr) {
        long comparaciones = 0;
        long intercambios = 0;
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean huboCambio = false;
            for (int j = 0; j < n - 1 - i; j++) {
                comparaciones++;
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    intercambios++;
                    huboCambio = true;
                }
            }
            if (!huboCambio) {
                break;
            }
        }
        return new ResultadoMetrica("Burbuja", comparaciones, intercambios, "O(n^2) | Mejor: O(n)");
    }

    public static ResultadoMetrica seleccion(int[] arr) {
        long comparaciones = 0;
        long intercambios = 0;
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                comparaciones++;
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                int temp = arr[i];
                arr[i] = arr[minIdx];
                arr[minIdx] = temp;
                intercambios++;
            }
        }
        return new ResultadoMetrica("Selección", comparaciones, intercambios, "O(n^2)");
    }

    public static ResultadoMetrica insercion(int[] arr) {
        long comparaciones = 0;
        long movimientos = 0;
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int clave = arr[i];
            int j = i - 1;
            while (j >= 0) {
                comparaciones++;
                if (arr[j] > clave) {
                    arr[j + 1] = arr[j];
                    movimientos++;
                    j--;
                } else {
                    break;
                }
            }
            arr[j + 1] = clave;
        }
        return new ResultadoMetrica("Inserción", comparaciones, movimientos, "O(n^2) | Mejor: O(n)");
    }

    /**
     * Retorna {indiceEncontrado, iteraciones}.
     */
    public static int[] busquedaLineal(int[] arr, int objetivo) {
        int iteraciones = 0;
        for (int i = 0; i < arr.length; i++) {
            iteraciones++;
            if (arr[i] == objetivo) {
                return new int[]{i, iteraciones};
            }
        }
        return new int[]{-1, iteraciones};
    }

    /**
     * Requiere arreglo ordenado ascendentemente. Retorna {indiceEncontrado, iteraciones}.
     */
    public static int[] busquedaBinaria(int[] arr, int objetivo) {
        int izquierda = 0;
        int derecha = arr.length - 1;
        int iteraciones = 0;
        while (izquierda <= derecha) {
            iteraciones++;
            int medio = izquierda + (derecha - izquierda) / 2;
            if (arr[medio] == objetivo) {
                return new int[]{medio, iteraciones};
            }
            if (arr[medio] < objetivo) {
                izquierda = medio + 1;
            } else {
                derecha = medio - 1;
            }
        }
        return new int[]{-1, iteraciones};
    }
}
