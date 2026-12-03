
public class Laberinto_y_conteo_en_arreglos {

    public static String invertirCadena(String texto) {
        if (texto == null || texto.length() <= 1) {
            return texto;
        } else {
            return invertirAuxiliar(texto, texto.length() - 1);
        }

    }

    public static String invertirAuxiliar(String texto, int indice) {
        if (indice == 0) {
            return String.valueOf(texto.charAt(indice));
        } else {
            return texto.charAt(indice) + invertirAuxiliar(texto, indice - 1);
        }
    }

    public static int maximoArreglo(int[] arr, int indice) {
        if (indice == 0) {
            return arr[0];
        } else {
            int maximoRestante = maximoArreglo(arr, indice - 1);
            return Math.max(arr[indice], maximoRestante);
        }
    }

    public static int contarPares(int[] arr, int indice) {
        if (indice < 0) {
            return 0;
        } else {
            int aux = contarPares(arr, indice - 1);
            if (arr[indice] % 2 == 0) {
                return aux + 1;
            } else {
                return aux;
            }
        }
    }

    public static int producto(int a, int b) {
        if (b == 0) {
            return 0;
        } else if (b > 0) {
            return a + producto(a, b - 1);
        }
        return -producto(a, -b);
    }
}
