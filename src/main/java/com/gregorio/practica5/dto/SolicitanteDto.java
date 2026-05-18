package com.gregorio.practica5.dto;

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
public class SolicitanteDto {

    @NotBlank
    private String dni;
    @NotBlank
    private String nombre;
    @NotBlank
    private String tlf;
}
