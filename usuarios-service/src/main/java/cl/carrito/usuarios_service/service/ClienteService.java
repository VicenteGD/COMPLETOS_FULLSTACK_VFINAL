package cl.carrito.usuarios_service.service;

import cl.carrito.usuarios_service.model.Cliente;
import cl.carrito.usuarios_service.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public List<Cliente> listar() {
        return repository.findAll();
    }

    public Cliente buscar(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Cliente guardar(Cliente cliente) {
        return repository.save(cliente);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    public List<Cliente> clientesConPuntos(Integer puntos) {
        return repository.findByPuntosAcumuladosGreaterThan(puntos);
    }
}