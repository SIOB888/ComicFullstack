package com.cantidad.comic.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cantidad.comic.model.Cantidad;


public interface CantidadRepository extends JpaRepository<Cantidad, Long> {
}
