package com.example.proyecto_pizzeria.dao;

import com.example.proyecto_pizzeria.models.Cliente;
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

    public static boolean añadirPizza(Pizza nuevapizza) throws SQLException {
        // tipo y activo van fijos en la propia sentencia: siempre cliente y activo
        String sql = "insert into pizzas(nombre, precio, descripcion, imagen, activa) "
                + "values (?, ?, ?, ?,true);";

        Connection con = ConexionBD.abrirConexion();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, nuevapizza.getNombre());
        ps.setDouble(2, nuevapizza.getPrecio());
        ps.setString(3, nuevapizza.getDescripcion());
        ps.setString(4, nuevapizza.getImagen());

        int filas = ps.executeUpdate();

        ps.close();

        return filas > 0;
    }

}