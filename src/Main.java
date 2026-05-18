import dao.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        CategoriaDAO categoriaDAO = new CategoriaDAO();
        ProductoDAO productoDAO = new ProductoDAO();
        ClienteDAO clienteDAO = new ClienteDAO();
        PedidoDAO pedidoDAO = new PedidoDAO();
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n===== SISTEMA DE GESTION DE TIENDA =====");
            System.out.println("1.  Ver categorias");
            System.out.println("2.  Agregar categoria");
            System.out.println("3.  Ver productos");
            System.out.println("4.  Agregar producto");
            System.out.println("5.  Actualizar stock de producto");
            System.out.println("6.  Eliminar producto");
            System.out.println("7.  Ver clientes");
            System.out.println("8.  Agregar cliente");
            System.out.println("9.  Crear pedido");
            System.out.println("10. Agregar producto a pedido");
            System.out.println("11. Ver pedidos");
            System.out.println("12. Cambiar estado de pedido");
            System.out.println("13. Salir");
            System.out.print("Opcion: ");
            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    categoriaDAO.verTodas();
                    break;

                case 2:
                    System.out.print("Nombre: ");
                    String nombreCat = scanner.nextLine();
                    System.out.print("Descripcion: ");
                    String descCat = scanner.nextLine();
                    categoriaDAO.agregar(nombreCat, descCat);
                    break;

                case 3:
                    productoDAO.verTodos();
                    break;

                case 4:
                    System.out.print("Nombre: ");
                    String nombreProd = scanner.nextLine();
                    System.out.print("Precio: ");
                    double precio = scanner.nextDouble();
                    System.out.print("Stock: ");
                    int stock = scanner.nextInt();
                    System.out.print("ID Categoria: ");
                    int idCat = scanner.nextInt();
                    scanner.nextLine();
                    productoDAO.agregar(nombreProd, precio, stock, idCat);
                    break;

                case 5:
                    System.out.print("ID Producto: ");
                    int idProdStock = scanner.nextInt();
                    System.out.print("Nuevo stock: ");
                    int nuevoStock = scanner.nextInt();
                    scanner.nextLine();
                    productoDAO.actualizarStock(idProdStock, nuevoStock);
                    break;

                case 6:
                    System.out.print("ID Producto a eliminar: ");
                    int idProdElim = scanner.nextInt();
                    scanner.nextLine();
                    productoDAO.eliminar(idProdElim);
                    break;

                case 7:
                    clienteDAO.verTodos();
                    break;

                case 8:
                    System.out.print("Nombre: ");
                    String nombreCli = scanner.nextLine();
                    System.out.print("Apellido: ");
                    String apellidoCli = scanner.nextLine();
                    System.out.print("Email: ");
                    String emailCli = scanner.nextLine();
                    System.out.print("Telefono: ");
                    String telCli = scanner.nextLine();
                    clienteDAO.agregar(nombreCli, apellidoCli, emailCli, telCli);
                    break;

                case 9:
                    System.out.print("ID Cliente: ");
                    int idCli = scanner.nextInt();
                    scanner.nextLine();
                    pedidoDAO.crearPedido(idCli);
                    break;

                case 10:
                    System.out.print("ID Pedido: ");
                    int idPed = scanner.nextInt();
                    System.out.print("ID Producto: ");
                    int idProd = scanner.nextInt();
                    System.out.print("Cantidad: ");
                    int cantidad = scanner.nextInt();
                    scanner.nextLine();
                    pedidoDAO.agregarDetalle(idPed, idProd, cantidad);
                    break;

                case 11:
                    pedidoDAO.verPedidos();
                    break;

                case 12:
                    System.out.print("ID Pedido: ");
                    int idPedEstado = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Nuevo estado (Pendiente/Procesando/Completado/Cancelado): ");
                    String estado = scanner.nextLine();
                    pedidoDAO.cambiarEstado(idPedEstado, estado);
                    break;

                case 13:
                    continuar = false;
                    System.out.println("Hasta luego!");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }
        }
        scanner.close();
    }
}