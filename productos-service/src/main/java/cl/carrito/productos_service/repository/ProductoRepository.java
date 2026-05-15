package cl.carrito.productos_service.repository;

import cl.carrito.productos_service.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // Aquí ya tienes Save, FindAll, Delete, etc. gratis.


}
