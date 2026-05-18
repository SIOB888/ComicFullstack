package com.comic.analisis.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class AnalisisRequestDTO {

    @NotBlank(message = "La categoria es obligatoria")
    private String categoria;

    @Min(value = 0, message = "Las ventas no pueden ser negativas")
    private int totalVentas;

    @Min(value = 0, message = "Las ganancias no pueden ser negativas")
    private double ganancias;

    public String getCategoria() {
        return categoria;
    }

    public int getTotalVentas() {
        return totalVentas;
    }

    public double getGanancias() {
        return ganancias;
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