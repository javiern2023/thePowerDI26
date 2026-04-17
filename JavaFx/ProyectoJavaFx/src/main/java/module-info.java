module com.example {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.xml.crypto;
    requires java.base;
    requires lombok;
    requires jakarta.persistence;
    requires javafx.graphics;
    requires javafx.base;
    requires org.hibernate.orm.core;

    opens com.example.controller to javafx.fxml;
    opens com.example.model to org.hibernate.orm.core, jakarta.persistence;
    opens com.example.dao to org.hibernate.orm.core;

    // Exporto todos los paquetes
    exports com.example.vista;
    exports com.example.controller;
    exports com.example.dao;
    exports com.example.model;
    exports com.example.main;
}



