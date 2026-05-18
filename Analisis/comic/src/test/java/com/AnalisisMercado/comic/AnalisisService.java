package com.AnalisisMercado.comic.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.analisis.comic.model.Analisis;
import com.analisis.comic.repository.AnalisisRepository;
import java.util.List;

@Service
public class AnalisisService {
    @Autowired
    private AnalisisRepository repository;

    public AnalisisResultado calcularViabilidad(Long comicId) {
        // jcomparativa de precios históricos vs actuales
        List<ComicTendencia> tendencias = repository.findAll();
        
        return new AnalisisResultado("Alta Demanda", 85.0);
    }
}

//idea de mercado: si se busca mucho y queda poco, sugerir aumneto de precio.