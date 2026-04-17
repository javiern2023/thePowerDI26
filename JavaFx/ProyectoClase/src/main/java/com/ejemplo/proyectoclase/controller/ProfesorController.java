package com.ejemplo.proyectoclase.controller;

import com.ejemplo.proyectoclase.dao.GestionBD;
import com.ejemplo.proyectoclase.dao.Sesion;
import com.ejemplo.proyectoclase.model.NotaTabla;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;

import java.util.List;

public class ProfesorController {

    // sesión
    private String usuario;
    private int idProfesor;

    // LABEL SUPERIOR
    @FXML private Label NombreProf;

    // COMBOBOX
    @FXML private ChoiceBox<String> cbAsignatura;
    @FXML private ChoiceBox<String> cbAlumno;

    // TABLA
    @FXML private TableView<NotaTabla> tablaNotasProf;
    @FXML private TableColumn<NotaTabla,String> colAsignatura;
    @FXML private TableColumn<NotaTabla,String> colAlumno;
    @FXML private TableColumn<NotaTabla,Double> colNota;

    // TEXTFIELD NOTA
    @FXML private TextField txNota;

    // =====================================================
    // RECIBE USUARIO DESDE LOGIN
    // =====================================================
    public void cargarUsuario(String usuario) {
        this.usuario = usuario;
        NombreProf.setText(usuario);

        // obtener id del profesor
        idProfesor = GestionBD.obtenerIdUsuario(usuario);

        // cargar asignaturas que imparte
        cargarAsignaturas();
    }

    // =====================================================
    // INITIALIZE
    // =====================================================
    @FXML
    public void initialize() {

        // configurar columnas tabla
        colAsignatura.setCellValueFactory(new PropertyValueFactory<>("asignatura"));
        colAlumno.setCellValueFactory(new PropertyValueFactory<>("alumno"));
        colNota.setCellValueFactory(new PropertyValueFactory<>("nota"));

        tablaNotasProf.setEditable(false); // no editable

        // cuando selecciona asignatura → cargar alumnos + tabla
        cbAsignatura.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, asignaturaSeleccionada) -> {

                    if (asignaturaSeleccionada != null &&
                            !asignaturaSeleccionada.equals("Seleccione asignatura")) {

                        cargarAlumnos(asignaturaSeleccionada);
                        cargarTablaAsignatura(asignaturaSeleccionada);
                    }
                }
        );

        // cuando selecciona alumno → filtrar tabla
        cbAlumno.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, alumnoSeleccionado) -> {

                    String asignatura = cbAsignatura.getValue();

                    if (alumnoSeleccionado != null &&
                            !alumnoSeleccionado.equals("Seleccione alumno")) {

                        tablaNotasProf.getItems().setAll(
                                GestionBD.obtenerNotaAlumno(asignatura, alumnoSeleccionado)
                        );
                    }
                }
        );
    }

    // =====================================================
    // CARGAR ASIGNATURAS DEL PROFESOR
    // =====================================================
    private void cargarAsignaturas() {

        List<String> asignaturas =
                GestionBD.obtenerAsignaturasProfesor(idProfesor);

        cbAsignatura.getItems().clear();
        cbAsignatura.getItems().add("Seleccione asignatura");
        cbAsignatura.getItems().addAll(asignaturas);

        cbAsignatura.getSelectionModel().selectFirst();
    }

    // =====================================================
    // CARGAR ALUMNOS DE UNA ASIGNATURA
    // =====================================================
    private void cargarAlumnos(String asignatura) {

        List<String> alumnos =
                GestionBD.obtenerAlumnosDeMateria(asignatura);

        cbAlumno.getItems().clear();
        cbAlumno.getItems().add("Seleccione alumno");
        cbAlumno.getItems().addAll(alumnos);

        cbAlumno.getSelectionModel().selectFirst();
    }

    // =====================================================
    // CARGAR TABLA CON TODOS LOS ALUMNOS + NOTAS
    // =====================================================
    private void cargarTablaAsignatura(String asignatura) {

        tablaNotasProf.getItems().setAll(
                GestionBD.obtenerNotasAsignatura(asignatura)
        );
    }

    // =====================================================
    // BOTÓN GUARDAR NOTA
    // =====================================================
    @FXML
    private void guardarNota() {

        try {
            String asignatura = cbAsignatura.getValue();
            String alumno = cbAlumno.getValue();

            if (asignatura.equals("Seleccione asignatura") ||
                    alumno.equals("Seleccione alumno")) {

                mostrarAlerta("Selecciona asignatura y alumno");
                return;
            }

            double nota = Double.parseDouble(txNota.getText());

            // actualizar BD
            GestionBD.actualizarNota(asignatura, alumno, nota);

            // refrescar tabla con ese alumno
            tablaNotasProf.getItems().setAll(
                    GestionBD.obtenerNotaAlumno(asignatura, alumno)
            );

            txNota.clear();

        } catch (NumberFormatException e) {
            mostrarAlerta("Introduce una nota válida");
        }
    }

    @FXML
    private void volverLogin(ActionEvent event) {
        try {
            // Cargar ventana login
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/login.fxml")
            );
            Parent root = loader.load();

            Stage stageLogin = new Stage();
            stageLogin.setTitle("Login");
            stageLogin.setScene(new Scene(root));
            stageLogin.show();

            // Cerrar ventana actual (MUY IMPORTANTE)
            Stage stageActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stageActual.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =====================================================
    // ALERTA
    // =====================================================
    private void mostrarAlerta(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }


}