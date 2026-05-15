package cl.carrito.inventario_service.controller;

import cl.carrito.inventario_service.model.Receta;
import cl.carrito.inventario_service.service.RecetaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recetas")
public class RecetaController {

    private final RecetaService service;

    public RecetaController(RecetaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Receta>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PostMapping
    public ResponseEntity<Receta> guardar(
            @RequestBody Receta receta) {

        return ResponseEntity.ok(service.guardar(receta));
    }

    @GetMapping("/producto/{idProducto}")
    public ResponseEntity<List<Receta>> recetasProducto(
            @PathVariable Long idProducto) {

        return ResponseEntity.ok(service.recetasProducto(idProducto));
    }
}