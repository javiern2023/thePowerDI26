package com.example.controller;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;

import com.example.dao.NotaDAO;
import com.example.dao.NotaDAOImpl;
import com.example.model.Alumno;
import com.example.model.Nota;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.util.Callback;


public class AlumnoController {
    //ATRIBUTO
    @FXML
    private ChoiceBox<String> cbAsignatura;
    @FXML
    private TableView<Nota> tablaNotasAlum;
    @FXML
    private TableColumn<Nota, String> colAsignatura;
    @FXML
    private TableColumn<Nota, Double> colNota;
    @FXML
    private Button btnVolverAlum;
    @FXML
    private Label NombreAlum;
    @FXML
    private Label ApellidoAlum;
    @FXML
    private Label correoAlum;
    @FXML
    private ImageView ImgAlumno;

    // DAO para acceder a las notas
    private NotaDAO notaDAO = new NotaDAOImpl();

    // Alumno que ha iniciado sesión
    private Alumno alumnoActual;

    // Lista donde guardamos todas las notas del alumno
    private List<Nota> notasAlumno;

    // MÉTODOS
    /**
     * initialize: solo configura las columnas de la tabla.
     * No carga datos del alumno porque dependen de quién haya iniciado sesión.
     */
    @FXML
    public void initialize() {
        // Configuramos columnas
        colAsignatura.setCellValueFactory(new PropertyValueFactory<>("nombreAsignatura"));
        colNota.setCellValueFactory(new PropertyValueFactory<>("nota"));
    }

    //Método que se llama desde el login para cargar todo el alumno.
    public void cargarAlumno(Alumno alumno) {
        this.alumnoActual = alumno;
        // --- Labels ---
        NombreAlum.setText(alumno.getNombreAlum());
        ApellidoAlum.setText(alumno.getApellidoAlum());
        correoAlum.setText(alumno.getCorreoAlum());

        //Imagen
        if (alumno.getImagenAlum() != null && alumno.getImagenAlum().length > 0) {
            ImgAlumno.setImage(new Image(new ByteArrayInputStream(alumno.getImagenAlum())));
        } else {
            // Imagen por defecto si no hay foto en la BBDD
            ImgAlumno.setImage(new Image(
                getClass().getResourceAsStream("/com/example/images/user.png")
            ));
        }

        //Notas
        notasAlumno = notaDAO.buscarPorAlumno(alumno.getId_alumno());
        tablaNotasAlum.setItems(FXCollections.observableArrayList(notasAlumno));

        //ChoiceBox
        cargarAsignaturas();
    }

    //Carga las asignaturas en el ChoiceBox y configura el listener.
    private void cargarAsignaturas() {
        ObservableList<String> listaAsignaturas = FXCollections.observableArrayList();
        listaAsignaturas.add("Todas");

        for (int i = 0; i < notasAlumno.size(); i++) {
            String nombreAsig = notasAlumno.get(i).getAsignatura().getNombreAsig();
            if (!listaAsignaturas.contains(nombreAsig)) {
                listaAsignaturas.add(nombreAsig);
            }
        }

        cbAsignatura.setItems(listaAsignaturas);
        cbAsignatura.getSelectionModel().selectFirst();

        // Listener sin lambda
        cbAsignatura.getSelectionModel().selectedItemProperty()
            .addListener(new ChangeListener<String>() {
                @Override
                public void changed(ObservableValue<? extends String> observable,
                                    String oldValue, String newValue) {
                    if (newValue != null) {
                        filtrarTabla(newValue);
                    }
                }
            });

        // Mostramos todas las notas inicialmente
        filtrarTabla("Todas");
    }

    //Filtra la tabla según la asignatura seleccionada.
    private void filtrarTabla(String asignaturaSeleccionada) {
        if (asignaturaSeleccionada.equals("Todas")) {
            tablaNotasAlum.setItems(FXCollections.observableArrayList(notasAlumno));
        } else {
            List<Nota> filtradas = new ArrayList<Nota>();
            for (int i = 0; i < notasAlumno.size(); i++) {
                Nota n = notasAlumno.get(i);
                if (n.getAsignatura().getNombreAsig().equals(asignaturaSeleccionada)) {
                    filtradas.add(n);
                }
            }
            tablaNotasAlum.setItems(FXCollections.observableArrayList(filtradas));
        }
    }

    //Botón Volver al login
    @FXML
    private void volverAlLogin(javafx.event.ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            Parent root = loader.load();

            Stage stageActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stageActual.setScene(new Scene(root));
            stageActual.setTitle("Login");
            stageActual.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}