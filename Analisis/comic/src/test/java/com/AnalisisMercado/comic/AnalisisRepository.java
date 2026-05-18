package com.AnalisisMercado.comic.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.analisis.comic.model.Analisis;

@Repository
public interface AnalisisRepository extends JpaRepository<ComicTendencia, Long> {
    // Busca comics que han subido de precio un porcentaje X
    List<ComicTendencia> findByPorcentajeCrecimientoGreaterThan(Double porcentaje);
}