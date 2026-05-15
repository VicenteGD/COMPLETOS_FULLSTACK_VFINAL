package cl.carrito.inventario_service.service;

import cl.carrito.inventario_service.model.Ingrediente;
import cl.carrito.inventario_service.repository.IngredienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IngredienteService {

    private final IngredienteRepository repository;

    public IngredienteService(IngredienteRepository repository) {
        this.repository = repository;
    }

    public List<Ingrediente> listar() {
        return repository.findAll();
    }

    public Ingrediente buscar(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Ingrediente guardar(Ingrediente ingrediente) {
        return repository.save(ingrediente);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    public List<Ingrediente> bajoStock(Double stock) {
        return repository.findByStockActualLessThan(stock);
    }
}