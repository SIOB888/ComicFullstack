package com.comic.analisis.dto;

public class AnalisisResponseDTO {

    private Long id;

    private String categoria;

    private int totalVentas;

    private double ganancias;

    public AnalisisResponseDTO() {
    }

    public AnalisisResponseDTO(Long id, String categoria, int totalVentas, double ganancias) {
        this.id = id;
        this.categoria = categoria;
        this.totalVentas = totalVentas;
        this.ganancias = ganancias;
    }

    public Long getId() {
        return id;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getTotalVentas() {
        return totalVentas;
    }

    public double getGanancias() {
        return ganancias;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setTotalVentas(int totalVentas) {
        this.totalVentas = totalVentas;
    }

    public void setGanancias(double ganancias) {
        this.ganancias = ganancias;
    }
}