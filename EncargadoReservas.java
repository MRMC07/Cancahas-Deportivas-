public class EncargadoReservas {
    private String nombre;
    private int telefono;
    private String correo;

    public EncargadoReservas(String nombre, int telefono, String correo) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
    }

    public String getNombre() { return nombre; }
    public int getTelefono() { return telefono; }
    public String getCorreo() { return correo; }

    @Override
    public String toString() {
        return "Encargado: " + nombre + " | Tel: " + telefono + " | Correo: " + correo;
    }
}