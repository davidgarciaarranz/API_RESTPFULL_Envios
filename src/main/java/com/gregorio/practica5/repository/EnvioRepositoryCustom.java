package com.gregorio.practica5.repository;

import java.util.List;

import com.gregorio.practica5.dto.BusquedaDeEnvioDto;
import com.gregorio.practica5.entity.PeticionEnvio;

public interface EnvioRepositoryCustom {
    List<PeticionEnvio> buscar(BusquedaDeEnvioDto filtro);
}
