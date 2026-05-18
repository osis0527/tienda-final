package dao;

import db.ConexionDB;
import modelo.Categoria;
import java.sql.*;

public class CategoriaDAO {

    public void agregar(String nombre, String descripcion) {
        String sql = "INSERT INTO categorias (nombre, descripcion) VALUES (?, ?)";
        Connection conexion = ConexionDB.getConexion();
        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, descripcion);
            ps.executeUpdate();
            System.out.println("✔ Categoria agregada correctamente.");
        } catch (SQLException e) {
            System.out.println("✘ Error: " + e.getMessage());
        } finally {
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void verTodas() {
        String sql = "SELECT * FROM categorias";
        Connection conexion = ConexionDB.getConexion();
        try {
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            System.out.println("\n===== CATEGORIAS =====");
            while (rs.next()) {
                new Categoria(
                        rs.getInt("id_categoria"),
                        rs.getString("nombre"),
                        rs.getString("descripcion")
                ).mostrarInfo();
            }
        } catch (SQLException e) {
            System.out.println("✘ Error: " + e.getMessage());
        } finally {
            ConexionDB.cerrarConexion(conexion);
        }
    }
}