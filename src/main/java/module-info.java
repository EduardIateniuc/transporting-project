module org.example.transporting2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.fasterxml.jackson.databind;
    requires json.simple;
    requires javafx.web;
    requires java.desktop;

    // Open the models package to javafx.base for reflection
    opens org.example.transporting2.models to javafx.base;

    // Exporting packages
    exports org.example.transporting2;
    exports org.example.transporting2.controllers;
    exports org.example.transporting2.models;
    exports org.example.transporting2.services;
    exports org.example.transporting2.views;
}
