package com.ejemplo.proyectoclase.dao;


public class Sesion {
    private static Sesion instancia;
    private String usuario;
    private int cargo; // 1=Alumno, 2=Profesor
    private int idUsuario;
    private Sesion() {}

    public static Sesion getInstance() {
        if (instancia == null) {
            instancia = new Sesion();
        }
        return instancia;
    }

    public void iniciarSesion(String usuario, int cargo) {
        this.usuario = usuario;
        this.cargo = cargo;
        this.idUsuario = GestionBD.obtenerIdUsuario(usuario);
    }

    public String getUsuario() {
        return usuario;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public int getCargo() {
        return cargo;
    }
}