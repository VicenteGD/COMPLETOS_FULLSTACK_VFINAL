package cl.carrito.pedidos_service.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "pagos-service")
public interface PagoFeign {

    @GetMapping("/api/pagos/{id}")
    Object obtenerPago(@PathVariable Long id);
}