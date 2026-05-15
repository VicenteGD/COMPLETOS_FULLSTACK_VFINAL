package cl.carrito.pedidos_service.repository;

import cl.carrito.pedidos_service.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    List<Pedido> findByIdCliente(Long idCliente);

    List<Pedido> findByIdUsuario(Long idUsuario);
}