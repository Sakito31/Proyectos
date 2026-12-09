package com.example.proyecto_pizzeria.controllers;

import com.example.proyecto_pizzeria.models.Cliente;
import com.example.proyecto_pizzeria.services.ClienteService;
import com.example.proyecto_pizzeria.utils.Sesion;
import com.example.proyecto_pizzeria.utils.Utils;
import com.example.proyecto_pizzeria.utils.Validaciones;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Objects;

/**
 * Controlador de la pantalla de inicio de sesión ({@code InicioSesion.fxml}).
 * <p>
 * Valida las credenciales escritas por el usuario y, según su tipo, lo lleva
 * al menú del propietario o al menú del cliente. También permite ir a la
 * pantalla de registro.
 */
public class InicioSesionController {

    /** Ruta base de las vistas generales. */
    private static final String RUTA = "/com/example/proyecto_pizzeria/vistas/";
    /** Ruta de las vistas del propietario. */
    private static final String RUTA_PROPIETARIO = "/com/example/proyecto_pizzeria/vistas/propietario/";
    /** Ruta de las vistas del cliente. */
    private static final String RUTA_CLIENTE = "/com/example/proyecto_pizzeria/vistas/cliente/";

    /** Servicio que gestiona el acceso y los datos de los clientes. */
    private final ClienteService clienteService = new ClienteService();


    /** Botón para iniciar sesión. */
    @FXML
    private Button btnEntrar;

    /** Botón para ir a la pantalla de registro. */
    @FXML
    private Button btnRegistrarse;

    /** Campo de texto con el nombre de usuario. */
    @FXML
    private TextField txtUser;

    /** Campo de la contraseña. */
    @FXML
    private PasswordField txtPassword;


    /**
     * Se ejecuta al pulsar el botón {@code btnEntrar}
     * <p>
     * Comprueba que los dos campos ({@code txtUser} y {@code txtPassword}) no estén vacíos
     * y envía las credenciales a {@link ClienteService#login(String, String)} para validar que
     * el usuario existe. Si es correcto, carga una vista según el tipo de usuario:
     * {@code MenuPropietario.fxml} para el propietario o {@code MenuClientes.fxml} para un cliente.
     *
     * @param event evento de acción generado al pulsar el botón {@code btnEntrar}
     * @throws SQLException si falla el acceso a la base de datos al validar el usuario
     * @throws IOException  si falla la carga de la vista del menú
     */
    @FXML
    protected void onLogin(ActionEvent event) throws SQLException, IOException {



        // Recoge las credenciales escritas por el usuario
        String usuario = txtUser.getText().trim();
        String password = txtPassword.getText().trim();

        // Comprueba que no esten vacías, si es así, lanza mensaje de error y marca
        // los TextField en rojo.
        if (usuario.isEmpty() || password.isEmpty()) {
            Utils.mostrarError("Introduce usuario y contraseña.");
            Validaciones.marcarError(txtUser);
            Validaciones.marcarError(txtPassword);
            return;
        }

        // Pide al ClienteService que busque en la base de datos un usuario activo con ese
        // usuario y contraseña. Devuelve el Cliente si existe, o null si no coincide nada
        Cliente cliente = ClienteService.login(usuario, password);

            // Si es null significa que no existe cliente con esas credenciales.
            if (cliente == null) {
                Utils.mostrarError("Usuario o contraseña incorrectos.");
                Validaciones.marcarError(txtUser);
                Validaciones.marcarError(txtPassword);
                return;
            }

            // Según el tipo de usuario, elegimos la ruta de la vista
            String rutaVista;
             if ("Propietario".equalsIgnoreCase(cliente.getTipo())) {
            rutaVista = RUTA_PROPIETARIO + "MenuPropietario.fxml";
             } else {
            rutaVista = RUTA_CLIENTE + "MenuClientes.fxml";

             }
        // Si todo va bien, mostramos una ventana emergente con un mensaje de Log-in correcto
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Log-in");
        alert.setHeaderText(null);
        alert.setContentText("Log-in correcto ¡Bienvenido!");
        alert.showAndWait();
        Sesion.setClienteActual(cliente);

        // y luego cargamos el Menú adecuado
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(rutaVista));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) txtUser.getScene().getWindow();
        stage.setScene(scene);
        stage.sizeToScene();
        stage.centerOnScreen();

    }

    /**
     * Cambia a la pantalla de registro de clientes, sustituyendo la raíz de la
     * escena y ajustando y centrando la ventana.
     */
    @FXML
    private void registrarUsuario() throws IOException {
            Parent registro = FXMLLoader.load(
                    Objects.requireNonNull(getClass().getResource(RUTA + "RegistroClientes.fxml"))
            );
            Scene scene = btnRegistrarse.getScene();
            scene.setRoot(registro);
            Stage stage = (Stage) scene.getWindow();
            stage.sizeToScene();
            stage.centerOnScreen();
    }
}