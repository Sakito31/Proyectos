package com.example.proyecto_pizzeria.dao;

import com.example.proyecto_pizzeria.models.Pizza;
import com.example.proyecto_pizzeria.utils.ConexionBD;
import com.example.proyecto_pizzeria.utils.Utils;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PizzaDAO {

    // Devuelve todas las pizzas de la tabla
    public static List<Pizza> listarPizzas() throws SQLException {

        String sql = "select * from pizzas order by nombre;";

        Connection con = ConexionBD.abrirConexion();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        List<Pizza> lista = new ArrayList<>();
        while (rs.next()) {
            Pizza p = new Pizza();
            p.setId(rs.getInt("id"));
            p.setNombre(rs.getString("nombre"));
            p.setDescripcion(rs.getString("descripcion"));
            p.setPrecio(rs.getDouble("precio"));
            p.setImagen(rs.getString("imagen"));
            p.setActiva(rs.getBoolean("activa"));
            lista.add(p);
        }

        ps.close();
        return lista;
    }

    public static int contarPizzas() throws SQLException {
       return BaseDAO.contar("SELECT COUNT(*) FROM pizzas");
    }
}