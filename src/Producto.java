/**
 * Clase Producto.
 * Representa un producto básico dentro de un inventario.
 * Aquí se aplican atributos, constructor y métodos.
 */
public class Producto {
    private String nombre;
    private double precio;
    private int cantidad;

    /**
     * Constructor de la clase Producto.
     * Sirve para crear objetos Producto con datos iniciales.
     */
    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    /**
     * Calcula el valor total del producto en inventario.
     */
    public double calcularValorTotal() {
        return precio * cantidad;
    }

    /**
     * Aumenta la cantidad disponible del producto.
     */
    public void agregarStock(int unidades) {
        if (unidades > 0) {
            cantidad += unidades;
        }
    }

    /**
     * Reduce la cantidad disponible si hay suficiente stock.
     */
    public void vender(int unidades) {
        if (unidades > 0 && unidades <= cantidad) {
            cantidad -= unidades;
            System.out.println("Venta realizada: " + unidades + " unidad(es) de " + nombre);
        } else {
            System.out.println("No hay suficiente stock para vender " + nombre);
        }
    }

    /**
     * Muestra la información del producto en consola.
     */
    public void mostrarInformacion() {
        System.out.println("Producto: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Valor total: $" + calcularValorTotal());
        System.out.println("--------------------------");
    }

    public String getNombre() {
        return nombre;
    }
}
