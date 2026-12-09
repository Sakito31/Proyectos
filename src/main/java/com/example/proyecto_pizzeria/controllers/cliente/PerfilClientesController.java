package com.example.proyecto_pizzeria.controllers.cliente;

import com.example.proyecto_pizzeria.services.ClienteService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Objects;


/**
 * Controlador de la vista de perfil del cliente ({@code PerfilClientes.fxml}).
 * <p>
 * Permite al cliente consultar y modificar sus datos (nombre, usuario, email
 * y contraseña) y volver al menú principal.
 */
public class PerfilClientesController {


    private static final String RUTA = "/com/example/proyecto_pizzeria/vistas/cliente/";


    // Botones
    @FXML
    private Button btnVolver;
    @FXML
    private Button btnGuardar;

    //  TextFields
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtUsuario;
    @FXML
    private TextField txtEmail;

    // PasswordFields
    @FXML
    private PasswordField txtPassword;
    @FXML
    private PasswordField txtConfirmarPassword;

    @FXML
    protected void onEscribir(ActionEvent event) throws SQLException, IOException {

        // Recoge las credenciales escritas por el usuario en el registro
        String nombre = txtNombre.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String email = txtEmail.getText().trim();
        String pass = txtPassword.getText().trim();
        String repass = txtConfirmarPassword.getText().trim();


        // Campos vacíos
        if (nombre.isEmpty() || usuario.isEmpty() || email.isEmpty() || pass.isEmpty()) {
            System.out.println("Rellena todos los campos");
            return;
        }




    }

    @FXML
    private void irMenu() {
        try {
            Parent registro = FXMLLoader.load(
                    Objects.requireNonNull(getClass().getResource(RUTA + "MenuClientes.fxml"))
            );
            Scene scene = btnVolver.getScene();
            scene.setRoot(registro);
            Stage stage = (Stage) scene.getWindow();
            stage.sizeToScene();
            stage.centerOnScreen();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
