package com.example.proyecto_pizzeria.utils;

import javafx.scene.control.TextField;

public class Validaciones {

    /**
     * Método auxiliar para poner el foco y colo rojo en el TextField que ha fallado la validación.
     *
     * @param campo TextField de la interfaz donde ha fallado la validación
     */
    public static void marcarError(TextField campo) {
        campo.requestFocus(); // Pone el foco en el TextField que ha fallado
        campo.setStyle("-fx-background-color: #ffcccc; -fx-border-color: red;"); // Pone un colo rojo en el TextField que ha fallado
    }
}
