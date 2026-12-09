package com.example.proyecto_pizzeria.services;


import com.example.proyecto_pizzeria.dao.ClienteDAO;
import com.example.proyecto_pizzeria.dao.PizzaDAO;
import com.example.proyecto_pizzeria.models.Cliente;
import com.example.proyecto_pizzeria.models.Pizza;

import java.sql.SQLException;
import java.util.List;

/**
 * Clase de servicio para la lógica de negocio de los clientes
 * Actúa como intermediario entre las vistas/controladores de la interfaz gráfica
 * y la capa de acceso a datos ({@link ClienteDAO}). Aquí se centralizan las validaciones,
 * la gestión de la sesión del usuario actual y las reglas de negocio antes de tocar la base de datos.
 */
public class ClienteService {




    // LOGIN
    public static Cliente login(String usuario, String password) throws SQLException {
        if (usuario == null || usuario.isBlank() || password == null || password.isBlank()) {
            return null;
        }
        return ClienteDAO.login(usuario, password);
    }


    public static boolean registrarCliente(String nombre, String usuario, String email, String pass) throws SQLException {

        Cliente cliente = new Cliente(nombre.trim(), usuario.trim(), email.trim(), pass.trim());
        return ClienteDAO.registrarCliente(cliente);
    }

    public static List<Cliente> listarClientes() throws SQLException {
        return ClienteDAO.listarClientes();
    }

    public static List<Cliente> listarTOPClientes() throws SQLException {
        return ClienteDAO.listarTOPClientes();
    }

    public static int contarClientes() throws SQLException {
        return ClienteDAO.contarClientes();
    }
}



