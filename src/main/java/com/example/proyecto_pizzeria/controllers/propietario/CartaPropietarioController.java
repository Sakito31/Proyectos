package com.example.proyecto_pizzeria.controllers.propietario;

import com.example.proyecto_pizzeria.models.Pizza;
import com.example.proyecto_pizzeria.services.PizzaService;
import com.example.proyecto_pizzeria.utils.Utils;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

/**
 *  Es el controlador del archivo FXML "Pizzas". Aquí va la lógica de la interfaz:
 *  qué pasa cuando pulsas un botón, leer lo que escribe el usuario en un campo de texto,
 *  actualizar etiquetas, etc. Los elementos del FXML se enlazan con anotaciones @FXML.
 */
public class CartaPropietarioController {

    @FXML
    private TableView<Pizza> tablaPizzas;
    @FXML
    private TableColumn<Pizza, String> colNombre;
    @FXML
    private TableColumn<Pizza, Double> colPrecio;
    @FXML
    private TableColumn<Pizza, String> colDescripcion;
    @FXML
    private TableColumn<Pizza, Void> colAcciones;

    // Se ejecuta sola al cargar la pantalla
    @FXML
    public void initialize() {
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));

        cargarTabla();
    }

    private void cargarTabla() {
        try {
            var lista = PizzaService.listarPizzas();
            System.out.println("Pizzas leídas de la BD: " + lista.size());
            tablaPizzas.setItems(FXCollections.observableArrayList(lista));
        } catch (SQLException e) {
            System.out.println("ERROR al leer pizzas: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void crearPizza(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(Utils.RUTA + "propietario/AñadirPizzaPropietario.fxml"));
            Parent root = loader.load();

            Stage ventana = new Stage();
            ventana.setTitle("Nueva pizza");
            ventana.initModality(Modality.APPLICATION_MODAL);
            ventana.initOwner(((Node) actionEvent.getSource()).getScene().getWindow());
            ventana.setResizable(false);
            ventana.setScene(new Scene(root));
            ventana.showAndWait();

            // Al cerrar la ventana, se recarga la tabla con la pizza nueva
            cargarTabla();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
