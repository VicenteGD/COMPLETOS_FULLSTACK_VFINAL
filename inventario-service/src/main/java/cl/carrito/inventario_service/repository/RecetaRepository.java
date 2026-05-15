package cl.carrito.inventario_service.repository;

import cl.carrito.inventario_service.model.Receta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecetaRepository extends JpaRepository<Receta, Long> {

    List<Receta> findByIdProducto(Long idProducto);
}