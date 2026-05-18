package dao;

import db.ConexionDB;
import modelo.Producto;
import java.sql.*;

public class ProductoDAO {

    public void agregar(String nombre, double precio, int stock, int idCategoria) {
        String sql = "INSERT INTO productos (nombre, precio, stock, id_categoria) VALUES (?, ?, ?, ?)";
        Connection conexion = ConexionDB.getConexion();
        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setDouble(2, precio);
            ps.setInt(3, stock);
            ps.setInt(4, idCategoria);
            ps.executeUpdate();
            System.out.println("✔ Producto agregado correctamente.");
        } catch (SQLException e) {
            System.out.println("✘ Error: " + e.getMessage());
        } finally {
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void verTodos() {
        String sql = "SELECT p.id_producto, p.nombre, p.precio, p.stock, c.nombre AS categoria " +
                "FROM productos p JOIN categorias c ON p.id_categoria = c.id_categoria";
        Connection conexion = ConexionDB.getConexion();
        try {
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            System.out.println("\n===== PRODUCTOS =====");
            while (rs.next()) {
                System.out.println("────────────────────────────");
                System.out.println("ID:        " + rs.getInt("id_producto"));
                System.out.println("Nombre:    " + rs.getString("nombre"));
                System.out.println("Precio:    " + rs.getDouble("precio") + " EUR");
                System.out.println("Stock:     " + rs.getInt("stock"));
                System.out.println("Categoria: " + rs.getString("categoria"));
            }
        } catch (SQLException e) {
            System.out.println("✘ Error: " + e.getMessage());
        } finally {
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void actualizarStock(int idProducto, int nuevoStock) {
        String sql = "UPDATE productos SET stock = ? WHERE id_producto = ?";
        Connection conexion = ConexionDB.getConexion();
        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, nuevoStock);
            ps.setInt(2, idProducto);
            ps.executeUpdate();
            System.out.println("✔ Stock actualizado correctamente.");
        } catch (SQLException e) {
            System.out.println("✘ Error: " + e.getMessage());
        } finally {
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void eliminar(int idProducto) {
        String sql = "DELETE FROM productos WHERE id_producto = ?";
        Connection conexion = ConexionDB.getConexion();
        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idProducto);
            ps.executeUpdate();
            System.out.println("✔ Producto eliminado correctamente.");
        } catch (SQLException e) {
            System.out.println("✘ Error: " + e.getMessage());
        } finally {
            ConexionDB.cerrarConexion(conexion);
        }
    }
}