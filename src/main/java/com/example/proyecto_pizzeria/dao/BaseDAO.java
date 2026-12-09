package com.example.proyecto_pizzeria.dao;

import com.example.proyecto_pizzeria.utils.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BaseDAO {

    public static int contar(String sql) throws SQLException {

             Connection con = ConexionBD.abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                return rs.getInt(1);
            }
            ps.close();
            return 0;
        }
    }
