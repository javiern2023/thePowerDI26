package com.example.vista;

import com.example.controller.ProfesorController;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class profesorView {

    private ProfesorController controller;

    public void start(Stage stageProfesor) throws Exception {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/profesor.fxml"));

        Scene scene = new Scene(loader.load());

        controller = loader.getController();

        stageProfesor.setTitle("Ventana Profesor");
        stageProfesor.setResizable(false);
        stageProfesor.setScene(scene);
        stageProfesor.getIcons().add(
                new Image(getClass().getResourceAsStream("/imagen/logoventana.jpg")));

        stageProfesor.show();
    }

    public ProfesorController getController() {
        return controller;
    }
}

