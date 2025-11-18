import controller.ProductoController;
import model.Producto;

public class Main {
    public static void main(String[] args) {
        ProductoController controller = new ProductoController();

        // Agregar un producto
        Producto p1 = new Producto(1, "Laptop HP", 10, 15000.50);
        Producto p2 = new Producto(2, "ACCER HP", 15, 25000.50);
        controller.agregar(p1);
        controller.agregar(p2);

        // Mostrar todos los productos
        System.out.println("\n inventario actual:");
        controller.listar();

        // Actualizar un producto
        System.out.println("\nActualizando producto con ID 1...");
        Producto actualizado = new Producto(1, "Laptop HP", 15, 35000.50);
        controller.actualizar(actualizado);

        // Mostrar inventario actualiazado
        System.out.println("\nInventario después de actualizar");
        controller.listar();

        // Buscar un producto
        System.out.println("\nBuscando producto con ID 2....");
        Producto encontrado = controller.buscar(2);
        System.out.println("Producto encontrado: " + encontrado);

        // Eliminar un producto
        System.out.println("\nEliminando producto con ID 1...");
        controller.eliminar(1);

        // Inventario final
        System.out.println("\nInventario final");
        controller.listar();
    }
}