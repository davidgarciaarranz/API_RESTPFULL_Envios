package com.gregorio.practica5.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.gregorio.practica5.entity.PeticionEnvio;

@Repository
public interface EnvioRepository extends JpaRepository<PeticionEnvio, Long>, EnvioRepositoryCustom {
    // findall, put, delete, finfid...
    Optional<PeticionEnvio> findByCodigoEnvio(String codigoEnvio);

    boolean existsByCodigoEnvio(String codigoEnvio);
}
