import java.util.ArrayList;
public class ejercicio10 {
    static class Producto {
        private String nombre;
        private double precio;
        private int cantidad;

        // constructor
        public Producto(String nombre, double precio, int cantidad) {
            this.nombre = nombre;
            this.precio = precio;
            this.cantidad = cantidad;
        }

        public String getNombre() {
            return nombre;
        }

        public double getPrecio() {
            return precio;
        }

        public int getCantidad() {
            return cantidad;
        }
    }

    public static class Inventario {
        private ArrayList<Producto> productos;

        //cada inventario tiene su propia lista
        public Inventario() {
            productos = new ArrayList<>();
        }

        // agregar producto al inventario
        public void agregarProducto(Producto p) {
            productos.add(p);
        }

        //calcular el valor total del inventario
        public double calcularValorTotalInventario() {
            double total = 0;
            for (Producto p : productos) {
                total += p.getPrecio() * p.getCantidad();
            }
            return total;
        }

        // mostrar inventario
        public void mostrarInventario() {
            System.out.println("=== Inventario ===");
            for (Producto p : productos) {
                System.out.println(p.getNombre() + " | Precio: $" + p.getPrecio() + " | Cantidad: " + p.getCantidad());
            }
        }

        public static void main(String[] args) {
            Inventario inventario = new Inventario();

            inventario.agregarProducto(new Producto("Camisa", 25000, 10));
            inventario.agregarProducto(new Producto("Pantalón", 40000, 5));
            inventario.agregarProducto(new Producto("Zapatos", 80000, 3));

            inventario.mostrarInventario();

            double valorTotal = inventario.calcularValorTotalInventario();
            System.out.println("Valor total del inventario: $" + valorTotal);
        }
    }
}
