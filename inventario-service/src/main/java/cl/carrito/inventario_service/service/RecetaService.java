package cl.carrito.inventario_service.service;

import cl.carrito.inventario_service.model.Receta;
import cl.carrito.inventario_service.repository.RecetaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecetaService {

    private final RecetaRepository repository;

    public RecetaService(RecetaRepository repository) {
        this.repository = repository;
    }

    public List<Receta> listar() {
        return repository.findAll();
    }

    public Receta guardar(Receta receta) {
        return repository.save(receta);
    }

    public List<Receta> recetasProducto(Long idProducto) {
        return repository.findByIdProducto(idProducto);
    }
}