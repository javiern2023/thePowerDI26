package com.example.controller;

import java.io.ByteArrayInputStream;
import java.util.List;

import com.example.dao.AlumnoDAO;
import com.example.dao.AlumnoDAOImpl;
import com.example.dao.AsignaturaDAO;
import com.example.dao.AsignaturaDAOImpl;
import com.example.dao.NotaDAO;
import com.example.dao.NotaDAOImpl;
import com.example.model.Alumno;
import com.example.model.Asignaturas;
import com.example.model.Nota;
import com.example.model.Profesor;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class ProfesorController {

    //ATRIBUTOS
    @FXML
    private ChoiceBox<String> cbAsignatura;
    @FXML
    private ChoiceBox<String> cbAlumno;
    @FXML
    private TextField txNota;
    @FXML
    private TableView<Nota> tablaNotasProf;
    @FXML
    private TableColumn<Nota, String> colAsignatura;
    @FXML
    private TableColumn<Nota, Double> colAlumno;
    @FXML
    private TableColumn<Nota, Double> colNota;
    @FXML
    private Label NombreProf;
    @FXML
    private Label ApellidoProfe;
    @FXML
    private Label correoProfe;
    @FXML
    private ImageView ImgProfesor;
    
    // DAOs
    private AsignaturaDAO asignaturaDAO = new AsignaturaDAOImpl();
    private AlumnoDAO alumnoDAO = new AlumnoDAOImpl();
    private NotaDAO notaDAO = new NotaDAOImpl();

    // Datos del profesor logueado
    private Profesor profesorActual;
    private List<Asignaturas> asignaturasDelProfesor;
    private List<Alumno> alumnosDeAsignatura;

    // MÉTODOS
    @FXML
    public void initialize() {
    
        colAsignatura.setCellValueFactory(new PropertyValueFactory<>("nombreAsignatura"));
        colAlumno.setCellValueFactory(new PropertyValueFactory<>("nombreAlumno"));
        colNota.setCellValueFactory(new PropertyValueFactory<>("nota"));
        
        // El listener se registra UNA SOLA VEZ aquí
        cbAsignatura.getSelectionModel().selectedIndexProperty() .addListener(new ChangeListener<Number>() {
                @Override
                public void changed(ObservableValue<? extends Number> observable,Number oldValue, Number newValue) {
                    if (newValue.intValue() >= 0 && asignaturasDelProfesor != null) {
                        Asignaturas seleccionada = asignaturasDelProfesor.get(newValue.intValue());
                        cargarAlumnos(seleccionada);
                        cargarTabla(seleccionada);
                    }
                }
        });
    }

    
    //Método que se llama desde el login para cargar todo el profesor.
    public void cargarProfesor(Profesor profesor) {
        this.profesorActual = profesor;

        //Labels
        NombreProf.setText(profesor.getNombreProf());
        ApellidoProfe.setText(profesor.getApellidoProf());
        correoProfe.setText(profesor.getCorreoProf());

        //Imagen
        if (profesor.getImagenProf() != null && profesor.getImagenProf().length > 0) {
            ImgProfesor.setImage(new Image(new ByteArrayInputStream(profesor.getImagenProf())));
        } else {
            // Imagen por defecto si no hay foto en la BBDD
            ImgProfesor.setImage(new Image(
                getClass().getResourceAsStream("/imagen/user.png")
            ));
        }

        //ChoiceBox asignaturas
        cargarAsignaturas();
    }


    private void cargarAsignaturas() {
        asignaturasDelProfesor = asignaturaDAO.buscarPorProfesor(profesorActual.getId_profesor());

        ObservableList<String> nombres = FXCollections.observableArrayList();
        for (int i = 0; i < asignaturasDelProfesor.size(); i++) {
            nombres.add(asignaturasDelProfesor.get(i).getNombreAsig());
        }
        cbAsignatura.setItems(nombres);

        // Esto dispara el listener automáticamente y carga tabla y alumnos
        if (!asignaturasDelProfesor.isEmpty()) {
            cbAsignatura.getSelectionModel().selectFirst();
        }
    }

    private void cargarAlumnos(Asignaturas asignatura) {
        alumnosDeAsignatura = alumnoDAO.buscarPorAsignatura(asignatura.getId_asignatura());

        ObservableList<String> nombres = FXCollections.observableArrayList();
        for (int i = 0; i < alumnosDeAsignatura.size(); i++) {
            Alumno a = alumnosDeAsignatura.get(i);
            nombres.add(a.getNombreAlum() + " " + a.getApellidoAlum());
        }
        cbAlumno.setItems(nombres);

        if (!nombres.isEmpty()) {
            cbAlumno.getSelectionModel().selectFirst();
        }
    }

    
    //Carga en la tabla las notas de la asignatura seleccionada.
    
    private void cargarTabla(Asignaturas asignatura) {
        List<Nota> notas = notaDAO.buscarPorAsignatura(asignatura.getId_asignatura());
        tablaNotasProf.setItems(FXCollections.observableArrayList(notas));
    }

    //Botón Guardar Nota
    @FXML
    private void modificarNota() {
        int indexAsig = cbAsignatura.getSelectionModel().getSelectedIndex();
        int indexAlum = cbAlumno.getSelectionModel().getSelectedIndex();

        if (txNota.getText().isEmpty()) {
            mostrarAlerta("Campo vacío", "Introduce una nota.");
            return;
        }

        try {
            double notaValor = Double.parseDouble(txNota.getText());

            if (notaValor < 0 || notaValor > 10) {
                mostrarAlerta("Error", "La nota debe estar entre 0 y 10.");
                return;
            }

            Asignaturas asignatura = asignaturasDelProfesor.get(indexAsig);
            Alumno alumno = alumnosDeAsignatura.get(indexAlum);

            Nota nota = new Nota();
            nota.setNota(notaValor);
            nota.setAsignatura(asignatura);
            nota.setAlumno(alumno);
            notaDAO.guardarNota(nota);

            mostrarAlerta("Guardado", "Nota guardada correctamente.");
            txNota.clear();
            cargarTabla(asignatura);

        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "Introduce un número válido.");
        }
    }

    @FXML
    private void btnVolverLogin(javafx.event.ActionEvent event) {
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
    // Muestro un mensaje emergente informativo
    private void mostrarAlerta(String titulo, String mensaje) {
        javafx.scene.control.Alert alerta = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

}

