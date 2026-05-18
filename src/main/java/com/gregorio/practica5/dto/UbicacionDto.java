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
public class UbicacionDto {
    @NotBlank
    private String direccion;
    @NotBlank
    private String ciudad;
    @NotBlank
    private String nomContacto;
    @NotBlank
    private String tlfcontacto;
}
