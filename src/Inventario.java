import java.util.ArrayList;

/**
 * Clase Inventario.
 * Administra una lista de productos y permite agregar, buscar y mostrar productos.
 */
public class Inventario {
    private ArrayList<Producto> productos;

    /**
     * Constructor de Inventario.
     * Inicializa la lista donde se guardarán los productos.
     */
    public Inventario() {
        productos = new ArrayList<>();
    }

    /**
     * Agrega un objeto Producto al inventario.
     */
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    /**
     * Busca un producto por su nombre.
     */
    public Producto buscarProducto(String nombre) {
        for (Producto producto : productos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }
        }
        return null;
    }

    /**
     * Muestra todos los productos guardados en el inventario.
     */
    public void mostrarInventario() {
        System.out.println("=== INVENTARIO DE PRODUCTOS ===");
        for (Producto producto : productos) {
            producto.mostrarInformacion();
        }
    }
}
