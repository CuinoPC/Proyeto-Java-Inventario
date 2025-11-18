package repository;

import model.Producto;

import java.util.List;

public interface ProductoRepository {
    void agregar(Producto producto);
    void actualizar(Producto producto);
    void eliminar(int idProducto);
    Producto buscarPorId(int idProducto);
    List<Producto> listar();
}
