package com.gregorio.practica5.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gregorio.practica5.dto.BusquedaDeEnvioDto;
import com.gregorio.practica5.dto.EnvioDto;
import com.gregorio.practica5.dto.UbicacionDto;
import com.gregorio.practica5.service.EnvioService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api")
public class EnvioController {

    private final EnvioService service;

    public EnvioController(EnvioService service) {
        this.service = service;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<EnvioDto>> listaEnvios() {
        return ResponseEntity.ok(service.findAllPedidos());
    }

    @PostMapping("/hacerPedido")
    public ResponseEntity<String> hacerPedido(@Valid @RequestBody EnvioDto entity) {
        String codigo = service.hacerPedido(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(codigo);
    }

    @PutMapping("/{codigo}/destino")
    public ResponseEntity<EnvioDto> actualizarDestino(@PathVariable String codigo,
            @RequestBody @Valid UbicacionDto dto) {
        return ResponseEntity.ok(service.actualizarDestino(codigo, dto));
    }

    @DeleteMapping("/borrarPedido/{codigo}")
    public ResponseEntity<Void> borrarPedido(@PathVariable String codigo) {
        service.borrarPedido(codigo);
        return ResponseEntity.noContent().build();
    }

    // FIND WITH FILTER
    @GetMapping("/pedidoFiltrado")
    public ResponseEntity<List<EnvioDto>> getEnvios(
            @RequestParam(required = false) String dniSolicitante,
            @RequestParam(required = false) String nombreSolicitante,
            @RequestParam(required = false) String telefonoOrigen,
            @RequestParam(required = false) String telefonoDestino,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fechaDesde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fechaHasta) {

        BusquedaDeEnvioDto filtro = BusquedaDeEnvioDto.builder()
                .dniSolicitante(dniSolicitante)
                .nombreSolicitante(nombreSolicitante)
                .telefonoOrigen(telefonoOrigen)
                .telefonoDestino(telefonoDestino)
                .fechaDesde(fechaDesde)
                .fechaHasta(fechaHasta)
                .build();

        return ResponseEntity.ok(service.getEnvios(filtro));
    }
}
