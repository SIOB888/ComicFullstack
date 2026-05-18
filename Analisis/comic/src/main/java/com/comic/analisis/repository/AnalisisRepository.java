package com.comic.analisis.repository;

import com.comic.analisis.model.Analisis;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AnalisisRepository extends JpaRepository<Analisis, Long> {
}