package service;

import java.util.List;
import model.Producto;
import repository.ProductoRepository;
import repository.ProductoRepositoryImpl;

public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService() {
        this.repository = new ProductoRepositoryImpl();
    }

    public void agregarProducto(Producto producto) {
        repository.agregar(producto);
    }

    public void actualizarProducto(Producto producto) {
        repository.actualizar(producto);
    }

    public void eliminarProducto(int id) {
        repository.eliminar(id);
    }

    public Producto buscarProducto (int id ) {
        return repository.buscarPorId(id);
    }

    public List<Producto> listarProducto() {
        return repository.listar();
    }
}
