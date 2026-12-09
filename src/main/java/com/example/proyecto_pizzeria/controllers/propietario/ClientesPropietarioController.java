package com.example.proyecto_pizzeria.controllers.propietario;

import com.example.proyecto_pizzeria.models.Cliente;
import com.example.proyecto_pizzeria.models.Pizza;
import com.example.proyecto_pizzeria.services.ClienteService;
import com.example.proyecto_pizzeria.services.PizzaService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

/**
 *  Es el controlador del archivo FXML "Clientes". Aquí va la lógica de la interfaz:
 *  qué pasa cuando pulsas un botón, leer lo que escribe el usuario en un campo de texto,
 *  actualizar etiquetas, etc. Los elementos del FXML se enlazan con anotaciones @FXML.
 */
public class ClientesPropietarioController {

    @FXML
    private TableView<Cliente> tablaClientes;
    @FXML
    private TableColumn<Cliente, String> colNombre;
    @FXML
    private TableColumn<Cliente, String> colUsuario;
    @FXML
    private TableColumn<Cliente, String> colCorreo;



    // Se ejecuta sola al cargar la pantalla
    @FXML
    public void initialize() {
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colUsuario.setCellValueFactory(new PropertyValueFactory<>("usuario"));
        colCorreo.setCellValueFactory(new PropertyValueFactory<>("email"));

        cargarTabla();
    }


    // CAMBIAR IA
    private void cargarTabla() {
        try {
            var lista = ClienteService.listarTOPClientes();
            System.out.println("Pizzas leídas de la BD: " + lista.size());
            tablaClientes.setItems(FXCollections.observableArrayList(lista));
        } catch (SQLException e) {
            System.out.println("ERROR al leer clientes: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
