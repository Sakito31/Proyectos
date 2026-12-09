package com.example.proyecto_pizzeria.controllers.propietario;

import com.example.proyecto_pizzeria.services.ClienteService;
import com.example.proyecto_pizzeria.services.PizzaService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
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
    private void guardar(ActionEvent event) throws SQLException {

        // Recoge las credenciales escritas por el usuario
        String nombre = txtNombre.getText().trim();
        double precio = Double.parseDouble(txtPrecio.getText());
        String descripcion = txtDescripcion.getText().trim();
        String imagen = txtImagen.getText().trim();


        // Si ClienteService.registrarCliente devuelve true, es que el registro ha sido un éxito
        // muestra una ventana de confirmación y cambia la vista a InicioSesion
        if(PizzaService.añadirPizza(nombre,precio,descripcion,imagen)){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Pizza");
            alert.setHeaderText(null);
            alert.setContentText("Pizza añadida correctamente.");
            alert.showAndWait();
            cerrar();
        }

    }

    private void cerrar() {
        ((Stage) txtNombre.getScene().getWindow()).close();
    }
}
