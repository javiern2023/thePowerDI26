module com.ejemplo.proyectoclase {

    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    // Exportar paquetes que arrancan la app
    exports com.ejemplo.proyectoclase.vista;
    exports com.ejemplo.proyectoclase.main;

    // Controladores FXML → reflexión
    opens com.ejemplo.proyectoclase.controller to javafx.fxml;

    // NECESARIO para TableView + PropertyValueFactory
    opens com.ejemplo.proyectoclase.model to javafx.base;
}