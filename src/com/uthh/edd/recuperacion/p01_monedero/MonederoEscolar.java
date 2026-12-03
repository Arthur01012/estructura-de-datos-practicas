package com.uthh.edd.recuperacion.p01_monedero;

public class MonederoEscolar {

    private String matricula;
    private String titular;
    private double saldo;
    private boolean bloqueado;

    public MonederoEscolar(String matricula, String titular, double saldoInicial) {
        if (matricula == null || matricula.trim().isEmpty()) {
            throw new IllegalArgumentException("La matrícula no puede estar vacía.");
        }
        if (titular == null || titular.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del titular no puede estar vacío.");
        }
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo.");
        }
        this.matricula = matricula.trim();
        this.titular = titular.trim();
        this.saldo = saldoInicial;
        this.bloqueado = false;
    }

    public void recargar(double monto) {
        if (bloqueado) {
            throw new IllegalStateException("El monedero está bloqueado. Desbloquéalo antes de recargar.");
        }
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a recargar debe ser mayor a 0.");
        }
        saldo += monto;
    }

    public void pagar(double monto) {
        if (bloqueado) {
            throw new IllegalStateException("El monedero está bloqueado. No se pueden realizar pagos.");
        }
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a pagar debe ser mayor a 0.");
        }
        if (monto > saldo) {
            throw new IllegalStateException("Saldo insuficiente. Saldo actual: $" + String.format("%.2f", saldo));
        }
        saldo -= monto;
    }

    public void bloquear() {
        bloqueado = true;
    }

    public void desbloquear() {
        bloqueado = false;
    }

    public double consultarSaldo() {
        return saldo;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getTitular() {
        return titular;
    }

    public boolean isBloqueado() {
        return bloqueado;
    }

    @Override
    public String toString() {
        return String.format("MonederoEscolar[matricula=%s, titular=%s, saldo=$%.2f, estado=%s]",
                matricula, titular, saldo, bloqueado ? "BLOQUEADO" : "ACTIVO");
    }
}
