package umg.edu.catalogo.service;

import org.springframework.stereotype.Service;
import umg.edu.catalogo.model.Producto;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoService {

    private final List<Producto> productos = new ArrayList<>();

    public List<Producto> getAll() {
        return productos;
    }

    public void addProducto(Producto p) {
        productos.add(p);
    }
}
