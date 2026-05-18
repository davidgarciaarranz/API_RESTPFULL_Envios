package com.gregorio.practica5.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.gregorio.practica5.dto.PeticionEnvioDto;

@Service
public interface EnvioService {

    // encontrar todos
    List<PeticionEnvioDto> findAllPedidos();

    // hacer pedd
    String hacerPedido(PeticionEnvioDto pedido);

}
