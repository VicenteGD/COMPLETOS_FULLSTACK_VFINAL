package cl.carrito.pagos_service.service;

import cl.carrito.pagos_service.model.Pago;
import cl.carrito.pagos_service.repository.PagoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PagoService {

    private final PagoRepository repository;

    public PagoService(PagoRepository repository) {
        this.repository = repository;
    }

    public List<Pago> listar() {
        return repository.findAll();
    }

    public Pago guardar(Pago pago) {
        return repository.save(pago);
    }

    public List<Pago> pagosAprobados() {
        return repository.findByEstadoPago("APROBADO");
    }

    public List<Pago> pagosRechazados() {
        return repository.findByEstadoPago("RECHAZADO");
    }
}