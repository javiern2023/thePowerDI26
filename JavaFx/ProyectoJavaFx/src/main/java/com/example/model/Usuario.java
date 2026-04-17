package com.example.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table (name = "logueo_usuario")

public class Usuario {
    
    // Atributos
    @Id
    private String id_usuario;
    private String pass;
    private String usuario_tipo;

    @OneToMany(mappedBy = "id_usuario_alumno")
    private List<Alumno> listaAlumnos;

    @OneToMany(mappedBy = "id_usuario_profesor")
    private List<Profesor> listaProfesores;

    public void mostrarDatos() {
        System.out.println("ID = " + id_usuario);
        System.out.println("password = " + pass);
        System.out.println("Tipo Usuario = " + usuario_tipo);
    }

}
