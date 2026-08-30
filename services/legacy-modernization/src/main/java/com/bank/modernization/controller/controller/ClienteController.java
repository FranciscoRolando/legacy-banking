package com.bank.modernization.controller;

import com.bank.modernization.dto.ClienteDTO;
import com.bank.modernization.model.Cliente;
import com.bank.modernization.repository.ClienteRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository clienteRepository;

    @GetMapping
    public ResponseEntity<List<ClienteDTO>> listarTodos() {
        List<Cliente> clientes = clienteRepository.findAllActive();
        List<ClienteDTO> dtos = clientes.stream()
                .map(this::entityToDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteDTO> obtenerPorId(@PathVariable String id) {
        return clienteRepository.findById(id)
                .map(cliente -> ResponseEntity.ok(entityToDto(cliente)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/rut/{rut}")
    public ResponseEntity<ClienteDTO> obtenerPorRut(@PathVariable String rut) {
        return clienteRepository.findByRut(rut)
                .map(cliente -> ResponseEntity.ok(entityToDto(cliente)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ClienteDTO> crear(@Valid @RequestBody ClienteDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setId(dto.getId());
        cliente.setNombre(dto.getNombre());
        cliente.setRut(dto.getRut());
        cliente.setDireccion(dto.getDireccion());
        cliente.setEmail(dto.getEmail());
        cliente.setFechaCreacion(LocalDateTime.now());
        cliente.setActivo(true);

        Cliente saved = clienteRepository.save(cliente);
        return ResponseEntity.ok(entityToDto(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteDTO> actualizar(@PathVariable String id, @Valid @RequestBody ClienteDTO dto) {
        if (!clienteRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Cliente cliente = clienteRepository.getReferenceById(id);
        cliente.setNombre(dto.getNombre());
        cliente.setRut(dto.getRut());
        cliente.setDireccion(dto.getDireccion());
        cliente.setEmail(dto.getEmail());
        Cliente updated = clienteRepository.save(cliente);
        return ResponseEntity.ok(entityToDto(updated));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        if (!clienteRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        clienteRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private ClienteDTO entityToDto(Cliente cliente) {
        ClienteDTO dto = new ClienteDTO();
        dto.setId(cliente.getId());
        dto.setNombre(cliente.getNombre());
        dto.setRut(cliente.getRut());
        dto.setDireccion(cliente.getDireccion());
        dto.setEmail(cliente.getEmail());
        dto.setFechaCreacion(cliente.getFechaCreacion());
        dto.setActivo(cliente.getActivo());
        return dto;
    }
}
