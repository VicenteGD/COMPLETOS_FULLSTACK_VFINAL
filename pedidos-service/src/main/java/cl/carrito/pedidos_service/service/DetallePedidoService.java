package cl.carrito.pedidos_service.service;

import cl.carrito.pedidos_service.model.DetallePedido;
import cl.carrito.pedidos_service.repository.DetallePedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetallePedidoService {

    private final DetallePedidoRepository repository;

    public DetallePedidoService(DetallePedidoRepository repository) {
        this.repository = repository;
    }

    public List<DetallePedido> listar() {
        return repository.findAll();
    }

    public DetallePedido guardar(DetallePedido detalle) {
        return repository.save(detalle);
    }

    public List<DetallePedido> detallesPedido(Long idPedido) {
        return repository.findByIdPedido(idPedido);
    }
}