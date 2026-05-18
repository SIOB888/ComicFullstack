package com.AnalisisMercado.comic.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.analisis.comic.model.Analisis;
import com.analisis.comic.service.AnalisisService;
import java.util.List;

@RestController
@RequestMapping("/api/analisis")
public class AnalisisController {
    @Autowired
    private AnalisisService service;

    @GetMapping("/viabilidad/{id}")
    public ResponseEntity<AnalisisResultado> obtenerAnalisis(@PathVariable Long id) {
        return ResponseEntity.ok(service.calcularViabilidad(id));
    }
    @PostMapping("/guardar")
    public Analisis guardar(@RequestBody Analisis analisis) { return service.guardar(analisis); }

}