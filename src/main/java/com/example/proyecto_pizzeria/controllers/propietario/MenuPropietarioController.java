package com.example.proyecto_pizzeria.controllers.propietario;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Collections;
import java.util.Objects;

/**
 * Controlador del menú principal del propietario ({@code MenuPropietario.fxml}).
 * <p>
 * Funciona como contenedor: mantiene la barra superior y el menú lateral (drawer)
 * y carga dentro de {@link #contentArea} la vista elegida (Inicio, Carta, Clientes,
 * Top clientes o Pedidos). También gestiona el cierre de sesión.
 */
public class MenuPropietarioController {

    private static final String RUTA = "/com/example/proyecto_pizzeria/vistas/propietario/";
    private static final String RUTA_BASE = "/com/example/proyecto_pizzeria/vistas/";
    @FXML
    private StackPane contentArea;

    @FXML
    private Button btnInicio;

    @FXML
    private Button btnCarta;

    @FXML
    private Button btnClientes;

    @FXML
    private Button btnTopClientes;

    @FXML
    private Button btnPedidos;

    @FXML
    private Button btnSalir;
    @FXML
    private VBox drawer;

    @FXML
    public void initialize() {

        // Empieza cerrado
        drawer.setVisible(false);
        irInicio();
    }

    @FXML
    public void irInicio() {
        cargarVista("InicioPropietario.fxml");
    }

    @FXML
    public void irCarta() {
        cargarVista("CartaPropietario.fxml");
    }

    @FXML
    public void irClientes() {
        cargarVista("ClientesPropietario.fxml");
    }

    @FXML
    public void irTopClientes() {
        cargarVista("TOPClientesPropietario.fxml");
    }

    @FXML
    public void irPedidos() {
        cargarVista("PedidosPropietario.fxml");
    }



    // REVISAR IA
    private void cargarVista(String fxml) {
        try {
            contentArea.getChildren().setAll(Collections.singleton(FXMLLoader.load(Objects.requireNonNull(getClass().getResource(RUTA + fxml)))));
        } catch (IOException e) {
            e.printStackTrace();
        }
        drawer.setVisible(false);
    }

    @FXML
    private void cerrarSesion() {
        try {
            Parent login = FXMLLoader.load(Objects.requireNonNull(getClass().getResource(RUTA_BASE + "InicioSesion.fxml")));
            Scene scene = contentArea.getScene();
            scene.setRoot(login);                 // reemplaza TODO el menú por el login
            Stage stage = (Stage) scene.getWindow();
            stage.sizeToScene();                  // la ventana se ajusta al tamaño del login
            stage.centerOnScreen();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void mostrarDrawer() {

        boolean mostrar = !drawer.isVisible();

        drawer.setVisible(mostrar);

    }

    //Propiedad: onMouseClicked en el StackPane principal
    public void cerrarDrawer(MouseEvent mouseEvent) {

        if (drawer.isVisible()) {

            drawer.setVisible(false);
        }
    }
}