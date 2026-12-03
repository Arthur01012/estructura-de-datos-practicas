package com.uthh.edd.recuperacion.p10_restaurante;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ListaPlatillos catalogo = inicializarCatalogo();
        ColaGenerica<Pedido> colaCocina = new ColaGenerica<>();
        PilaPedidos pilaEntregados = new PilaPedidos();
        int siguientePedido = 1;
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero(teclado, "Selecciona una opción: ");

            try {
                switch (opcion) {
                    case 1:
                        System.out.println("--- CATÁLOGO DE PLATILLOS ---");
                        catalogo.mostrar();
                        break;
                    case 2:
                        catalogo.ordenarPorPrecio();
                        System.out.println("Catálogo ordenado por precio (menor a mayor):");
                        catalogo.mostrar();
                        break;
                    case 3:
                        System.out.print("Nombre del platillo a buscar: ");
                        Platillo encontrado = catalogo.buscarPorNombre(teclado.nextLine());
                        System.out.println(encontrado != null
                                ? "Encontrado: " + encontrado
                                : "No existe ese platillo en el catálogo.");
                        break;
                    case 4:
                        catalogo.mostrar();
                        int idPlatillo = leerEntero(teclado, "ID del platillo: ");
                        Platillo platillo = catalogo.buscarPorId(idPlatillo);
                        if (platillo == null) {
                            System.out.println("ID de platillo no encontrado.");
                            break;
                        }
                        System.out.print("Nombre del cliente: ");
                        String cliente = teclado.nextLine();
                        int cantidad = leerEntero(teclado, "Cantidad: ");
                        Pedido nuevo = new Pedido(siguientePedido++, cliente, platillo, cantidad);
                        colaCocina.enqueue(nuevo);
                        System.out.println("Pedido enviado a cocina: " + nuevo);
                        break;
                    case 5:
                        System.out.println("Pedidos en cocina (" + colaCocina.getTamano() + "):");
                        colaCocina.mostrar();
                        break;
                    case 6:
                        Pedido atendido = colaCocina.dequeue();
                        pilaEntregados.push(atendido);
                        System.out.println("Pedido preparado y entregado: " + atendido);
                        break;
                    case 7:
                        System.out.println("Último pedido entregado: " + pilaEntregados.peek());
                        break;
                    case 8:
                        Pedido revertido = pilaEntregados.pop();
                        colaCocina.enqueue(revertido);
                        System.out.println("Se revirtió la entrega y regresó a cocina: " + revertido);
                        break;
                    case 9:
                        System.out.println("--- REPORTE DE VENTAS ---");
                        pilaEntregados.mostrar();
                        System.out.printf("Total de pedidos entregados: %d%n", pilaEntregados.getTamano());
                        System.out.printf("Ventas totales (cálculo recursivo): $%.2f%n",
                                pilaEntregados.calcularVentasTotalesRecursivo());
                        break;
                    case 0:
                        System.out.println("Cerrando sistema del restaurante.");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (IllegalArgumentException | IllegalStateException ex) {
                System.out.println("Aviso: " + ex.getMessage());
            }
            System.out.println();
        } while (opcion != 0);

        teclado.close();
    }

    private static ListaPlatillos inicializarCatalogo() {
        ListaPlatillos catalogo = new ListaPlatillos();
        catalogo.agregar(new Platillo(1, "Enchiladas Huastecas", 95.00));
        catalogo.agregar(new Platillo(2, "Zacahuil", 120.00));
        catalogo.agregar(new Platillo(3, "Agua de Horchata", 30.00));
        catalogo.agregar(new Platillo(4, "Bocoles (orden de 3)", 55.00));
        return catalogo;
    }

    private static void mostrarMenu() {
        System.out.println("=== PRÁCTICA 10 (INTEGRADORA): RESTAURANTE ===");
        System.out.println("CATÁLOGO (Lista Enlazada)");
        System.out.println(" 1. Ver catálogo de platillos");
        System.out.println(" 2. Ordenar catálogo por precio");
        System.out.println(" 3. Buscar platillo por nombre");
        System.out.println("COCINA (Cola FIFO)");
        System.out.println(" 4. Registrar nuevo pedido");
        System.out.println(" 5. Ver pedidos pendientes en cocina");
        System.out.println(" 6. Despachar siguiente pedido (pasar a entregados)");
        System.out.println("HISTORIAL Y VENTAS (Pila LIFO + Recursión)");
        System.out.println(" 7. Ver último pedido entregado (peek)");
        System.out.println(" 8. Revertir última entrega (pop -> cocina)");
        System.out.println(" 9. Reporte final de ventas");
        System.out.println(" 0. Salir");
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
