package com.ejemplo.proyectoclase.controller;

import com.ejemplo.proyectoclase.dao.Sesion;
import com.ejemplo.proyectoclase.vista.alumnoView;
import com.ejemplo.proyectoclase.vista.profesorView;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import com.ejemplo.proyectoclase.dao.GestionBD;

public class LoginController {

   //ATRIBUTOS
    private Stage stage;

    @FXML
    private TextField txUsuario;
    @FXML
    private PasswordField txPass;
    @FXML
    private ChoiceBox<String> tipo;

    //iniciar
    @FXML
    public void initialize() {
        // Opción fija
        tipo.getItems().add("Selecciona una opción");

        // Cargar datos desde BD
        tipo.getItems().addAll(GestionBD.obtenerCargos());

        // Valor por defecto
        tipo.setValue("Selecciona una opción");
    }

    //boton limpiar
    @FXML
    private void limpiar() {
        txUsuario.clear();
        txPass.clear();
        //tipo.setValue("Selecciona una opción");
        tipo.getSelectionModel().select(0);
    }

    @FXML
    private void entrar() {
        String usuario = txUsuario.getText();
        String pass = txPass.getText();
        String rol = tipo.getValue();

        if (usuario.isEmpty() || pass.isEmpty() || rol.equals("Selecciona una opción")) {
            mensajeAlerta("Datos incompletos", "Rellena todos los campos.");
            return;
        }

        GestionBD gestionBD = new GestionBD();
        int cargo = gestionBD.comprobarUsuario(usuario, pass);

        // Guardamos la sesión
        Sesion.getInstance().iniciarSesion(usuario, cargo);

        if (cargo == -1) {
            mensajeAlerta("Error", "Usuario no dado de alta o datos incorrectos.");
            return;
        }

        // Abrir ventana según el cargo
        switch (cargo) {
            case 1: // Profesor
                abrirVentanaProfesor(usuario);
                break;
            case 2: // Alumno
                abrirVentanaAlumno(usuario);
                break;
            default:
                mensajeAlerta("Error", "Cargo no válido.");
                break;
        }
    }

    @FXML
    private void salir() {
        System.exit(0);
    }

    private void abrirVentanaAlumno(String usuario) {
        try {
            alumnoView vista = new alumnoView();
            vista.start(null);
            vista.getController().cargarUsuario(usuario);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void abrirVentanaProfesor(String usuario) {
        try {
            profesorView vista = new profesorView();
            vista.start(null);
            vista.getController().cargarUsuario(usuario);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void mensajeAlerta(String titulo, String mensaje) {
        javafx.scene.control.Alert alerta = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null); // quitar el header predeterminado
        alerta.setContentText(mensaje);

        // Cambiar el ícono de la ventana
        Stage stage = (Stage) alerta.getDialogPane().getScene().getWindow();
        stage.getIcons().add(new Image(getClass().getResourceAsStream("/imagenes/logo.png")));

        alerta.showAndWait();
    }


}
