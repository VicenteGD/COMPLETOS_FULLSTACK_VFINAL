package cl.carrito.usuarios_service.repository;

import cl.carrito.usuarios_service.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    List<Cliente> findByPuntosAcumuladosGreaterThan(Integer puntos);

    boolean existsByRut(String rut);
}