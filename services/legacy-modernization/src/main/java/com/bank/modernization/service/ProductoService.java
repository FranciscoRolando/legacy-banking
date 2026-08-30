package com.bank.modernization.service;

import com.bank.modernization.model.Producto;
import com.bank.modernization.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public List<Producto> listarTodosActivos() {
        return productoRepository.findAllActive();
    }

    public Optional<Producto> obtenerPorId(String id) {
        return productoRepository.findById(id);
    }

    public List<Producto> porTipo(String tipo) {
        return productoRepository.findByTipo(tipo);
    }

    @Transactional
    public Producto crear(Producto producto) {
        producto.setFechaCreacion(LocalDateTime.now());
        producto.setActivo(true);
        return productoRepository.save(producto);
    }

    @Transactional
    public Producto actualizar(String id, Producto productoActualizado) {
        return productoRepository.findById(id).map(producto -> {
            producto.setNombre(productoActualizado.getNombre());
            producto.setDescripcion(productoActualizado.getDescripcion());
            producto.setTipo(productoActualizado.getTipo());
            producto.setTasaInteres(productoActualizado.getTasaInteres());
            producto.setMoneda(productoActualizado.getMoneda());
            return productoRepository.save(producto);
        }).orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
    }

    @Transactional
    public void eliminar(String id) {
        productoRepository.findById(id).ifPresent(productoRepository::delete);
    }

    public boolean existePorTipo(String tipo) {
        return productoRepository.existsByTipo(tipo);
    }
}
