package com.gregorio.practica5.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EnvioDto {

    private String codigo;
    private LocalDateTime fechaCreacion;
    private String datosMercancia;

    private SolicitanteDto solicitante;

    private UbicacionDto origen;

    private UbicacionDto destino;
}
