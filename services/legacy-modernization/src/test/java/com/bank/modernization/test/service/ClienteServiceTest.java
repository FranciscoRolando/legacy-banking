package com.bank.modernization.test.service;

import com.bank.modernization.model.Cliente;
import com.bank.modernization.repository.ClienteRepository;
import com.bank.modernization.service.ClienteService;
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
class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteService clienteService;

    private String clienteId;
    private Cliente clienteMock;

    @BeforeEach
    void setUp() {
        clienteId = UUID.randomUUID().toString();
        clienteMock = new Cliente();
        clienteMock.setId(clienteId);
        clienteMock.setNombre("Empresa Test S.A.");
        clienteMock.setRut("12.345.678-9");
        clienteMock.setDireccion("Calle Test 123");
        clienteMock.setEmail("test@empresa.cl");
        clienteMock.setFechaCreacion(LocalDateTime.now());
        clienteMock.setActivo(true);
    }

    @Test
    void givenValidCliente_whenCreate_thenReturnsSavedCliente() {
        // Arrange
        when(clienteRepository.save(clienteMock)).thenReturn(clienteMock);

        // Act
        Cliente saved = clienteService.crear(clienteMock);

        // Assert
        assertNotNull(saved);
        assertEquals(clienteId, saved.getId());
        assertEquals("Empresa Test S.A.", saved.getNombre());
    }

    @Test
    void givenExistingId_whenFindById_thenReturnsOptional() {
        // Arrange
        when(clienteRepository.findById(clienteId)).thenReturn(Optional.of(clienteMock));

        // Act
        Optional<Cliente> found = clienteService.obtenerPorId(clienteId);

        // Assert
        assertTrue(found.isPresent());
        assertEquals(clienteId, found.get().getId());
    }

    @Test
    void givenNonExistentId_whenFindById_thenReturnsEmpty() {
        // Arrange
        when(clienteRepository.findById(clienteId)).thenReturn(Optional.empty());

        // Act
        Optional<Cliente> found = clienteService.obtenerPorId(clienteId);

        // Assert
        assertFalse(found.isPresent());
    }

    @Test
    void givenValidRut_whenFindByRut_thenReturnsOptional() {
        // Arrange
        when(clienteRepository.findByRut("12.345.678-9")).thenReturn(Optional.of(clienteMock));

        // Act
        Optional<Cliente> found = clienteService.encontrarPorRut("12.345.678-9");

        // Assert
        assertTrue(found.isPresent());
        assertEquals(clienteMock.getNombre(), found.get().getNombre());
    }

    @Test
    void givenExistingId_whenUpdate_thenReturnsUpdatedCliente() {
        // Arrange
        Cliente updated = new Cliente();
        updated.setNombre("Empresa Actualizada S.A.");
        updated.setRut("12.345.678-9");
        when(clienteRepository.findById(clienteId)).thenReturn(Optional.of(clienteMock));
        when(clienteRepository.save(any(Cliente.class))).thenReturn(updated);

        // Act
        Cliente result = clienteService.actualizar(clienteId, clienteMock);

        // Assert
        assertNotNull(result);
        assertEquals("Empresa Actualizada S.A.", result.getNombre());
    }

    @Test
    void givenNonExistentId_whenDelete_thenThrowsException() {
        // Arrange
        when(clienteRepository.findById(clienteId)).thenReturn(Optional.empty());

        // Act & Assert
        assertRuntimeException(() -> clienteService.eliminar(clienteId));
    }
}
