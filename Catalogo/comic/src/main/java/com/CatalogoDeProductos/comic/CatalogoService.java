package com.comics.comic.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.streotype.Service;
import com.comics.comic.model.Catalogo;
import com.comics.comic.repository.CatalogoRepository;

import java.util.List;

@Service
public class CatalogoService {

    @Autowired
    private CatalogoRepository repository;

    public List<Catalogo> listar(){
        return repository.findAll();
    }

    public Catalogo guardar(Catalogo catalogo){

        if(catalogo.getAnioCatalogoComic() < 1900){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El año no es Válido");
        }

        return repository.save(catalogo);
    }

    public Catalogo buscarPorId(Long id){
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Long id){
        repository.deleteById(id);
    } 
}