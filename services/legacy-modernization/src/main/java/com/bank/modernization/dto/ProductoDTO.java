package com.bank.modernization.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ProductoDTO {

    private String id;

    @NotNull(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
    private String nombre;

    @Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
    private String descripcion;

    @NotNull(message = "El tipo es obligatorio")
    @Size(max = 50, message = "El tipo no puede exceder 50 caracteres")
    private String tipo;

    private Double tasaInteres;

    @NotNull(message = "La moneda es obligatoria")
    @Size(max = 3, message = "La moneda debe tener 3 caracteres")
    private String moneda;

    private LocalDateTime fechaCreacion;

    private Boolean activo;
}
