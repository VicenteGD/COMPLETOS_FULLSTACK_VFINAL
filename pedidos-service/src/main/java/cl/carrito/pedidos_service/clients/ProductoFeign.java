package cl.carrito.pedidos_service.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "productos-service")
public interface ProductoFeign {

    @GetMapping("/api/productos/{id}")
    Object obtenerProducto(@PathVariable Long id);
}