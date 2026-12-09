package com.example.proyecto_pizzeria.controllers.propietario;

import com.example.proyecto_pizzeria.dao.ClienteDAO;
import com.example.proyecto_pizzeria.services.ClienteService;
import com.example.proyecto_pizzeria.services.PedidoService;
import com.example.proyecto_pizzeria.services.PizzaService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.sql.SQLException;

/**
 *  Es el controlador del archivo FXML "Inicio". Aquí va la lógica de la interfaz:
 *  qué pasa cuando pulsas un botón, leer lo que escribe el usuario en un campo de texto,
 *  actualizar etiquetas, etc. Los elementos del FXML se enlazan con anotaciones @FXML.
 */
public class InicioPropietarioController {

    // Labels para mostrar números en el inicio
    @FXML
    private Label lblPizzas;
    @FXML
    private Label lblClientes;
    @FXML
    private Label lblPedidos;

    @FXML
    public void initialize() throws SQLException {
        lblPizzas.setText(String.valueOf(PizzaService.contarPizzas()));
        lblClientes.setText(String.valueOf(ClienteService.contarClientes()));
        lblPedidos.setText(String.valueOf(PedidoService.contarPedidos()));
    }


}
