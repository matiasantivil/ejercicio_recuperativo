public class Vendedor {
    private String nombre;

    public Vendedor(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del vendedor no puede estar vacío");
        }
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }

    @Override
    public String toString() {
        return "Vendedor: " + nombre;
    }
}