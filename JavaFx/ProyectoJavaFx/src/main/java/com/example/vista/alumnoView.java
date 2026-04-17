package com.example.vista;

import com.example.controller.AlumnoController;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class alumnoView {
    // Declaro el controller como atributo de la clase
    private AlumnoController controller;

    public void start(Stage stageAlumno) throws Exception {
        FXMLLoader loaderFXML = new FXMLLoader(getClass().getResource("/fxml/alumno.fxml"));
        Scene scene = new Scene(loaderFXML.load());

        // Lo casteo a AlumnoController para que sepa que tipo es
        controller = (AlumnoController) loaderFXML.getController();

        stageAlumno.setTitle("Ventana Alumno");
        stageAlumno.setResizable(false);
        stageAlumno.setScene(scene);
        stageAlumno.sizeToScene();
        stageAlumno.getIcons().add(new Image(getClass().getResourceAsStream("/imagen/logoventana.jpg")));
        stageAlumno.show();
    }

    // Devuelvo el tipo correcto AlumnoController no Object
    public AlumnoController getController() {
        return controller;
    }
}

