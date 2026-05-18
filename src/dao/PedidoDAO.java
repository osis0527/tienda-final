package dao;

import db.ConexionDB;
import modelo.Pedido;
import java.sql.*;

public class PedidoDAO {

    public void crearPedido(int idCliente) {
        String sql = "INSERT INTO pedidos (id_cliente, fecha, total, estado) VALUES (?, CURDATE(), 0, 'Pendiente')";
        Connection conexion = ConexionDB.getConexion();
        try {
            PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, idCliente);
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                System.out.println("✔ Pedido creado con ID: " + rs.getInt(1));
            }
        } catch (SQLException e) {
            System.out.println("✘ Error: " + e.getMessage());
        } finally {
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void agregarDetalle(int idPedido, int idProducto, int cantidad) {
        Connection conexion = ConexionDB.getConexion();
        try {
            // Obtener precio del producto
            String sqlPrecio = "SELECT precio, stock FROM productos WHERE id_producto = ?";
            PreparedStatement psPrecio = conexion.prepareStatement(sqlPrecio);
            psPrecio.setInt(1, idProducto);
            ResultSet rs = psPrecio.executeQuery();

            if (rs.next()) {
                double precio = rs.getDouble("precio");
                int stock = rs.getInt("stock");

                if (stock >= cantidad) {
                    // Agregar detalle
                    String sqlDetalle = "INSERT INTO detalle_pedidos (id_pedido, id_producto, cantidad, precio_unitario) VALUES (?, ?, ?, ?)";
                    PreparedStatement psDetalle = conexion.prepareStatement(sqlDetalle);
                    psDetalle.setInt(1, idPedido);
                    psDetalle.setInt(2, idProducto);
                    psDetalle.setInt(3, cantidad);
                    psDetalle.setDouble(4, precio);
                    psDetalle.executeUpdate();

                    // Actualizar stock
                    String sqlStock = "UPDATE productos SET stock = stock - ? WHERE id_producto = ?";
                    PreparedStatement psStock = conexion.prepareStatement(sqlStock);
                    psStock.setInt(1, cantidad);
                    psStock.setInt(2, idProducto);
                    psStock.executeUpdate();

                    // Actualizar total del pedido
                    String sqlTotal = "UPDATE pedidos SET total = total + ? WHERE id_pedido = ?";
                    PreparedStatement psTotal = conexion.prepareStatement(sqlTotal);
                    psTotal.setDouble(1, precio * cantidad);
                    psTotal.setInt(2, idPedido);
                    psTotal.executeUpdate();

                    System.out.println("✔ Producto agregado al pedido correctamente.");
                } else {
                    System.out.println("✘ Stock insuficiente. Stock disponible: " + stock);
                }
            }
        } catch (SQLException e) {
            System.out.println("✘ Error: " + e.getMessage());
        } finally {
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void verPedidos() {
        String sql = "SELECT p.id_pedido, CONCAT(c.nombre, ' ', c.apellido) AS cliente, p.fecha, p.total, p.estado " +
                "FROM pedidos p JOIN clientes c ON p.id_cliente = c.id_cliente";
        Connection conexion = ConexionDB.getConexion();
        try {
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            System.out.println("\n===== PEDIDOS =====");
            while (rs.next()) {
                System.out.println("────────────────────────────");
                System.out.println("ID Pedido: " + rs.getInt("id_pedido"));
                System.out.println("Cliente:   " + rs.getString("cliente"));
                System.out.println("Fecha:     " + rs.getString("fecha"));
                System.out.println("Total:     " + rs.getDouble("total") + " EUR");
                System.out.println("Estado:    " + rs.getString("estado"));
            }
        } catch (SQLException e) {
            System.out.println("✘ Error: " + e.getMessage());
        } finally {
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void cambiarEstado(int idPedido, String estado) {
        String sql = "UPDATE pedidos SET estado = ? WHERE id_pedido = ?";
        Connection conexion = ConexionDB.getConexion();
        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, estado);
            ps.setInt(2, idPedido);
            ps.executeUpdate();
            System.out.println("✔ Estado del pedido actualizado a: " + estado);
        } catch (SQLException e) {
            System.out.println("✘ Error: " + e.getMessage());
        } finally {
            ConexionDB.cerrarConexion(conexion);
        }
    }
}