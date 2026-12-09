package com.example.proyecto_pizzeria.controllers.propietario;

import com.example.proyecto_pizzeria.models.Cliente;
import com.example.proyecto_pizzeria.models.Pedido;
import com.example.proyecto_pizzeria.services.ClienteService;
import com.example.proyecto_pizzeria.services.PedidoService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

/**
 *  Es el controlador del archivo FXML "Pedidos". Aquí va la lógica de la interfaz:
 *  qué pasa cuando pulsas un botón, leer lo que escribe el usuario en un campo de texto,
 *  actualizar etiquetas, etc. Los elementos del FXML se enlazan con anotaciones @FXML.
 */
public class PedidosPropietarioController {

    @FXML
    private TableView<Pedido> tablaPedidos;
    @FXML
    private TableColumn<Pedido, String> colCliente;
    @FXML
    private TableColumn<Pedido, String> colFecha;
    @FXML
    private TableColumn<Pedido, String> colPizzas;
    @FXML
    private TableColumn<Pedido, String> colEstado;


    // Se ejecuta sola al cargar la pantalla
    @FXML
    public void initialize() {
        colCliente.setCellValueFactory(new PropertyValueFactory<>("Cliente"));
        colFecha.setCellValueFactory(new PropertyValueFactory<>("Fecha"));
        colPizzas.setCellValueFactory(new PropertyValueFactory<>("pizza"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("Estado"));


        cargarTabla();
    }
    // CAMBIAR IA
    private void cargarTabla() {
        try {
            var lista = PedidoService.listarPedidos();
            System.out.println("Pizzas leídas de la BD: " + lista.size());
            tablaPedidos.setItems(FXCollections.observableArrayList(lista));
        } catch (SQLException e) {
            System.out.println("ERROR al leer clientes: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
