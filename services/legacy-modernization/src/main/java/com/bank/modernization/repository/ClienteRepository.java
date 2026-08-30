package com.bank.modernization.repository;

import com.bank.modernization.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, String> {

    @Query("SELECT c FROM Cliente c WHERE c.rut = :rut AND c.activo = true")
    Optional<Cliente> findByRut(@Param("rut") String rut);

    @Query("SELECT c FROM Cliente c WHERE c.nombre LIKE %:nombre% AND c.activo = true")
    List<Cliente> findByNombreContaining(@Param("nombre") String nombre);

    @Query("SELECT c FROM Cliente c WHERE c.activo = true")
    List<Cliente> findAllActive();
}
