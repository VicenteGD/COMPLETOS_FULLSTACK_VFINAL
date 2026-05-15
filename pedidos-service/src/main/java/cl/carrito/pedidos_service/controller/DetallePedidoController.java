package cl.carrito.pedidos_service.controller;

import cl.carrito.pedidos_service.model.DetallePedido;
import cl.carrito.pedidos_service.service.DetallePedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalles")
public class DetallePedidoController {

    private final DetallePedidoService service;

    public DetallePedidoController(DetallePedidoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<DetallePedido>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PostMapping
    public ResponseEntity<DetallePedido> guardar(
            @RequestBody DetallePedido detalle) {

        return ResponseEntity.ok(service.guardar(detalle));
    }

    @GetMapping("/pedido/{idPedido}")
    public ResponseEntity<List<DetallePedido>> detallesPedido(
            @PathVariable Long idPedido) {

        return ResponseEntity.ok(service.detallesPedido(idPedido));
    }
}