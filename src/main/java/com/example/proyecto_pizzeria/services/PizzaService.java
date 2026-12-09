package com.example.proyecto_pizzeria.services;

import com.example.proyecto_pizzeria.dao.PizzaDAO;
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
}