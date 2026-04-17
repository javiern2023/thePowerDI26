package com.ejemplo.proyectoclase.vista;

import com.ejemplo.proyectoclase.controller.ProfesorController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class profesorView {

    private ProfesorController controller;

    public void start(Stage stageProfesor) throws Exception {

        if (stageProfesor == null) {
            stageProfesor = new Stage(); // crea un nuevo Stage si es null
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/profesor.fxml"));
        Scene scene = new Scene(loader.load());

        controller = loader.getController();

        stageProfesor.setTitle("Ventana Profesor");
        stageProfesor.setResizable(false);
        stageProfesor.setScene(scene);
        stageProfesor.centerOnScreen(); //Centrar en la pantalla
        stageProfesor.getIcons().add(new Image(getClass().getResourceAsStream("/imagenes/logo.png")));

        stageProfesor.show();
    }

    public ProfesorController getController() {
        return controller;
    }
}

