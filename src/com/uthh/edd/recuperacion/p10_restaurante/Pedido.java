package com.uthh.edd.recuperacion.p10_restaurante;

public class Pedido {

    private int numeroPedido;
    private String cliente;
    private Platillo platillo;
    private int cantidad;

    public Pedido(int numeroPedido, String cliente, Platillo platillo, int cantidad) {
        if (cliente == null || cliente.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente no puede estar vacío.");
        }
        if (platillo == null) {
            throw new IllegalArgumentException("El platillo no puede ser nulo.");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0.");
        }
        this.numeroPedido = numeroPedido;
        this.cliente = cliente.trim();
        this.platillo = platillo;
        this.cantidad = cantidad;
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public String getCliente() {
        return cliente;
    }

    public Platillo getPlatillo() {
        return platillo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getTotal() {
        return platillo.getPrecio() * cantidad;
    }

    @Override
    public String toString() {
        return String.format("Pedido #%d | Cliente: %s | %dx %s | Total: $%.2f",
                numeroPedido, cliente, cantidad, platillo.getNombre(), getTotal());
    }
}
