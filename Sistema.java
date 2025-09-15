import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;

public class Sistema {
    private List<Cliente> clientes = new ArrayList<>();
    private List<Vendedor> vendedores = new ArrayList<>();
    private List<Zona> zonas = new ArrayList<>();
    private List<Producto> productos = new ArrayList<>();
    private List<Pedido> pedidos = new ArrayList<>();

    private Scanner sc = new Scanner(System.in);

    public void registrarCliente() {
        System.out.print("Nombre del cliente: ");
        String nombre = sc.nextLine();
        System.out.print("Edad: ");
        int edad = sc.nextInt(); sc.nextLine();
        clientes.add(new Cliente(nombre, edad));
        System.out.println("Cliente registrado con éxito!");
    }

    public void registrarVendedor() {
        System.out.print("Nombre del vendedor: ");
        String nombre = sc.nextLine();
        vendedores.add(new Vendedor(nombre));
        System.out.println("Vendedor registrado con éxito!");
    }

    public void registrarZona() {
        System.out.print("Nombre de la zona: ");
        String nombre = sc.nextLine();
        zonas.add(new Zona(nombre));
        System.out.println("Zona registrada con éxito!");
    }

    public void registrarProducto() {
        System.out.print("Nombre del producto: ");
        String nombre = sc.nextLine();
        System.out.print("Precio: ");
        double precio = sc.nextDouble(); sc.nextLine();
        productos.add(new Producto(nombre, precio));
        System.out.println("Producto registrado con éxito!");
    }

    public void generarPedido() {
        if (clientes.isEmpty() || vendedores.isEmpty() || zonas.isEmpty() || productos.isEmpty()) {
            System.out.println("Debe haber al menos un cliente, vendedor, zona y producto registrados.");
            return;
        }

        Cliente cliente = clientes.get(0);
        Vendedor vendedor = vendedores.get(0);
        Zona zona = zonas.get(0);
        Producto producto = productos.get(0);

        Pedido pedido = new Pedido(cliente, vendedor, zona, producto, LocalDate.now());
        pedidos.add(pedido);
        System.out.println("Pedido generado: " + pedido);
    }

    public void mostrarPedidos() {
        pedidos.forEach(System.out::println);
    }

    public void menu() {
        int opcion;
        do {
            System.out.println("\n--- SISTEMA DE PEDIDOS ---");
            System.out.println("1. Registrar Cliente");
            System.out.println("2. Registrar Vendedor");
            System.out.println("3. Registrar Zona");
            System.out.println("4. Registrar Producto");
            System.out.println("5. Generar Pedido");
            System.out.println("6. Mostrar Pedidos");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt(); sc.nextLine();

            switch (opcion) {
                case 1 -> registrarCliente();
                case 2 -> registrarVendedor();
                case 3 -> registrarZona();
                case 4 -> registrarProducto();
                case 5 -> generarPedido();
                case 6 -> mostrarPedidos();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida");
            }
        } while (opcion != 0);
    }

    public static void main(String[] args) {
        new Sistema().menu();
    }
}