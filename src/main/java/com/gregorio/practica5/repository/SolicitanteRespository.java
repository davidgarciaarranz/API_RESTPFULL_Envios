package com.gregorio.practica5.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gregorio.practica5.entity.Solicitante;

@Repository
public interface SolicitanteRespository extends JpaRepository<Solicitante, Long> {
    // para comprobar por dni
    Optional<Solicitante> findByDni(String dni);
}
