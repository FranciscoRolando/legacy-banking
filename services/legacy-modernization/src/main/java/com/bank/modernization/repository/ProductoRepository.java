package com.bank.modernization.repository;

import com.bank.modernization.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, String> {

    @Query("SELECT p FROM Producto p WHERE p.tipo = :tipo AND p.activo = true")
    List<Producto> findByTipo(@Param("tipo") String tipo);

    @Query("SELECT p FROM Producto p WHERE p.nombre LIKE %:nombre% AND p.activo = true")
    List<Producto> findByNombreContaining(@Param("nombre") String nombre);

    @Query("SELECT p FROM Producto p WHERE p.activo = true")
    List<Producto> findAllActive();
}
