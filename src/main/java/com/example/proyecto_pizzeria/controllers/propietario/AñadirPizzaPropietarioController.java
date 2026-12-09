package com.example.proyecto_pizzeria.controllers.propietario;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;



public class AñadirPizzaPropietarioController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtDescripcion;
    @FXML private TextField txtImagen;

    @FXML
    private void cancelar() {
        cerrar();
    }

    @FXML
    private void guardar(ActionEvent event) {

        // Recoge las credenciales escritas por el usuario
        String nombre = txtNombre.getText().trim();
        String precio = txtPrecio.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        String imagen = txtImagen.getText().trim();


        cerrar();
    }

    private void cerrar() {
        ((Stage) txtNombre.getScene().getWindow()).close();
    }
}
