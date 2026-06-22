/**
 * Clase principal del programa.
 * Aquí se instancian objetos y se prueban los métodos de las clases.
 */
public class Main {
    public static void main(String[] args) {
        // Crear el objeto inventario usando el constructor de la clase Inventario.
        Inventario inventario = new Inventario();

        // Instanciar objetos Producto usando el constructor.
        Producto laptop = new Producto("Laptop", 14500.00, 5);
        Producto mouse = new Producto("Mouse", 250.00, 20);
        Producto teclado = new Producto("Teclado", 650.00, 10);

        // Agregar productos al inventario.
        inventario.agregarProducto(laptop);
        inventario.agregarProducto(mouse);
        inventario.agregarProducto(teclado);

        // Mostrar inventario inicial.
        inventario.mostrarInventario();

        // Probar métodos de la clase Producto.
        mouse.vender(3);
        teclado.agregarStock(5);

        // Buscar un producto y mostrarlo si existe.
        Producto productoEncontrado = inventario.buscarProducto("Laptop");
        if (productoEncontrado != null) {
            System.out.println("Producto encontrado:");
            productoEncontrado.mostrarInformacion();
        }

        // Mostrar inventario actualizado.
        System.out.println("Inventario actualizado:");
        inventario.mostrarInventario();
    }
}
