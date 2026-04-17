package com.example.dao;

import java.util.List;

import com.example.model.Alumno;

public interface AlumnoDAO {
    
    // Buscar el alumno cuando se loguea
    Alumno buscarPorUsuario(String id_usuario);
    List<Alumno> buscarPorAsignatura(long id_asignatura);
}
