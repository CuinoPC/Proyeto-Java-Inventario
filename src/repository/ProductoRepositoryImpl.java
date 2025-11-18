package repository;

import config.OracleConnection;
import model.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepositoryImpl implements ProductoRepository {

    private final Connection connection;

    public ProductoRepositoryImpl() {
        this.connection = OracleConnection.getInstance().getConnection();
    }

    @Override
    public void agregar(Producto producto) {
        String sql = "INSERT INTO PRODUCTOS (ID_PRODUCTO, NOMBRE, CANTIDAD, PRECIO) VALUES (?,?,?,?)";
        try (PreparedStatement ps  = connection.prepareStatement(sql)) {
            ps.setInt(1, producto.getIdProducto());
            ps.setString(2, producto.getNombre());
            ps.setInt(3, producto.getCantidad());
            ps.setDouble(4, producto.getPrecio());
            ps.executeUpdate();
            System.out.println("Producto agregado correctamente");
        } catch (SQLException e) {
            System.out.println("Error al agregar producto");
        }
    }

    @Override
    public void actualizar(Producto producto) {
        String sql = "UPDATE PRODUCTOS SET NOMBRE = ?, CANTIDAD = ?, PRECIO = ? WHERE ID_PRODUCTO = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, producto.getNombre());
            ps.setInt(2, producto.getCantidad());
            ps.setDouble(3, producto.getPrecio());
            ps.setInt(4, producto.getIdProducto());
            ps.executeUpdate();
            System.out.println("Producto actualizado correctamente");
        } catch (SQLException e) {
            System.out.println("Error al actualizar producto");
        }
    }

    @Override
    public void eliminar (int idProducto) {
        String sql = "DELETE FROM PRODUCTOS WHERE ID_PRODUCTO = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, idProducto);
            ps.executeUpdate();
            System.out.println("Producto eliminado correctamente");
        } catch (SQLException e) {
            System.out.println("Error al eliminar producto");
        }
    }

    @Override
    public Producto buscarPorId(int idProducto) {
        String sql = "SELECT * FROM PRODUCTOS WHERE ID_PRODUCTO = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, idProducto);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Producto(
                        rs.getInt("ID_PRODUCTO"),
                        rs.getString("NOMBRE"),
                        rs.getInt("CANTIDAD"),
                        rs.getDouble("PRECIO")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar producto");
        }
        return null;
    }

    @Override
    public List<Producto> listar() {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT * FROM PRODUCTOS ORDER BY ID_PRODUCTO";
        try (Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery(sql)) {
                while (rs.next()) {
                    productos.add(new Producto(
                        rs.getInt("ID_PRODUCTO"),
                        rs.getString("NOMBRE"),
                        rs.getInt("CANTIDAD"),
                        rs.getDouble("PRECIO")
                    ));
                }
            } catch (SQLException e) {
                System.out.println("Error al buscar producto");
        }
        return productos;
    }
}
