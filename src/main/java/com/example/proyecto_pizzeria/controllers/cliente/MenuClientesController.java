package com.example.proyecto_pizzeria.controllers.cliente;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Collections;
import java.util.Objects;


/**
 * Controlador del menú principal del cliente ({@code MenuClientes.fxml}).
 * <p>
 * Funciona como contenedor: mantiene la barra superior y el menú lateral
 * (drawer) y carga dentro de {@link #contentArea} la vista que el cliente
 * elija (Inicio, Carta, Pedidos o Perfil). También gestiona el cierre de sesión.
 */
public class MenuClientesController {

    // Ruta con las vistas del cliente
    private static final String RUTA = "/com/example/proyecto_pizzeria/vistas/cliente/";
    // Ruta con las vistas generales (cliente/propietario)
    private static final String RUTA_BASE = "/com/example/proyecto_pizzeria/vistas/";


    /** Zona central donde se muestra la vista seleccionada desde el {@link drawer}. */
    @FXML
    private StackPane contentArea;

    /** Menú lateral desplegable **/
    @FXML
    private VBox drawer;


    /**
     * Se ejecuta automáticamente al cargar la pantalla. Deja el menú lateral
     * cerrado y muestra la vista de inicio.
     */
    @FXML
    public void initialize() {

        // Empieza cerrado
        drawer.setVisible(false);
        irInicio();
    }

    /**
     * Carga una vista del cliente dentro de {@link #contentArea} y oculta el menú lateral.
     *
     * @param fxml nombre del archivo FXML dentro de la carpeta {@code vistas/cliente}
     *             (por ejemplo, {@code "CartaClientes.fxml"})
     */
    @FXML
    private void cargarVista(String fxml) {
        try {
            contentArea.getChildren().setAll(Collections.singleton(FXMLLoader.load(Objects.requireNonNull(getClass().getResource(RUTA + fxml)))));
        } catch (IOException e) {
            e.printStackTrace();
        }
        drawer.setVisible(false);
    }

    /**
     * Cierra la sesión: sustituye todo el menú por la pantalla de inicio de sesión
     * y ajusta y centra la ventana al tamaño del login.
     */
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


    /**
     * Muestra u oculta el menú lateral, invirtiendo su estado actual.
     */
    @FXML
    public void mostrarDrawer() {

        boolean mostrar = !drawer.isVisible();

        drawer.setVisible(mostrar);

    }

    /**
     * Cierra el menú lateral si está abierto. Se asocia al evento
     * {@code onMouseClicked} del {@code StackPane} principal.
     *
     * @param mouseEvent evento de clic del ratón
     */
    public void cerrarDrawer(MouseEvent mouseEvent) {

        if (drawer.isVisible()) {

            drawer.setVisible(false);
        }
    }

    /** Navega a la vista de inicio del cliente. */
    @FXML
    public void irInicio() {
        cargarVista("InicioClientes.fxml");
    }

    /** Navega a la carta del cliente. */
    @FXML
    public void irCarta() {
        cargarVista("CartaClientes.fxml");
    }

    /** Navega a la vista de pedidos del cliente. */
    @FXML
    public void irPedidos() {
        cargarVista("PedidosClientes.fxml");
    }

    /** Navega al perfil del cliente. */
    @FXML
    public void irPerfil() {
        cargarVista("PerfilClientes.fxml");
    }
}
