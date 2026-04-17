package com.example.dao;

public interface UsuarioDAO {
    // Busco un usuario por su id para el login
    boolean comprobarUsuarioAlumno(String id_usuario, String pass);
    boolean comprobarUsuarioProfesor(String id_usuario, String pass);
}
