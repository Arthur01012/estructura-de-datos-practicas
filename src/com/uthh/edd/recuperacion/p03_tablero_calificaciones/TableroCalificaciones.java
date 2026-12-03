package com.uthh.edd.recuperacion.p03_tablero_calificaciones;

public class TableroCalificaciones {

    public static final int PARCIALES = 3;
    private String[] estudiantes;
    private double[][] calificaciones;

    public TableroCalificaciones(int cantidadEstudiantes) {
        if (cantidadEstudiantes <= 0) {
            throw new IllegalArgumentException("Debe haber al menos 1 estudiante.");
        }
        this.estudiantes = new String[cantidadEstudiantes];
        this.calificaciones = new double[cantidadEstudiantes][PARCIALES];
    }

    public void registrarEstudiante(int indice, String nombre) {
        validarIndiceEstudiante(indice);
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        estudiantes[indice] = nombre.trim();
    }

    public void registrarCalificacion(int indiceEstudiante, int parcial, double nota) {
        validarIndiceEstudiante(indiceEstudiante);
        if (parcial < 0 || parcial >= PARCIALES) {
            throw new IndexOutOfBoundsException("Parcial fuera de rango (0 a 2).");
        }
        if (nota < 0 || nota > 10) {
            throw new IllegalArgumentException("La calificación debe estar entre 0 y 10.");
        }
        calificaciones[indiceEstudiante][parcial] = nota;
    }

    public double promedioEstudiante(int indice) {
        validarIndiceEstudiante(indice);
        double suma = 0;
        for (int j = 0; j < PARCIALES; j++) {
            suma += calificaciones[indice][j];
        }
        return suma / PARCIALES;
    }

    public double promedioParcial(int parcial) {
        if (parcial < 0 || parcial >= PARCIALES) {
            throw new IndexOutOfBoundsException("Parcial fuera de rango.");
        }
        double suma = 0;
        for (int i = 0; i < estudiantes.length; i++) {
            suma += calificaciones[i][parcial];
        }
        return suma / estudiantes.length;
    }

    public int indiceMejorPromedio() {
        int mejor = 0;
        for (int i = 1; i < estudiantes.length; i++) {
            if (promedioEstudiante(i) > promedioEstudiante(mejor)) {
                mejor = i;
            }
        }
        return mejor;
    }

    public int indiceMenorPromedio() {
        int menor = 0;
        for (int i = 1; i < estudiantes.length; i++) {
            if (promedioEstudiante(i) < promedioEstudiante(menor)) {
                menor = i;
            }
        }
        return menor;
    }

    public int contarAprobados() {
        int aprobados = 0;
        for (int i = 0; i < estudiantes.length; i++) {
            if (promedioEstudiante(i) >= 7.0) {
                aprobados++;
            }
        }
        return aprobados;
    }

    public void imprimirReporte() {
        System.out.println("\n=== TABLERO DE CALIFICACIONES ===");
        System.out.printf("%-20s %8s %8s %8s %10s %10s%n",
                "Estudiante", "P1", "P2", "P3", "Promedio", "Estado");
        System.out.println("---------------------------------------------------------------------");

        for (int i = 0; i < estudiantes.length; i++) {
            double prom = promedioEstudiante(i);
            System.out.printf("%-20s %8.2f %8.2f %8.2f %10.2f %10s%n",
                    estudiantes[i],
                    calificaciones[i][0],
                    calificaciones[i][1],
                    calificaciones[i][2],
                    prom,
                    prom >= 7.0 ? "APROBADO" : "REPROBADO");
        }

        System.out.println("---------------------------------------------------------------------");
        System.out.printf("Promedio por parcial -> P1: %.2f | P2: %.2f | P3: %.2f%n",
                promedioParcial(0), promedioParcial(1), promedioParcial(2));
        int mejor = indiceMejorPromedio();
        int menor = indiceMenorPromedio();
        System.out.printf("Mejor promedio: %s (%.2f)%n", estudiantes[mejor], promedioEstudiante(mejor));
        System.out.printf("Menor promedio: %s (%.2f)%n", estudiantes[menor], promedioEstudiante(menor));
        System.out.printf("Aprobados: %d de %d%n", contarAprobados(), estudiantes.length);
    }

    private void validarIndiceEstudiante(int indice) {
        if (indice < 0 || indice >= estudiantes.length) {
            throw new IndexOutOfBoundsException("Índice de estudiante fuera de rango.");
        }
    }
}
