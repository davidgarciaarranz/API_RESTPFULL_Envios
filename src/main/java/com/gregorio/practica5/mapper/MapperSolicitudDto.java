package com.gregorio.practica5.mapper;

import org.springframework.stereotype.Component;

import com.gregorio.practica5.dto.EnvioDto;
import com.gregorio.practica5.dto.PeticionEnvioDto;
import com.gregorio.practica5.dto.SolicitanteDto;
import com.gregorio.practica5.dto.UbicacionDto;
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

    public EnvioDto toDTO(PeticionEnvio envio) {
        return EnvioDto.builder()
                .codigo(envio.getCodigoEnvio())
                .fechaCreacion(envio.getCreacion())
                .datosMercancia(envio.getDatosMercancia())

                .solicitante(SolicitanteDto.builder()
                        .dni(envio.getSolicitante().getDni())
                        .nombre(envio.getSolicitante().getNombre())
                        .tlf(envio.getSolicitante().getTelefono().toString())
                        .build())
                .origen(UbicacionDto.builder()
                        .direccion(envio.getDirOrigen().getDireccion())
                        .ciudad(envio.getDirOrigen().getCiudad())
                        .nomContacto(envio.getDirOrigen().getContactoNom())
                        .tlfcontacto(envio.getDirOrigen().getContactoTlf())
                        .build())
                .destino(UbicacionDto.builder()
                        .direccion(envio.getDirDestino().getDireccion())
                        .ciudad(envio.getDirDestino().getCiudad())
                        .nomContacto(envio.getDirDestino().getContactoNom())
                        .tlfcontacto(envio.getDirDestino().getContactoTlf())
                        .build())
                .build();
    }

    public PeticionEnvio toEntity(EnvioDto envio) {
        return PeticionEnvio.builder()
                .codigoEnvio(envio.getCodigo())
                .creacion(envio.getFechaCreacion())
                .datosMercancia(envio.getDatosMercancia())

                .solicitante(Solicitante.builder()
                        .dni(envio.getSolicitante().getDni())
                        .nombre(envio.getSolicitante().getNombre())
                        .telefono(envio.getSolicitante().getTlf())
                        .build())
                .dirOrigen(Ubicacion.builder()
                        .direccion(envio.getOrigen().getDireccion())
                        .ciudad(envio.getOrigen().getCiudad())
                        .contactoNom(envio.getOrigen().getNomContacto())
                        .contactoTlf(envio.getOrigen().getTlfcontacto())
                        .build())
                .dirDestino(Ubicacion.builder()
                        .direccion(envio.getDestino().getDireccion())
                        .ciudad(envio.getDestino().getCiudad())
                        .contactoNom(envio.getDestino().getNomContacto())
                        .contactoTlf(envio.getDestino().getTlfcontacto())
                        .build())
                .build();
    }
}
