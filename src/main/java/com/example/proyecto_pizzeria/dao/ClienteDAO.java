package com.example.proyecto_pizzeria.dao;



import com.example.proyecto_pizzeria.models.Cliente;
import com.example.proyecto_pizzeria.models.Pizza;
import com.example.proyecto_pizzeria.utils.ConexionBD;
import com.example.proyecto_pizzeria.utils.Utils;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase de acceso a datos (DAO) para la entidad {@link Cliente}.
 * <p>
 * Se encarga de gestionar todas las operaciones de persistencia (CRUD) frente a la base de datos
 * orientada a objetos, utilizando la clase {@link com.example.proyecto_pizzeria.utils.ConexionBD} para abrir y cerrar las conexiones.
 *<p>
 * CRUD:
 *  <ul>
 *   <li>CREATE
 *   <li>READ
 *   <li>UPDATE
 *   <li>DELETE
 * </ul>
 *
 */
public class ClienteDAO {




    // LOGIN: busca un usuario activo con ese usuario y contraseña
    public static Cliente login(String usuario, String password) throws SQLException {

        String sql = "select * from usuarios where usuario = ? and password = ? and activo = true;";

        Connection con = ConexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, usuario);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

                Cliente cliente = new Cliente();
                if (rs.next()) {
                    cliente.setId(rs.getInt("id"));
                    cliente.setNombre(rs.getString("nombre"));
                    cliente.setUsuario(rs.getString("usuario"));
                    cliente.setEmail(rs.getString("email"));
                    cliente.setPassword(rs.getString("password"));
                    cliente.setTipo(rs.getString("tipo"));
                    cliente.setActivo(rs.getBoolean("activo"));
                    return cliente;
                }

        return null; // credenciales incorrectas o usuario dado de baja
    }

    public static boolean registrarCliente(Cliente cliente) throws SQLException {

        // tipo y activo van fijos en la propia sentencia: siempre cliente y activo
        String sql = "insert into usuarios(nombre, usuario, email, password, tipo, activo) "
                + "values (?, ?, ?, ?, 'cliente', true);";

        Connection con = ConexionBD.abrirConexion();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, cliente.getNombre());
        ps.setString(2, cliente.getUsuario());
        ps.setString(3, cliente.getEmail());
        ps.setString(4, cliente.getPassword());

        int filas = ps.executeUpdate();

        ps.close();

        return filas > 0;

    }

    // Devuelve todas las pizzas de la tabla
    public static List<Cliente> listarClientes() throws SQLException {

        String sql = "select * from usuarios where tipo = 'cliente';";

        Connection con = ConexionBD.abrirConexion();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        List<Cliente> lista = new ArrayList<>();
        while (rs.next()) {
            Cliente c = new Cliente();
            c.setNombre(rs.getString("nombre"));
            c.setUsuario(rs.getString("usuario"));
            c.setEmail(rs.getString("email"));
            lista.add(c);
        }
        ps.close();
        return lista;
    }

        // Devuelve todas las pizzas de la tabla
        public static List<Cliente> listarTOPClientes() throws SQLException {

            String sql = "SELECT u.id, u.nombre, u.usuario, u.email, COUNT(p.id) AS total_pedidos " +
                    "FROM usuarios u " +
                    "JOIN pedidos p ON p.id_usuario = u.id " +
                    "WHERE u.tipo = 'cliente' " +
                    "GROUP BY u.id, u.nombre, u.usuario, u.email " +
                    "ORDER BY total_pedidos DESC;";

            Connection con = ConexionBD.abrirConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            List<Cliente> lista = new ArrayList<>();
            while (rs.next()) {
                Cliente c = new Cliente();
                c.setNombre(rs.getString("nombre"));
                c.setUsuario(rs.getString("usuario"));
                c.setEmail(rs.getString("email"));
                c.setTotalPedidos(rs.getInt("total_pedidos"));
                lista.add(c);
            }
            ps.close();
            return lista;
        }

    public static int contarClientes() throws SQLException {
       return BaseDAO.contar("SELECT COUNT(*) FROM usuarios WHERE tipo = 'cliente'");
    }
}
