package controller;

import model.Producto;
import service.ProductoService;

import java.util.List;

public class ProductoController {

    private final ProductoService service;

    public ProductoController() {
        this.service = new ProductoService();
    }

    public void agregar(Producto producto) {
        service.agregarProducto(producto);
    }

    public void listar() {
        List<Producto> productos = service.listarProducto();
        productos.forEach(System.out::println);
    }

    public void actualizar(Producto producto) {
        service.actualizarProducto(producto);
    }

    public void eliminar(int id) {
        service.eliminarProducto(id);
    }

    public Producto buscar(int id) {
        return service.buscarProducto(id);
    }

}
