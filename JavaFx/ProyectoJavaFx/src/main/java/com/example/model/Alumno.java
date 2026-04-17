package com.example.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table (name = "alumno")


public class Alumno {

    //Atributos
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id_alumno;
    private String nombreAlum;
    private String apellidoAlum;
    private String correoAlum;
    @Lob
    @Column(name = "imagenAlum")
    private byte[] imagenAlum;



    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinColumn(name = "id_usuario")
    private Usuario id_usuario_alumno;

    public void mostrarDatos() {
        System.out.println("ID = " + id_alumno);
        System.out.println("Nombre = " + nombreAlum);
        System.out.println("Apellido = " + apellidoAlum);
        System.out.println("Correo = " + correoAlum);
        System.out.println("ID_USUARIO = " + id_usuario_alumno);
    }

}