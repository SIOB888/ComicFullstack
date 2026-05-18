package com.cantidad.comic.service;

import org.springframework.beans.factory.annotationAutowired;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cantidad.comic.model.Cantidad;
import com.cantidad.comic.repository.CantidadRepository;

import java.util.List;

@Service
public class CantidadService {

    @Autowired
    private CantidadRepository repository;

    public List<Cantidad> listar(){
        return repository.findAll();
    }

    public Cantidad guardar(Cantidad cantidad){

        int restantes = cantidad.getCantidadComics() - cantidad.getComicsVendidos();
        cantidad.setComicsQueQuedan(restantes);

        return repository.save(cantidad);
    }

    public Cantidad buscarPorId(Long id){
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Long id){
        repository.deleteById(id);
    } 
}