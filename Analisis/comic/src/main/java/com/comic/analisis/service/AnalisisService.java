package com.comic.analisis.service;

import com.comic.analisis.dto.AnalisisRequestDTO;
import com.comic.analisis.dto.AnalisisResponseDTO;
import com.comic.analisis.model.Analisis;
import com.comic.analisis.repository.AnalisisRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AnalisisService {

    private static final Logger logger =
            LoggerFactory.getLogger(AnalisisService.class);

    private final AnalisisRepository analisisRepository;

    public AnalisisService(AnalisisRepository analisisRepository) {
        this.analisisRepository = analisisRepository;
    }

    public List<AnalisisResponseDTO> listar() {

        logger.info("Listando análisis");

        return analisisRepository.findAll()
                .stream()
                .map(this::convertirDTO)
                .collect(Collectors.toList());
    }

    public AnalisisResponseDTO buscarPorId(Long id) {

        Analisis analisis = analisisRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Análisis no encontrado"));

        return convertirDTO(analisis);
    }

    public AnalisisResponseDTO guardar(AnalisisRequestDTO dto) {

        logger.info("Guardando análisis");

        Analisis analisis = new Analisis();

        analisis.setCategoria(dto.getCategoria());
        analisis.setTotalVentas(dto.getTotalVentas());
        analisis.setGanancias(dto.getGanancias());

        Analisis guardado = analisisRepository.save(analisis);

        logger.info("Análisis guardado correctamente");

        return convertirDTO(guardado);
    }

    public void eliminar(Long id) {

        logger.info("Eliminando análisis");

        analisisRepository.deleteById(id);
    }

    private AnalisisResponseDTO convertirDTO(Analisis analisis) {

        return new AnalisisResponseDTO(
                analisis.getId(),
                analisis.getCategoria(),
                analisis.getTotalVentas(),
                analisis.getGanancias()
        );
    }
}