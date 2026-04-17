package com.example.controller;

import com.example.dao.AlumnoDAO;
import com.example.dao.AlumnoDAOImpl;
import com.example.dao.ProfesorDAO;
import com.example.dao.ProfesorDAOImpl;
import com.example.dao.UsuarioDAO;
import com.example.dao.UsuarioDAOImpl;
import com.example.model.Alumno;
import com.example.model.Profesor;
import com.example.vista.alumnoView;
import com.example.vista.profesorView;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    //ATRIBUTOS
    private Stage stage;

    @FXML
    private TextField txUsuario;
    @FXML
    private PasswordField txPass;
    @FXML
    private ChoiceBox<String> tipo;

    
    private UsuarioDAO usuarioDAO = new UsuarioDAOImpl();
    private AlumnoDAO alumnoDAO = new AlumnoDAOImpl();
    private ProfesorDAO profesorDAO = new ProfesorDAOImpl();

    
    //METODOS

    //iniciar
    @FXML
    public void initialize() {
        tipo.getItems().addAll("Selecciona", "Alumno", "Profesor");
        tipo.setValue("Selecciona");
    }

    //boton limpiar
    @FXML
    private void limpiar() {
        txUsuario.clear();
        txPass.clear();
        tipo.setValue("Selecciona");
    }

    //boton entrar
    @FXML
    private void entrar() {
        String usuario = txUsuario.getText();
        String pass = txPass.getText();
        String rol = tipo.getValue();

        if (usuario.isEmpty() || pass.isEmpty() || rol.equals("Selecciona")) {
            mensajeAlerta("Datos incompletos", "Rellena todos los campos.");
            return;
        }
        
        // Guardamos el stage en el atributo de clase, no en variable local
        this.stage = (Stage) txUsuario.getScene().getWindow();


        // Uso el objeto, no la clase directamente
        if (rol.equals("Alumno") && usuarioDAO.comprobarUsuarioAlumno(usuario, pass)) {
            Alumno alumno = alumnoDAO.buscarPorUsuario(usuario);
            abrirVentanaAlumno(alumno);

        } else if (rol.equals("Profesor") && usuarioDAO.comprobarUsuarioProfesor(usuario, pass)) {
            Profesor profesor = profesorDAO.buscarPorUsuario(usuario);
            abrirVentanaProfesor(profesor);

        } else {
            mensajeAlerta("Error", "Datos incorrectos o rol no coincide.");
        }
        
    }

    @FXML
    private void salir() {
        System.exit(0);
    }

    private void abrirVentanaAlumno(Alumno alumno) {
        try {
            alumnoView vista = new alumnoView();
            vista.start(stage);
            vista.getController().cargarAlumno(alumno);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void abrirVentanaProfesor(Profesor profesor) {
        try {
            profesorView vista = new profesorView();
            vista.start(stage);
            vista.getController().cargarProfesor(profesor);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //para los mensajes emergentes
    private void mensajeAlerta(String titulo, String mensaje) {
        javafx.scene.control.Alert alerta = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText("ERROR");
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }


}
