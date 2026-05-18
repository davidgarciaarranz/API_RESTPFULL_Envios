package com.gregorio.practica5.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gregorio.practica5.dto.PeticionEnvioDto;
import com.gregorio.practica5.entity.PeticionEnvio;
import com.gregorio.practica5.mapper.MapperSolicitudDto;
import com.gregorio.practica5.repository.EnvioRepository;

@Service
public class EnvioServiceImpl implements EnvioService {

    @Autowired
    private EnvioRepository repo;

    @Autowired
    private MapperSolicitudDto mapper;

    @Override
    public List<PeticionEnvioDto> findAllPedidos() {
        return repo.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public String hacerPedido(PeticionEnvioDto pedido) {
        // genera codigo
        String codigo;
        do {
            codigo = UUID.randomUUID().toString();
        } while (repo.existeCodigo(codigo));// codigo libre

        // dto -> entity
        // guardar
        PeticionEnvio pd;
        // return codigo
        // TODO Auto-generated method stub
        return codigo;
    }

}
