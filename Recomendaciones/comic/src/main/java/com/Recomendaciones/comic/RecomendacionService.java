package com.comics.comic.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.comics.comic.model.Recomendacion;
import com.comics.comic.repository.RecomendacionRepository;

@Service
public class RecomendacionService {

    @Autowired
    private RecomendacionRepository repository;

    public List<Recomendacion> listar(){
        return repository.findAll();
    }

    public Recomendacion guardar(Recomendacion recomendacion){

        if(recomendacion.getRecomendacionEdad() < 0){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La Edad No puede ser Negativa");
        }

        if (recomendacion.getRecomendacionGenero() ==  null ||
            recomendacion.getRecomendacionGenero().isEmpty()){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El genero es Obligatorio");
            }
        
        return repository.save(recomendacion);

    }

    public Recomendacion buscarPorId(Long id){
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Long id){
        repository.deleteById(id);
    } 
}