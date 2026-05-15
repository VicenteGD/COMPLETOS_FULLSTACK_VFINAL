package cl.carrito.pagos_service.controller;

import cl.carrito.pagos_service.model.Pago;
import cl.carrito.pagos_service.service.PagoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pagos")
public class PagoController {

    private final PagoService service;

    public PagoController(PagoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Pago>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PostMapping
    public ResponseEntity<Pago> guardar(@RequestBody Pago pago) {
        return ResponseEntity.ok(service.guardar(pago));
    }

    @GetMapping("/aprobados")
    public ResponseEntity<List<Pago>> aprobados() {
        return ResponseEntity.ok(service.pagosAprobados());
    }

    @GetMapping("/rechazados")
    public ResponseEntity<List<Pago>> rechazados() {
        return ResponseEntity.ok(service.pagosRechazados());
    }
}