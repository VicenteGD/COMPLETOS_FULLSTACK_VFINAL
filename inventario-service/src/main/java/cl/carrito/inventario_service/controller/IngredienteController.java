package cl.carrito.inventario_service.controller;

import cl.carrito.inventario_service.model.Ingrediente;
import cl.carrito.inventario_service.service.IngredienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ingredientes")
public class IngredienteController {

    private final IngredienteService service;

    public IngredienteController(IngredienteService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Ingrediente>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ingrediente> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscar(id));
    }

    @PostMapping
    public ResponseEntity<Ingrediente> guardar(
            @RequestBody Ingrediente ingrediente) {

        return ResponseEntity.ok(service.guardar(ingrediente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/bajo-stock/{stock}")
    public ResponseEntity<List<Ingrediente>> bajoStock(
            @PathVariable Double stock) {

        return ResponseEntity.ok(service.bajoStock(stock));
    }
}