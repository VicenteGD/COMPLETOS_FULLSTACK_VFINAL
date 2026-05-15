package cl.carrito.productos_service.service;

import cl.carrito.productos_service.model.Producto;
import java.util.List;

public interface IProductoService {
    public List<Producto> findAll();
    public Producto findById(Long id);
    public Producto save(Producto producto);
    public void delete(Long id);
}