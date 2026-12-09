package com.example.proyecto_pizzeria.controllers.cliente;


import com.example.proyecto_pizzeria.models.Pedido;
import com.example.proyecto_pizzeria.services.PedidoService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

/**
 * Controlador de la vista {@code PedidosClientes.fxml}, una vista donde ver
 * todos los pedidos del cliente loggeado en un TableView.
 * <p>
 * Todavía no tiene lógica
 */
public class PedidosClientesController {

    @FXML
    private TableView<Pedido> tablaPedidos;
    @FXML
    private TableColumn<Pedido, String> colFecha;
    @FXML
    private TableColumn<Pedido, String> colPizzas;
    @FXML
    private TableColumn<Pedido, String> colPrecio;
    @FXML
    private TableColumn<Pedido, String> colEstado;


    // Se ejecuta sola al cargar la pantalla
    @FXML
    public void initialize() {
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        colPizzas.setCellValueFactory(new PropertyValueFactory<>("pizza"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));


        cargarTabla();
    }

    // CAMBIAR IA
    private void cargarTabla() {
        try {
            var lista = PedidoService.listarPedidosCliente();
            System.out.println("Pizzas leídas de la BD: " + lista.size());
            tablaPedidos.setItems(FXCollections.observableArrayList(lista));
        } catch (SQLException e) {
            System.out.println("ERROR al leer clientes: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
