package com.uthh.edd.recuperacion.p04_contenedor_generico;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== PRÁCTICA 4: CONTENEDOR GENÉRICO Registro<T> ===\n");

        // 1. Prueba con Integer
        Registro<Integer> numeros = new Registro<>(4);
        numeros.agregar(10);
        numeros.agregar(25);
        numeros.agregar(40);
        System.out.println("Registro<Integer> (" + numeros.getTamano() + "/" + numeros.getCapacidad() + "):");
        numeros.mostrarTodos();
        System.out.println("¿Contiene 25? " + numeros.contiene(25));
        numeros.reemplazar(1, 99);
        System.out.println("Después de reemplazar índice 1 por 99 -> obtener(1): " + numeros.obtener(1));

        // 2. Prueba con String
        System.out.println("\nRegistro<String>:");
        Registro<String> materias = new Registro<>(3);
        materias.agregar("Estructura de Datos");
        materias.agregar("Programación Orientada a Objetos");
        materias.agregar("Bases de Datos");
        materias.mostrarTodos();
        System.out.println("¿Contiene 'Bases de Datos'? " + materias.contiene("Bases de Datos"));

        // 3. Prueba con TDA Producto
        System.out.println("\nRegistro<Producto>:");
        Registro<Producto> catalogo = new Registro<>(3);
        catalogo.agregar(new Producto("Teclado mecánico", 850.00));
        catalogo.agregar(new Producto("Mouse inalámbrico", 320.50));
        catalogo.mostrarTodos();
        Producto buscado = new Producto("Teclado mecánico", 850.00);
        System.out.println("¿Contiene " + buscado + "? " + catalogo.contiene(buscado));
    }
}
