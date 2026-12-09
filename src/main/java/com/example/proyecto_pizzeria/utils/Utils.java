package com.example.proyecto_pizzeria.utils;

import com.example.proyecto_pizzeria.models.Cliente;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Objects;


public class Utils {

    public static final String RUTA = "/com/example/proyecto_pizzeria/vistas/";
    public static final String RUTA_CLIENTE = "/com/example/proyecto_pizzeria/vistas/cliente/";

    public static void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Inicio de sesión");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }


}

