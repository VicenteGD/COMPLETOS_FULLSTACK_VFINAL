package cl.carrito.pedidos_service.controller;

import cl.carrito.pedidos_service.model.Pedido;
import cl.carrito.pedidos_service.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Pedido>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PostMapping
    public ResponseEntity<Pedido> guardar(@RequestBody Pedido pedido) {
        return ResponseEntity.ok(service.guardar(pedido));
    }

    @GetMapping("/cliente/{idCliente}")
    public ResponseEntity<List<Pedido>> pedidosCliente(
            @PathVariable Long idCliente) {

        return ResponseEntity.ok(service.pedidosCliente(idCliente));
    }

    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<List<Pedido>> pedidosUsuario(
            @PathVariable Long idUsuario) {

        return ResponseEntity.ok(service.pedidosUsuario(idUsuario));
    }
}