package com.ejemplo.proyectoclase.controller;

import com.ejemplo.proyectoclase.dao.GestionBD;
import com.ejemplo.proyectoclase.dao.Sesion;
import com.ejemplo.proyectoclase.model.NotaTabla;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.util.List;

public class AlumnoController {

    // ======================
    // FXML
    // ======================
    @FXML private Label NombreAlum;

    @FXML private ChoiceBox<String> cbAsignatura;

    @FXML private TableView<NotaTabla> tablaNotasAlum;
    @FXML private TableColumn<NotaTabla, String> colAsignatura;
    @FXML private TableColumn<NotaTabla, Double> colNota;

    // ======================
    // OBSERVABLE LIST (CLAVE)
    // ======================
    private final ObservableList<NotaTabla> listaNotas =
            FXCollections.observableArrayList();
    private String usuario;

    public void cargarUsuario(String usuario) {

        this.usuario = usuario;

        NombreAlum.setText(usuario);

        int idAlumno = GestionBD.obtenerIdUsuario(usuario);

        cargarAsignaturas(idAlumno);
        cargarTablaCompleta();
    }

    // ======================
    // INIT
    // ======================
    @FXML
    public void initialize() {

        colAsignatura.setCellValueFactory(new PropertyValueFactory<>("asignatura"));
        colNota.setCellValueFactory(new PropertyValueFactory<>("nota"));

        // 🔥 IMPORTANTE: vincular una sola vez
        tablaNotasAlum.setItems(listaNotas);

        // filtro combo
        cbAsignatura.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, nuevaAsignatura) -> {

                    if (nuevaAsignatura != null &&
                            !nuevaAsignatura.equals("Todas")) {

                        cargarPorAsignatura(nuevaAsignatura);
                    } else {
                        cargarTablaCompleta();
                    }
                }
        );
    }

    // ======================
    // CARGAR USUARIO
    // ======================
    public void cargarUsuario() {

        Sesion sesion = Sesion.getInstance();

        NombreAlum.setText(sesion.getUsuario());

        cargarAsignaturas(sesion.getIdUsuario());
        cargarTablaCompleta();
    }

    // ======================
    // ASIGNATURAS
    // ======================
    private void cargarAsignaturas(int idAlumno) {

        List<String> asignaturas =
                GestionBD.obtenerAsignaturasAlumno(idAlumno);

        cbAsignatura.getItems().clear();
        cbAsignatura.getItems().add("Todas");
        cbAsignatura.getItems().addAll(asignaturas);

        cbAsignatura.getSelectionModel().selectFirst();
    }

    // ======================
    // TABLA COMPLETA
    // ======================
    private void cargarTablaCompleta() {

        Sesion sesion = Sesion.getInstance();

        List<NotaTabla> notas =
                GestionBD.obtenerNotasAlumno(sesion.getIdUsuario());

        // 🔥 USAR OBSERVABLE LIST (NO setItems/setAll directo)
        listaNotas.setAll(notas);
    }

    // ======================
    // FILTRAR POR ASIGNATURA
    // ======================
    private void cargarPorAsignatura(String asignatura) {

        Sesion sesion = Sesion.getInstance();

        List<NotaTabla> notas =
                GestionBD.obtenerNotaAlumno(
                        asignatura,
                        sesion.getUsuario()
                );

        listaNotas.setAll(notas);
    }

    // ======================
    // VOLVER LOGIN
    // ======================
    @FXML
    private void volverLogin() {

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/Login.fxml")
            );

            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Login");
            stage.show();

            // cerrar ventana actual
            Stage actual = (Stage) NombreAlum.getScene().getWindow();
            actual.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}