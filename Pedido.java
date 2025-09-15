import java.time.LocalDate;

public class Pedido {
    private Cliente cliente;
    private Vendedor vendedor;
    private Zona zona;
    private Producto producto;
    private LocalDate fecha;
    private double total;

    public Pedido(Cliente cliente, Vendedor vendedor, Zona zona, Producto producto, LocalDate fecha) {
        if (cliente == null || vendedor == null || zona == null || producto == null || fecha == null) {
            throw new IllegalArgumentException("Todos los campos del pedido son obligatorios");
        }
        if (fecha.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha no puede ser futura");
        }

        this.cliente = cliente;
        this.vendedor = vendedor;
        this.zona = zona;
        this.producto = producto;
        this.fecha = fecha;
        this.total = calcularTotal();
    }

    private double calcularTotal() {
        double subtotal = producto.getPrecio();
        if (cliente.getEdad() > 60) {
            subtotal *= 0.95; // 5% descuento por edad
        }
        if (subtotal > 50000) {
            subtotal *= 0.90; // 10% descuento por monto
        }
        return subtotal;
    }

    public double getTotal() { return total; }

    @Override
    public String toString() {
        return "Pedido de " + cliente.getNombre() + " | Producto: " + producto.getNombre() +
               " | Total: $" + total + " | Fecha: " + fecha;
    }
}