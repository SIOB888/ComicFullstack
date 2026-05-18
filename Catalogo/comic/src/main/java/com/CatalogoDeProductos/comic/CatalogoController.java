package com.comics.comic.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.comics.comic.model.Catalogo;
import com.comics.comic.service.CatalogoService;

@RestController
@RequestMapping("/catalogo")
public class CatalogoController {
    
    @Autowired
    private CatalogoService service;

    @GetMapping
    public List<Catalogo> listar(){
        return service.listar();
    }

    @PostMapping
    public Catalogo guardar(@RequestBody Catalogo catalogo){
        return service.guardar(catalogo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Catalogo> buscar(@PathVariable Long id){
        Catalogo catalogo = service.buscarPorId(id);

        if (catalogo == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(catalogo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}