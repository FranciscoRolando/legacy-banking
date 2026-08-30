package com.bank.modernization.test.service;

import com.bank.modernization.model.Producto;
import com.bank.modernization.repository.ProductoRepository;
import com.bank.modernization.service.ProductoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private ProductoService productoService;

    private String productoId;
    private Producto productoMock;

    @BeforeEach
    void setUp() {
        productoId = UUID.randomUUID().toString();
        productoMock = new Producto();
        productoMock.setId(productoId);
        productoMock.setNombre("Cuenta de Ahorro");
        productoMock.setDescripcion("Cuenta de ahorro con tasa preferencial");
        productoMock.setTipo("CUENTA_AHORRO");
        productoMock.setTasaInteres(3.5);
        productoMock.setMoneda("CLP");
        productoMock.setFechaCreacion(LocalDateTime.now());
        productoMock.setActivo(true);
    }

    @Test
    void givenValidProducto_whenCreate_thenReturnsSavedProducto() {
        // Arrange
        when(productoRepository.save(productoMock)).thenReturn(productoMock);

        // Act
        Producto saved = productoService.crear(productoMock);

        // Assert
        assertNotNull(saved);
        assertEquals(productoId, saved.getId());
        assertEquals("Cuenta de Ahorro", saved.getNombre());
    }

    @Test
    void givenExistingId_whenFindById_thenReturnsOptional() {
        // Arrange
        when(productoRepository.findById(productoId)).thenReturn(Optional.of(productoMock));

        // Act
        Optional<Producto> found = productoService.obtenerPorId(productoId);

        // Assert
        assertTrue(found.isPresent());
        assertEquals(productoId, found.get().getId());
    }

    @Test
    void givenNonExistentId_whenFindById_thenReturnsEmpty() {
        // Arrange
        when(productoRepository.findById(productoId)).thenReturn(Optional.empty());

        // Act
        Optional<Producto> found = productoService.obtenerPorId(productoId);

        // Assert
        assertFalse(found.isPresent());
    }

    @Test
    void givenTipo_whenFindByTipo_thenReturnsList() {
        // Arrange
        when(productoRepository.findByTipo("CUENTA_AHORRO")).thenReturn(java.util.Collections.singletonList(productoMock));

        // Act
        List<Producto> result = productoService.porTipo("CUENTA_AHORRO");

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(productoId, result.get(0).getId());
    }

    @Test
    void givenExistingId_whenUpdate_thenReturnsUpdatedProducto() {
        // Arrange
        Producto updated = new Producto();
        updated.setNombre("Cuenta de Ahorro Actualizada");
        when(productoRepository.findById(productoId)).thenReturn(Optional.of(productoMock));
        when(productoRepository.save(any(Producto.class))).thenReturn(updated);

        // Act
        Producto result = productoService.actualizar(productoId, productoMock);

        // Assert
        assertNotNull(result);
        assertEquals("Cuenta de Ahorro Actualizada", result.getNombre());
    }

    @Test
    void givenNonExistentId_whenDelete_thenThrowsException() {
        // Arrange
        when(productoRepository.findById(productoId)).thenReturn(Optional.empty());

        // Act & Assert
        assertRuntimeException(() -> productoService.eliminar(productoId));
    }
}
