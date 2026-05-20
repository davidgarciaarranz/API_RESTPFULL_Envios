package com.gregorio.practica5.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.gregorio.practica5.dto.EnvioDto;
import com.gregorio.practica5.dto.BusquedaDeEnvioDto;
import com.gregorio.practica5.dto.UbicacionDto;

@Service
public interface EnvioService {

    // encontrar todos
    List<EnvioDto> findAllPedidos();

    // hacer pedd
    String hacerPedido(EnvioDto pedido);

    EnvioDto actualizarDestino(String codigo, UbicacionDto dto);

    void borrarPedido(String codigo);

    List<EnvioDto> getEnvios(BusquedaDeEnvioDto filtro);
}
