package com.example.proyecto_pizzeria.dao;

import com.example.proyecto_pizzeria.models.Pedido;
import com.example.proyecto_pizzeria.models.Pizza;
import com.example.proyecto_pizzeria.utils.ConexionBD;
import com.example.proyecto_pizzeria.utils.Sesion;
import com.example.proyecto_pizzeria.utils.Utils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

    public static int contarPedidos() throws SQLException {
        return BaseDAO.contar("SELECT COUNT(*) FROM pedidos");
    }

    // Devuelve todas las pizzas de la tabla
    public static List<Pedido> listarPedidos() throws SQLException {

        String sql = "SELECT p.id, u.nombre AS cliente, z.nombre AS pizza, p.fecha, " +
                "p.cantidad, p.precio, p.importe, p.estado " +
                "FROM pedidos p " +
                "JOIN usuarios u ON u.id = p.id_usuario " +
                "JOIN pizzas z ON z.id = p.id_pizza " +
                "ORDER BY p.fecha DESC, p.id DESC;";

        Connection con = ConexionBD.abrirConexion();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        List<Pedido> lista = new ArrayList<>();
        while (rs.next()) {
            Pedido p = new Pedido();
            p.setId(rs.getInt("id"));
            p.setCliente(rs.getString("cliente"));
            p.setPizza(rs.getString("pizza"));
            p.setFecha(rs.getString("fecha"));
            p.setCantidad(rs.getInt("cantidad"));
            p.setPrecio(rs.getDouble("precio"));
            p.setImporte(rs.getInt("importe"));
            p.setEstado(rs.getString("estado"));

            lista.add(p);
        }

        ps.close();
        return lista;
    }

    // Devuelve todas las pizzas de la tabla
    public static List<Pedido> listarPedidosCliente() throws SQLException {

        String sql = "SELECT p.id, u.nombre AS cliente, z.nombre AS pizza, p.fecha, " +
                "p.cantidad, p.precio, p.importe, p.estado " +
                "FROM pedidos p " +
                "JOIN usuarios u ON u.id = p.id_usuario " +
                "JOIN pizzas z ON z.id = p.id_pizza " +
                "WHERE p.id_usuario = ? " +
                "ORDER BY p.fecha DESC, p.id DESC";

        Connection con = ConexionBD.abrirConexion();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, Sesion.getClienteActual().getId());
        ResultSet rs = ps.executeQuery();

        List<Pedido> lista = new ArrayList<>();
        while (rs.next()) {
            Pedido p = new Pedido();
            p.setId(rs.getInt("id"));
            p.setCliente(rs.getString("cliente"));
            p.setPizza(rs.getString("pizza"));
            p.setFecha(rs.getString("fecha"));
            p.setCantidad(rs.getInt("cantidad"));
            p.setPrecio(rs.getDouble("precio"));
            p.setImporte(rs.getInt("importe"));
            p.setEstado(rs.getString("estado"));

            lista.add(p);
        }

        ps.close();
        return lista;
    }
}
