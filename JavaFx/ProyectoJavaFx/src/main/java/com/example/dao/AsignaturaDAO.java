package com.example.dao;

import java.util.List;

import com.example.model.Asignaturas;

public interface AsignaturaDAO{
    List<Asignaturas> buscarPorProfesor(long id_profesor);
    
}
