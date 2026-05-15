package cl.carrito.pedidos_service.service;

import cl.carrito.pedidos_service.model.Pedido;
import cl.carrito.pedidos_service.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    public List<Pedido> listar() {
        return repository.findAll();
    }

    public Pedido guardar(Pedido pedido) {
        return repository.save(pedido);
    }

    public List<Pedido> pedidosCliente(Long idCliente) {
        return repository.findByIdCliente(idCliente);
    }

    public List<Pedido> pedidosUsuario(Long idUsuario) {
        return repository.findByIdUsuario(idUsuario);
    }
}