package com.comics.comic.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.comics.comic.model.Recomendacion;

public interface RecomendacionRepository extends JpaRepository<Recomendacion, Long>{
}