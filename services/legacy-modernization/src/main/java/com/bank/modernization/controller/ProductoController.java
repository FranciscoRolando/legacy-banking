package com.bank.modernization.controller;

import com.bank.modernization.dto.ProductoDTO;
import com.bank.modernization.model.Producto;
import com.bank.modernization.repository.ProductoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    @GetMapping
    public ResponseEntity<List<ProductoDTO>> listarTodos() {
        List<Producto> productos = productoRepository.findAllActive();
        List<ProductoDTO> dtos = productos.stream()
                .map(this::entityToDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO> obtenerPorId(@PathVariable String id) {
        return productoRepository.findById(id)
                .map(producto -> ResponseEntity.ok(entityToDto(producto)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<ProductoDTO>> porTipo(@PathVariable String tipo) {
        List<Producto> productos = productoRepository.findByTipo(tipo);
        List<ProductoDTO> dtos = productos.stream()
                .map(this::entityToDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ProductoDTO> crear(@Valid @RequestBody ProductoDTO dto) {
        Producto producto = new Producto();
        producto.setId(dto.getId());
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setTipo(dto.getTipo());
        producto.setTasaInteres(dto.getTasaInteres());
        producto.setMoneda(dto.getMoneda());
        producto.setFechaCreacion(LocalDateTime.now());
        producto.setActivo(true);

        Producto saved = productoRepository.save(producto);
        return ResponseEntity.ok(entityToDto(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoDTO> actualizar(@PathVariable String id, @Valid @RequestBody ProductoDTO dto) {
        if (!productoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Producto producto = productoRepository.getReferenceById(id);
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setTipo(dto.getTipo());
        producto.setTasaInteres(dto.getTasaInteres());
        producto.setMoneda(dto.getMoneda());
        Producto updated = productoRepository.save(producto);
        return ResponseEntity.ok(entityToDto(updated));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        if (!productoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        productoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private ProductoDTO entityToDto(Producto producto) {
        ProductoDTO dto = new ProductoDTO();
        dto.setId(producto.getId());
        dto.setNombre(producto.getNombre());
        dto.setDescripcion(producto.getDescripcion());
        dto.setTipo(producto.getTipo());
        dto.setTasaInteres(producto.getTasaInteres());
        dto.setMoneda(producto.getMoneda());
        return dto;
    }
}
