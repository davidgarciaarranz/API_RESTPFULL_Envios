package com.gregorio.practica5.entity;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Table(name = "PETICION_ENVIO")
@Entity
public class PeticionEnvio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "codigo_envio", nullable = false, unique = true, updatable = false)
    private String codigoEnvio;

    @Column(nullable = false)
    private LocalDateTime creacion;

    @ManyToOne
    @JoinColumn(name = "solicitante_id", nullable = false)
    private Solicitante solicitante;

    // origen
    @ManyToOne
    @JoinColumn(name = "origen_id", nullable = false) // FK id de ub origen
    private Ubicacion dirOrigen;

    // destino
    @ManyToOne
    @JoinColumn(name = "destino_id", nullable = false) // FK id de ub destino
    private Ubicacion dirDestino;

    @Column(nullable = true)
    private String datosMercancia;
}
