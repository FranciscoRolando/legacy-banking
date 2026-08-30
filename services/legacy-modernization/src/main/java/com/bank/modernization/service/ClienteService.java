package com.bank.modernization.service;

import com.bank.modernization.model.Cliente;
import com.bank.modernization.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<Cliente> listarTodosActivos() {
        return clienteRepository.findAllActive();
    }

    public Optional<Cliente> obtenerPorId(String id) {
        return clienteRepository.findById(id);
    }

    public Optional<Cliente> encontrarPorRut(String rut) {
        return clienteRepository.findByRut(rut);
    }

    @Transactional
    public Cliente crear(Cliente cliente) {
        cliente.setFechaCreacion(LocalDateTime.now());
        cliente.setActivo(true);
        return clienteRepository.save(cliente);
    }

    @Transactional
    public Cliente actualizar(String id, Cliente clienteActualizado) {
        return clienteRepository.findById(id).map(cliente -> {
            cliente.setNombre(clienteActualizado.getNombre());
            cliente.setRut(clienteActualizado.getRut());
            cliente.setDireccion(clienteActualizado.getDireccion());
            cliente.setEmail(clienteActualizado.getEmail());
            return clienteRepository.save(cliente);
        }).orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + id));
    }

    @Transactional
    public void eliminar(String id) {
        clienteRepository.findById(id).ifPresent(clienteRepository::delete);
    }

    public boolean existePorRut(String rut) {
        return clienteRepository.existsByRut(rut);
    }
}
