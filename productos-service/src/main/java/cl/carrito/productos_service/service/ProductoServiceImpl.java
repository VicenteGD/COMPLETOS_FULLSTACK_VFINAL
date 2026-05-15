package cl.carrito.productos_service.service;

import cl.carrito.productos_service.model.Producto;
import cl.carrito.productos_service.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service // ¡CRÍTICO! Sin esto, Spring no encontrará el servicio
public class ProductoServiceImpl implements IProductoService {

    @Autowired
    private ProductoRepository repository;

    @Override
    @Transactional(readOnly = true) // Importa de org.springframework.transaction
    public List<Producto> findAll() {
        return (List<Producto>) repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Producto findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Producto save(Producto producto) {
        return repository.save(producto);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }
}