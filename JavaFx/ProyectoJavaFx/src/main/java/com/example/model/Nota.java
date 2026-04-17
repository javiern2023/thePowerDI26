package com.example.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table (name = "notas")

public class Nota {

    //Atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_nota;
    private double nota;

    // Muchas notas pertenecen a una asignatura
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_asignatura")
    private Asignaturas asignatura;

    // Muchas notas pertenecen a un alumno
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_alumno")
    private Alumno alumno;


    /* la BD guarda el id, pero Hibernate ya cargó el objeto completo, 
    así que el nombre sí está disponible. Solo hay que saber cómo llegar a él.*/
    public String getNombreAsignatura() {
        return asignatura.getNombreAsig();
    } 

    public String getNombreAlumno() {
        return alumno.getNombreAlum();
    }
}
    
