package com.example.dao;

import java.util.List;

import com.example.model.Nota;

public interface NotaDAO {
    List<Nota> buscarPorAlumno(long id_alumno);
    List<Nota> buscarPorAlumnoYAsignatura(long id_alumno, long id_asignatura);
    List<Nota> buscarPorAsignatura(long id_asignatura);
    void guardarNota(Nota nota);
}
