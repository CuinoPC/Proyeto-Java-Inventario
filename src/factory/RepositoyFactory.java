package factory;

import repository.ProductoRepository;
import repository.ProductoRepositoryImpl;

public class RepositoyFactory {

    public static ProductoRepository getInstance() {
        return new ProductoRepositoryImpl();
    }
}
