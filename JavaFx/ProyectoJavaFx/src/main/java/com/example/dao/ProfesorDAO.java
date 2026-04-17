package com.example.dao;

import com.example.model.Profesor;

public interface ProfesorDAO {
    Profesor buscarPorUsuario(String id_usuario);
    
}
