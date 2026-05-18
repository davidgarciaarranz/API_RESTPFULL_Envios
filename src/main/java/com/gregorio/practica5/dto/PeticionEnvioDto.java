package com.gregorio.practica5.dto;

import java.time.LocalDateTime;
import org.springframework.stereotype.Component;
import com.gregorio.practica5.entity.Solicitante;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Component
public class PeticionEnvioDto {

    // envio (solo en respuesta)
    private String codigo;
    private LocalDateTime creacion;
    private String datosMercancia;

    // solicitante
    @NotBlank
    private Solicitante solicitante;

    // origen
    @NotBlank
    private String direccionOrigen;
    @NotBlank
    private String ciudadOrigen;
    @NotBlank
    private String contactoNomOrigen;
    @NotBlank
    private String contactoTlfOrigen;
    // destino
    @NotBlank
    private String direccionDestino;
    @NotBlank
    private String ciudadDestino;
    @NotBlank
    private String contactoNomDestino;
    @NotBlank
    private String contactoTlfDestino;

}
