package com.ejemplo.proyectoclase.vista;

import com.ejemplo.proyectoclase.controller.AlumnoController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class alumnoView {
    // Declaro el controller como atributo de la clase
    private AlumnoController controller;

    public void start(Stage stageAlumno) throws Exception {
        if (stageAlumno == null) {
            stageAlumno = new Stage();
        }
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/alumno.fxml"));
        Scene scene = new Scene(loader.load());

        controller = loader.getController();

        stageAlumno.setTitle("Ventana Alumno");
        stageAlumno.setResizable(false);
        stageAlumno.setScene(scene);
        stageAlumno.centerOnScreen(); //Centrar en la pantalla
        stageAlumno.getIcons().add(new Image(getClass().getResourceAsStream("/imagenes/logo.png")));

        stageAlumno.show();
    }

    public AlumnoController getController() {
        return controller;
    }
}

