package com.uthh.edd.recuperacion.p08_cola_ventanilla;

public class Turno {

    private int numeroTurno;
    private String nombreAlumno;
    private String tramite;

    public Turno(int numeroTurno, String nombreAlumno, String tramite) {
        this.numeroTurno = numeroTurno;
        this.nombreAlumno = nombreAlumno;
        this.tramite = tramite;
    }

    public int getNumeroTurno() {
        return numeroTurno;
    }

    public String getNombreAlumno() {
        return nombreAlumno;
    }

    public String getTramite() {
        return tramite;
    }

    @Override
    public String toString() {
        return String.format("Turno #%d | %s | Trámite: %s", numeroTurno, nombreAlumno, tramite);
    }
}
