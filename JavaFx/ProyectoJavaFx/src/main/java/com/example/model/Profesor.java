package com.example.model;

import java.util.List;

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
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table (name = "profesor")

public class Profesor {

    //Atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_profesor;
    private String nombreProf;
    private String apellidoProf;
    private String correoProf;
    @Lob
    @Column(name = "imagenProf")
    private byte[] imagenProf;


    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "id_usuario")
    private Usuario id_usuario_profesor;

    @OneToMany(mappedBy = "profesor")
    private List<Asignaturas> listaAsignatura;

    
    @Lob
    private byte[] fotoProfesor;

    public void mostrarDatos() {
        System.out.println("Id = " + id_profesor);
        System.out.println("Nombre = " + nombreProf);
        System.out.println("Apellido = " + apellidoProf);
        System.out.println("Correo = " + correoProf);
        System.out.println("Id_usuario = " + id_usuario_profesor);
    }

}