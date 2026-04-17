package com.ejemplo.proyectoclase.vista;


import com.ejemplo.proyectoclase.controller.LoginController;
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
        stageLogin.setResizable(false); //No se puede modificar de tamaño
        stageLogin.setScene(scene); //Stage ventana, scene contenido de la ventana.
        stageLogin.sizeToScene(); //Ajunta el stage al scene, es decir ajusta la ventana al contenido.
        stageLogin.centerOnScreen(); //Centrar en la pantalla
        stageLogin.getIcons().add(new Image(getClass().getResourceAsStream("/imagenes/logo.png")));
    
        stageLogin.show();
    }
}

