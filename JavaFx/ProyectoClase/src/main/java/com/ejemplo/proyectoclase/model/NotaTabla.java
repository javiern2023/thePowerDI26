package com.ejemplo.proyectoclase.model;

public class NotaTabla {

    private String asignatura;
    private String alumno;
    private double nota;

    public NotaTabla(String asignatura, String alumno, double nota) {
        this.asignatura = asignatura;
        this.alumno = alumno;
        this.nota = nota;
    }

    public String getAsignatura() { return asignatura; }
    public String getAlumno() { return alumno; }
    public double getNota() { return nota; }
}
