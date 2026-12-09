package com.example.proyecto_pizzeria.controllers.cliente;


import com.example.proyecto_pizzeria.utils.Utils;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;

import java.io.IOException;
import java.util.Collections;
import java.util.Objects;

/**
 * Controlador de la vista {@code InicioCientes.fxml}, un pequeño menú donde
 * poder clickar en ciertos botone de acceso rápido a las vistas mas importantes.
 * <p>
 * Todavía no tiene lógica: aquí iran unos botones que nos cargarán unas vistas
 * diferentes en el menú
 */
public class InicioClientesController {




    /**
     * Carga una vista del cliente en el área de contenido de la ventana principal.
     *
     * @param event evento del click, para localizar la escena
     * @param fxml  ruta del FXML a partir de {@code Utils.RUTA}
     */
    private void cargarVista(MouseEvent event, String fxml) {
        try {
            // Busca en la escena el contenedor donde se muestran las vistas
            Pane contentArea = (Pane) ((Node) event.getSource()).getScene().lookup("#contentArea");
            Node vista = FXMLLoader.load(getClass().getResource(Utils.RUTA_CLIENTE + fxml));
            contentArea.getChildren().setAll(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /** Navega a la vista de inicio del cliente. */
    @FXML
    public void irCarta(MouseEvent event) {
        cargarVista(event,"CartaClientes.fxml");
    }

    /** Navega a la vista de inicio del cliente. */
    @FXML
    public void irPedidos(MouseEvent event) {
        cargarVista(event,"PedidosClientes.fxml");
    }

    /** Navega a la vista de inicio del cliente. */
    @FXML
    public void irPerfil(MouseEvent event) {
        cargarVista(event,"PerfilClientes.fxml");
    }
}
