package com.example.proyecto_pizzeria.controllers;

import com.example.proyecto_pizzeria.services.ClienteService;
import com.example.proyecto_pizzeria.utils.Utils;
import com.example.proyecto_pizzeria.utils.Validaciones;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Objects;

/**
 * Controlador de la pantalla de registro de nuevos clientes ({@code RegistroClientes.fxml}).
 * <p>
 * Valida los datos del formulario, registra al cliente mediante
 * {@link ClienteService} y, si todo va bien, vuelve a la pantalla de inicio de sesión.
 */
public class RegistroClientesController {

    /** Ruta base de las vistas generales. */
    private static final String RUTA = "/com/example/proyecto_pizzeria/vistas/";

    /** Botón para volver a la pantalla de inicio de sesión. */
    @FXML
    private Button btnVolver;

    /** Botón para enviar el formulario de registro. */
    @FXML
    private Button btnRegistrarse;

    /** Campo de texto con el nombre completo. */
    @FXML
    private TextField txtNombre;
    /** Campo de texto con el nombre de usuario. */
    @FXML
    private TextField txtUsuario;
    /** Campo de texto con el correo electrónico. */
    @FXML
    private TextField txtEmail;

    /** Campo de la contraseña. */
    @FXML
    private PasswordField txtPassword;
    /** Campo para repetir la contraseña. */
    @FXML
    private PasswordField txtConfirmarPassword;


    /**
     * Se ejecuta al pulsar el botón de registrarse.
     * <p>
     * Recoge los datos del formulario y comprueba que no haya campos vacíos y que
     * las dos contraseñas coincidan; en caso contrario muestra un error y marca los
     * campos afectados. Si todo es correcto, delega el registro en el service
     * ({@code ClienteService}), que aplica las validaciones de negocio y se apoya
     * en el DAO ({@code ClienteDAO}) para insertar al cliente en la base de datos.
     * Una vez registrado, vuelve a la pantalla de inicio de sesión.
     *
     * @param event evento de acción generado al pulsar el botón
     * @throws SQLException si falla el acceso a la base de datos a través del DAO al registrar
     * @throws IOException  si falla la carga de la pantalla de inicio de sesión
     */
    @FXML
    protected void onEscribir(ActionEvent event) throws SQLException, IOException {

        // Recoge las credenciales escritas por el usuario en el registro
        String nombre = txtNombre.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String email = txtEmail.getText().trim();
        String pass = txtPassword.getText().trim();
        String repass = txtConfirmarPassword.getText().trim();



        // Valida si los campos están vacíos, muestra una pantalla emergente de error y resalta
        // los campos erróneos de rojo
        if (nombre.isEmpty() || usuario.isEmpty() || email.isEmpty() || pass.isEmpty()) {
            Utils.mostrarError("Rellena todos los campos");
            Validaciones.marcarError(txtNombre);
            Validaciones.marcarError(txtUsuario);
            Validaciones.marcarError(txtEmail);
            Validaciones.marcarError(txtPassword);
            Validaciones.marcarError(txtConfirmarPassword);
            return;
        }

        // Si las dos contraseñas no coinciden, salta una ventana de error y se resaltan ambos campos
        // de rojo
        if (!pass.equals(repass)) {
            Utils.mostrarError("Las contraseñas deben coincidir");
            Validaciones.marcarError(txtPassword);
            Validaciones.marcarError(txtConfirmarPassword);
            return;
        }

        // Si ClienteService.registrarCliente devuelve true, es que el registro ha sido un éxito
        // muestra una ventana de confirmación y cambia la vista a InicioSesion
        if(ClienteService.registrarCliente(nombre,usuario,email,pass)){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Registro");
            alert.setHeaderText(null);
            alert.setContentText("Registro correcto ¡Bienvenido!");
            alert.showAndWait();
            irInicio();
        }

    }

    /**
     * Vuelve a la pantalla de inicio de sesión, sustituyendo la raíz de la
     * escena y ajustando y centrando la ventana.
     *
     * @throws IOException si falla la carga de {@code InicioSesion.fxml}
     */
    @FXML
    private void irInicio() throws IOException {
            Parent registro = FXMLLoader.load(
                    Objects.requireNonNull(getClass().getResource(RUTA + "InicioSesion.fxml"))
            );
            Scene scene = btnVolver.getScene();
            scene.setRoot(registro);
            Stage stage = (Stage) scene.getWindow();
            stage.sizeToScene();
            stage.centerOnScreen();
    }
}
