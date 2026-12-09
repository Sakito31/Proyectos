package com.example.proyecto_pizzeria;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

/**
 * Esta clase de JavaFX  actúa como el
 * punto de entrada visual del programa. Su responsabilidad principal es iniciar
 * el entorno gráfico, cargar la primera vista de la interfaz (el inicio de sesión)
 * y configurar la ventana principal.
 */
public class Application extends javafx.application.Application {


    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("vistas/InicioSesion.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Bella Pizza");
        stage.getIcons().add(new Image(
                Objects.requireNonNull(getClass().getResourceAsStream("/com/example/proyecto_pizzeria/images/icono.png"))));
        stage.setScene(scene);
        stage.show();
    }
}
