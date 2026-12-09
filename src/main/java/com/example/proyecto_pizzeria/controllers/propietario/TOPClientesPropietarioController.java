package com.example.proyecto_pizzeria.controllers.propietario;

import com.example.proyecto_pizzeria.models.Cliente;
import com.example.proyecto_pizzeria.services.ClienteService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

/**
 *  Es el controlador del archivo FXML "TOPClientes". Aquí va la lógica de la interfaz:
 *  qué pasa cuando pulsas un botón, leer lo que escribe el usuario en un campo de texto,
 *  actualizar etiquetas, etc. Los elementos del FXML se enlazan con anotaciones @FXML.
 */
public class TOPClientesPropietarioController {


    @FXML
    private TableView<Cliente> tablaClientes;
    @FXML
    private TableColumn<Cliente, String> colCliente;
    @FXML
    private TableColumn<Cliente, Integer> colPedidos;

    // Se ejecuta sola al cargar la pantalla
    @FXML
    public void initialize() {
        colCliente.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPedidos.setCellValueFactory(new PropertyValueFactory<>("totalPedidos"));
        cargarTabla();
    }

    // CAMBIAR IA
    private void cargarTabla() {
        try {
            var lista = ClienteService.listarTOPClientes();
            System.out.println("TOP Clientes leídas de la BD: " + lista.size());
            tablaClientes.setItems(FXCollections.observableArrayList(lista));
        } catch (SQLException e) {
            System.out.println("ERROR al leer clientes: " + e.getMessage());
            e.printStackTrace();
        }
    }

}
