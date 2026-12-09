package com.example.proyecto_pizzeria;



import java.sql.SQLException;


/**
 * Esta clase-puente se encarga de arrancar la verdadera aplicación de JavaFX
 */
public class Launcher {
    public static void main(String[] args) throws SQLException {


        javafx.application.Application.launch(Application.class, args);
    }

}



