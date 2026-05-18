package com.cantidad.comic.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.cantidad.comic.model.Cantidad;
import com.cantidad.comic.service.CantidadService;

import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/cantidad")
public class CantidadController {

    @Autowired
    private CantidadService service;

    @GetMapping
    public List<Cantidad> listar() {
        return service.listar();
    }

    @PostMapping
    public Cantidad guardar(@RequestBody Cantidad cantidad){
        return service.guardar(cantidad);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cantidad> buscar(@PathVariable Long id){
        Cantidad cantidad = service.buscarPorId(id);
        if (cantidad == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cantidad);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    } 
}