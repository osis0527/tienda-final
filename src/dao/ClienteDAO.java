package dao;

import db.ConexionDB;
import modelo.Cliente;
import java.sql.*;

public class ClienteDAO {

    public void agregar(String nombre, String apellido, String email, String telefono) {
        String sql = "INSERT INTO clientes (nombre, apellido, email, telefono) VALUES (?, ?, ?, ?)";
        Connection conexion = ConexionDB.getConexion();
        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setString(3, email);
            ps.setString(4, telefono);
            ps.executeUpdate();
            System.out.println("✔ Cliente agregado correctamente.");
        } catch (SQLException e) {
            System.out.println("✘ Error: " + e.getMessage());
        } finally {
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void verTodos() {
        String sql = "SELECT * FROM clientes";
        Connection conexion = ConexionDB.getConexion();
        try {
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            System.out.println("\n===== CLIENTES =====");
            while (rs.next()) {
                new Cliente(
                        rs.getInt("id_cliente"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("email"),
                        rs.getString("telefono")
                ).mostrarInfo();
            }
        } catch (SQLException e) {
            System.out.println("✘ Error: " + e.getMessage());
        } finally {
            ConexionDB.cerrarConexion(conexion);
        }
    }
}