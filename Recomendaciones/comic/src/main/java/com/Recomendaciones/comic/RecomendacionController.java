package com.comics.comic.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.comics.comic.model.Recomendacion;
import com.comics.comic.service.RecomendacionService;

import java.util.List;

@RestController
@RequestMapping("/recomendaciones")
public class RecomendacionController {

    @Autowired
    private RecomendacionService service;

    @GetMapping
    public List<Recomendacion> listar() {
        return service.listar();
    }

    @PostMapping
    public Recomendacion guardar(@RequestBody Recomendacion recomendacion){
        return service.guardar(recomendacion);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Recomendacion> buscar(@PathVariable Long id){
        Recomendacion recomendacion = service.buscarPorId(id);

        if (recomendacion == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(recomendacion);
    }

    @GetMapping("/genero/{genero}")
    public List<Recomendacion> porGenero(@PathVariable String genero){
        return servie.listar().stream()
                .filter(r -> r.getRecomendacionGenero().equalsIgnoreCase(genero))
                .toList();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}