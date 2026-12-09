package com.example.proyecto_pizzeria.services;

import com.example.proyecto_pizzeria.dao.ClienteDAO;
import com.example.proyecto_pizzeria.dao.PizzaDAO;
import com.example.proyecto_pizzeria.models.Cliente;
import com.example.proyecto_pizzeria.models.Pizza;

import java.sql.SQLException;
import java.util.List;

public class PizzaService {

    public static List<Pizza> listarPizzas() throws SQLException {
        return PizzaDAO.listarPizzas();
    }

    public static int contarPizzas() throws SQLException {
        return PizzaDAO.contarPizzas();
    }

    public static boolean añadirPizza(String nombre, double precio, String descripcion, String imagen) throws SQLException {

        Pizza nuevapizza = new Pizza(nombre.trim(), precio, descripcion.trim(), imagen.trim());
        return PizzaDAO.añadirPizza(nuevapizza);
    }
}