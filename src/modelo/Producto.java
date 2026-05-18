package modelo;

public class Producto {
    private int id;
    private String nombre;
    private double precio;
    private int stock;
    private int idCategoria;

    public Producto(int id, String nombre, double precio, int stock, int idCategoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.idCategoria = idCategoria;
    }

    public void mostrarInfo() {
        System.out.println("────────────────────────────");
        System.out.println("ID:       " + id);
        System.out.println("Nombre:   " + nombre);
        System.out.println("Precio:   " + precio + " EUR");
        System.out.println("Stock:    " + stock);
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }
    public int getIdCategoria() { return idCategoria; }
}