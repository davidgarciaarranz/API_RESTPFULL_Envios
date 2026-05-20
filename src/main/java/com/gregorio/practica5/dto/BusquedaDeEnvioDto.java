package com.gregorio.practica5.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BusquedaDeEnvioDto {
    private String dniSolicitante;
    private String nombreSolicitante;
    private String telefonoOrigen;
    private String telefonoDestino;
    private LocalDateTime fechaDesde;
    private LocalDateTime fechaHasta;
}
