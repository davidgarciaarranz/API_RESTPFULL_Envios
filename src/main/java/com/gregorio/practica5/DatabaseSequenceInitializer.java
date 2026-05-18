package com.gregorio.practica5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DatabaseSequenceInitializer {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @EventListener(ApplicationReadyEvent.class)
    public void synchronizeSequences() {
        try {
            jdbcTemplate.execute("ALTER TABLE PETICION_ENVIO ALTER COLUMN ID RESTART WITH (SELECT COALESCE(MAX(ID), 0) + 1 FROM PETICION_ENVIO)");
            jdbcTemplate.execute("ALTER TABLE UBICACION ALTER COLUMN ID RESTART WITH (SELECT COALESCE(MAX(ID), 0) + 1 FROM UBICACION)");
            jdbcTemplate.execute("ALTER TABLE SOLICITANTE ALTER COLUMN ID RESTART WITH (SELECT COALESCE(MAX(ID), 0) + 1 FROM SOLICITANTE)");
            System.out.println(">>> [H2 Sequence Sync] H2 primary key sequences synchronized successfully!");
        } catch (Exception e) {
            System.err.println(">>> [H2 Sequence Sync] Failed to synchronize sequences: " + e.getMessage());
        }
    }
}
