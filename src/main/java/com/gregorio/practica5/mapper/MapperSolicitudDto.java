package com.gregorio.practica5.mapper;

import org.springframework.stereotype.Component;

import com.gregorio.practica5.dto.PeticionEnvioDto;
import com.gregorio.practica5.entity.PeticionEnvio;
import com.gregorio.practica5.entity.Solicitante;
import com.gregorio.practica5.entity.Ubicacion;

@Component
public class MapperSolicitudDto {

    public PeticionEnvioDto toDto(PeticionEnvio env) {
        return PeticionEnvioDto.builder()
                .codigo(env.getCodigoEnvio())
                .creacion(env.getCreacion())
                .datosMercancia(env.getDatosMercancia())
                .solicitante(env.getSolicitante())

                .direccionOrigen(env.getDirOrigen().getDireccion())
                .ciudadOrigen(env.getDirOrigen().getCiudad())
                .contactoNomOrigen(env.getDirOrigen().getContactoNom())
                .contactoTlfOrigen(env.getDirOrigen().getContactoTlf())

                .direccionDestino(env.getDirDestino().getDireccion())
                .ciudadDestino(env.getDirDestino().getCiudad())
                .contactoNomDestino(env.getDirDestino().getContactoNom())
                .contactoTlfDestino(env.getDirDestino().getContactoTlf())
                .build();
    }
}
