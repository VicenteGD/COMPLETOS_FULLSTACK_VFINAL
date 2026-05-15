package cl.carrito.inventario_service.repository;

import cl.carrito.inventario_service.model.Ingrediente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IngredienteRepository extends JpaRepository<Ingrediente, Long> {

    List<Ingrediente> findByStockActualLessThan(Double stock);

    List<Ingrediente> findByNombreInsumoContaining(String nombre);
}