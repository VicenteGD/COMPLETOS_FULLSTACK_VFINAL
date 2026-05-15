package cl.carrito.pedidos_service.repository;

import cl.carrito.pedidos_service.model.DetallePedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DetallePedidoRepository extends JpaRepository<DetallePedido, Long> {

    List<DetallePedido> findByIdPedido(Long idPedido);
}