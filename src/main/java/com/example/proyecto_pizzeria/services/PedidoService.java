package com.example.proyecto_pizzeria.services;

import com.example.proyecto_pizzeria.dao.PedidoDAO;
import com.example.proyecto_pizzeria.dao.PizzaDAO;
import com.example.proyecto_pizzeria.models.Pedido;
import com.example.proyecto_pizzeria.models.Pizza;

import java.sql.SQLException;
import java.util.List;

public class PedidoService {

    public static List<Pedido> listarPedidos() throws SQLException {
        return PedidoDAO.listarPedidos();
    }

    public static List<Pedido> listarPedidosCliente() throws SQLException {
        return PedidoDAO.listarPedidosCliente();
    }

    public static int contarPedidos() throws SQLException {
        return PedidoDAO.contarPedidos();
    }


}
