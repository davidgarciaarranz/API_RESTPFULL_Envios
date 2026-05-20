package com.gregorio.practica5.repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Repository;

import com.gregorio.practica5.dto.BusquedaDeEnvioDto;
import com.gregorio.practica5.entity.PeticionEnvio;
import com.gregorio.practica5.entity.Solicitante;
import com.gregorio.practica5.entity.Ubicacion;

import jakarta.persistence.criteria.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
public class EnvioRepositoryImpl implements EnvioRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<PeticionEnvio> buscar(BusquedaDeEnvioDto filtro) {
        try {
            final CriteriaBuilder cb = entityManager.getCriteriaBuilder();
            final Long contador = contar(cb, filtro);
            if (contador > 0) {
                return buscar(cb, filtro);
            }
        } catch (Exception ex) {
            log.error("Error al buscar envíos: ", ex);
        }
        return Collections.emptyList();
    }

    private Long contar(final CriteriaBuilder cb, final BusquedaDeEnvioDto filtro) {
        final CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        final Root<PeticionEnvio> root = cq.from(PeticionEnvio.class);
        cq.select(cb.count(root));

        final List<Predicate> predicates = crearFiltro(cb, root, filtro);
        cq.where(cb.and(predicates.toArray(new Predicate[0])));

        final Long contador = (Long) entityManager.createQuery(cq).getSingleResult();
        log.info("Contador envíos: {}", contador);
        return contador;
    }

    private List<PeticionEnvio> buscar(final CriteriaBuilder cb, final BusquedaDeEnvioDto filtro) {
        final CriteriaQuery<PeticionEnvio> cq = cb.createQuery(PeticionEnvio.class);
        final Root<PeticionEnvio> root = cq.from(PeticionEnvio.class);
        cq.select(root);

        final List<Predicate> predicates = crearFiltro(cb, root, filtro);
        cq.where(cb.and(predicates.toArray(new Predicate[0])));
        cq.orderBy(cb.asc(root.get("creacion")));

        final List<PeticionEnvio> resultados = entityManager.createQuery(cq).getResultList();
        log.info("Envíos encontrados: {}", resultados.size());
        return resultados;
    }

    private static List<Predicate> crearFiltro(final CriteriaBuilder cb,
            final Root<PeticionEnvio> root,
            final BusquedaDeEnvioDto filtro) {
        final List<Predicate> condiciones = new ArrayList<>();

        final Join<PeticionEnvio, Solicitante> joinSolicitante = root.join("solicitante", JoinType.LEFT);
        final Join<PeticionEnvio, Ubicacion> joinOrigen = root.join("dirOrigen", JoinType.LEFT);
        final Join<PeticionEnvio, Ubicacion> joinDestino = root.join("dirDestino", JoinType.LEFT);

        if (StringUtils.isNotEmpty(filtro.getDniSolicitante())) {
            condiciones.add(cb.equal(joinSolicitante.get("dni"), filtro.getDniSolicitante()));
        }

        if (StringUtils.isNotEmpty(filtro.getNombreSolicitante())) {
            condiciones.add(cb.like(
                    cb.lower(joinSolicitante.get("nombre")),
                    "%" + filtro.getNombreSolicitante().toLowerCase() + "%"));
        }

        if (StringUtils.isNotEmpty(filtro.getTelefonoOrigen())) {
            condiciones.add(cb.equal(joinOrigen.get("contactoTlf"), filtro.getTelefonoOrigen()));
        }

        if (StringUtils.isNotEmpty(filtro.getTelefonoDestino())) {
            condiciones.add(cb.equal(joinDestino.get("contactoTlf"), filtro.getTelefonoDestino()));
        }

        if (filtro.getFechaDesde() != null) {
            condiciones.add(cb.greaterThanOrEqualTo(root.get("creacion"), filtro.getFechaDesde()));
        }

        if (filtro.getFechaHasta() != null) {
            condiciones.add(cb.lessThanOrEqualTo(root.get("creacion"), filtro.getFechaHasta()));
        }

        return condiciones;
    }
}
