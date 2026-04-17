package com.example.vista;

import com.example.controller.LoginController;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class loginView extends Application{

    public void start (Stage stageLogin) throws Exception {
        FXMLLoader loaderFXML = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
        Scene scene = new Scene(loaderFXML.load());

        LoginController controller = loaderFXML.getController();

        stageLogin.setTitle("Ventana Logeo");
        stageLogin.setResizable(false);
        stageLogin.setScene(scene);
        stageLogin.sizeToScene();
        stageLogin.getIcons().add(new Image(getClass().getResourceAsStream("/imagen/logoventana.jpg")));
    
        stageLogin.show();
    }
}

