package modelo;

public class Pedido {
    private int id;
    private int idCliente;
    private String fecha;
    private double total;
    private String estado;

    public Pedido(int id, int idCliente, String fecha, double total, String estado) {
        this.id = id;
        this.idCliente = idCliente;
        this.fecha = fecha;
        this.total = total;
        this.estado = estado;
    }

    public void mostrarInfo() {
        System.out.println("────────────────────────────");
        System.out.println("ID Pedido:  " + id);
        System.out.println("ID Cliente: " + idCliente);
        System.out.println("Fecha:      " + fecha);
        System.out.println("Total:      " + total + " EUR");
        System.out.println("Estado:     " + estado);
    }

    public int getId() { return id; }
    public int getIdCliente() { return idCliente; }
    public String getFecha() { return fecha; }
    public double getTotal() { return total; }
    public String getEstado() { return estado; }
}