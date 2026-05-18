package modelo;

public class Cliente {
    private int id;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;

    public Cliente(int id, String nombre, String apellido, String email, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
    }

    public void mostrarInfo() {
        System.out.println("────────────────────────────");
        System.out.println("ID:       " + id);
        System.out.println("Nombre:   " + nombre + " " + apellido);
        System.out.println("Email:    " + email);
        System.out.println("Telefono: " + telefono);
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getEmail() { return email; }
    public String getTelefono() { return telefono; }
}