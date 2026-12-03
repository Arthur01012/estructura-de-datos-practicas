package com.uthh.edd.recuperacion.p05_playlist;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Playlist playlist = new Playlist();
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero(teclado, "Selecciona una opción: ");

            try {
                switch (opcion) {
                    case 1:
                        playlist.mostrarPlaylist();
                        break;
                    case 2:
                        playlist.insertarAlInicio(leerCancion(teclado));
                        System.out.println("Canción agregada al inicio.");
                        break;
                    case 3:
                        playlist.insertarAlFinal(leerCancion(teclado));
                        System.out.println("Canción agregada al final.");
                        break;
                    case 4:
                        int idx = leerEntero(teclado, "Índice (desde 0): ");
                        playlist.insertarEnPosicion(idx, leerCancion(teclado));
                        System.out.println("Canción agregada en la posición " + idx + ".");
                        break;
                    case 5:
                        int posEliminar = leerEntero(teclado, "Índice a eliminar (desde 0): ");
                        System.out.println("Eliminada: " + playlist.eliminarPorPosicion(posEliminar));
                        break;
                    case 6:
                        System.out.print("Título a eliminar: ");
                        String titEliminar = teclado.nextLine();
                        System.out.println(playlist.eliminarPorTitulo(titEliminar)
                                ? "Canción eliminada."
                                : "No se encontró esa canción.");
                        break;
                    case 7:
                        System.out.print("Título a buscar: ");
                        String titBuscar = teclado.nextLine();
                        Cancion encontrada = playlist.buscarPorTitulo(titBuscar);
                        System.out.println(encontrada != null
                                ? "Encontrada: " + encontrada
                                : "No se encontró la canción.");
                        break;
                    case 0:
                        System.out.println("Saliendo de la playlist.");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (IllegalArgumentException | IllegalStateException | IndexOutOfBoundsException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
            System.out.println();
        } while (opcion != 0);

        teclado.close();
    }

    private static Cancion leerCancion(Scanner teclado) {
        System.out.print("Título: ");
        String titulo = teclado.nextLine();
        System.out.print("Artista: ");
        String artista = teclado.nextLine();
        int duracion = leerEntero(teclado, "Duración (segundos): ");
        return new Cancion(titulo, artista, duracion);
    }

    private static void mostrarMenu() {
        System.out.println("=== PRÁCTICA 5: PLAYLIST MUSICAL (LISTA SIMPLE) ===");
        System.out.println("1. Mostrar playlist y duración total");
        System.out.println("2. Insertar canción al inicio");
        System.out.println("3. Insertar canción al final");
        System.out.println("4. Insertar canción en posición");
        System.out.println("5. Eliminar canción por posición");
        System.out.println("6. Eliminar canción por título");
        System.out.println("7. Buscar canción por título");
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
