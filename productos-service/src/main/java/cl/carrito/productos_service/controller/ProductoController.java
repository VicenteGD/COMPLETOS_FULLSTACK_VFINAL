package cl.carrito.productos_service.controller;

import cl.carrito.productos_service.model.Producto;
import cl.carrito.productos_service.service.IProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos") // Esta es la ruta base que el Gateway buscará
public class ProductoController {

    @Autowired
    private IProductoService service;

    // 1. Listar todos los productos
    @GetMapping("/listar")
    public List<Producto> listar() {
        return service.findAll();
    }

    // 2. Ver un producto por ID
    @GetMapping("/ver/{id}")
    public Producto detalle(@PathVariable Long id) {
        return service.findById(id);
    }

    // 3. Crear un nuevo producto (Postman o Front-end)
    @PostMapping("/crear")
    @ResponseStatus(HttpStatus.CREATED)
    public Producto crear(@RequestBody Producto producto) {
        return service.save(producto);
    }

    // 4. Eliminar un producto
    @DeleteMapping("/eliminar/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        service.delete(id);
    }
}