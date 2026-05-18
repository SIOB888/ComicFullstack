package com.comic.analisis.controller;

import com.comic.analisis.dto.AnalisisRequestDTO;
import com.comic.analisis.dto.AnalisisResponseDTO;
import com.comic.analisis.service.AnalisisService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/analisis")
public class AnalisisController {

    private final AnalisisService analisisService;

    public AnalisisController(AnalisisService analisisService) {
        this.analisisService = analisisService;
    }

    @GetMapping
    public ResponseEntity<List<AnalisisResponseDTO>> listar() {

        return ResponseEntity.ok(analisisService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {

        try {

            return ResponseEntity.ok(analisisService.buscarPorId(id));

        } catch (Exception e) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> guardar(
            @Valid @RequestBody AnalisisRequestDTO dto) {

        try {

            AnalisisResponseDTO analisis =
                    analisisService.guardar(dto);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(analisis);

        } catch (Exception e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {

        try {

            analisisService.eliminar(id);

            return ResponseEntity.ok("Análisis eliminado");

        } catch (Exception e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }
}