package com.gregorio.practica5.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gregorio.practica5.dto.EnvioDto;
import com.gregorio.practica5.dto.BusquedaDeEnvioDto;
import com.gregorio.practica5.dto.UbicacionDto;
import com.gregorio.practica5.entity.PeticionEnvio;
import com.gregorio.practica5.entity.Ubicacion;
import com.gregorio.practica5.mapper.MapperSolicitudDto;
import com.gregorio.practica5.repository.EnvioRepository;
import com.gregorio.practica5.repository.SolicitanteRespository;

@Service
public class EnvioServiceImpl implements EnvioService {

    @Autowired
    private EnvioRepository repo;

    @Autowired
    private MapperSolicitudDto mapper;

    @Autowired
    private SolicitanteRespository solicitanteRepo;

    @Override
    public List<EnvioDto> findAllPedidos() {
        return repo.findAll()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    @Override
    public List<EnvioDto> getEnvios(BusquedaDeEnvioDto filtro) {
        return repo.buscar(filtro)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    @Override
    public String hacerPedido(EnvioDto pedido) {
        // 1. Mapeamos el DTO a la Entidad
        PeticionEnvio envio = mapper.toEntity(pedido);

        // 2. Generamos código único y fecha de creación
        envio.setCodigoEnvio(UUID.randomUUID().toString());
        envio.setCreacion(LocalDateTime.now());

        // 3. Evitamos duplicar solicitantes buscando si ya existe el DNI
        solicitanteRepo.findByDni(pedido.getSolicitante().getDni())
                .ifPresent(envio::setSolicitante);

        // 4. Guardamos todo de golpe
        repo.save(envio);
        return envio.getCodigoEnvio();
    }

    @Override
    public EnvioDto actualizarDestino(String codigo, UbicacionDto dto) {
        // buscamos envio
        PeticionEnvio envio = repo.findByCodigoEnvio(codigo)
                .orElseThrow(() -> new RuntimeException("Envío no encontrado: " + codigo));
        // Si existe, actualizamos sus campos de destino
        Ubicacion destino = envio.getDirDestino();
        destino.setDireccion(dto.getDireccion());
        destino.setCiudad(dto.getCiudad());
        destino.setContactoNom(dto.getNomContacto());
        destino.setContactoTlf(dto.getTlfcontacto());

        repo.save(envio);
        return mapper.toDTO(envio);
    }

    @Override
    public void borrarPedido(String codigo) {
        if (repo.existsByCodigoEnvio(codigo)) {
            PeticionEnvio envio = repo.findByCodigoEnvio(codigo)
                    .orElseThrow(() -> new RuntimeException("Envío no encontrado"));
            repo.delete(envio);
        }
    }
}
