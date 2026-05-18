package com.comics.comic.model;

import jakarta.persistence.*;

@Entity
@Table(name = "recomendacion")
public class Recomendacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int recomendacionEdad;
    private String recomendacionGenero;
    private String recomendacionElMasPopular;
    private String recomendacionAutor;
    private String recomendacionLoQueNosQueda;
    private String noRecomiendo;

    @ManyToOne
    @joinColumn(name = "comic_id")
    private Comic comic;

    public Recomendacion(){
    }

    public Recomendacion(int recomendacionEdad, String recomendacionGenero, String recomendacionElMasPopular, String recomendacionAutor, String recomendacionLoQueNosQueda, String noRecomiendo){
        this.recomendacionEdad = recomendacionEdad;
        this.recomendacionGenero = recomendacionGenero;
        this.recomendacionElMasPopular = recomendacionElMasPopular;
        this.recomendacionAutor = recomendacionAutor;
        this.recomendacionLoQueNosQueda = recomendacionLoQueNosQueda;
        this.noRecomiendo = noRecomiendo;
    }

    public int getRecomendacionEdad(){
        return recomendacionEdad;
    }

    public void setRecomendacionEdad(int recomendacionEdad){
        this.recomendacionEdad = recomendacionEdad;
    }

    public String getRecomendacionGenero(){
        return recomendacionGenero;
    }

    public void setRecomendacionGenero(String recomendacionGenero){
        this.recomendacionGenero = recomendacionGenero;
    }

    public String getRecomendacionElMasPopular(){
        return recomendacionElMasPopular;
    }

    public void setRecomendacionElMasPopular(String recomendacionElMasPopular){
        this.recomendacionElMasPopular = recomendacionElMasPopular;
    }

    public String getRecomendacionAutor(){
        return recomendacionAutor;
    }

    public void setRecomendacionAutor(String recomendacionAutor){
        this.recomendacionAutor = recomendacionAutor;
    }

    public String getRecomendacionLoQueNosQueda(){
        return recomendacionLoQueNosQueda;
    }

    public void setRecomendacionLoQueNosQueda(String recomendacionLoQueNosQueda){
        this.recomendacionLoQueNosQueda =recomendacionLoQueNosQueda;
    }

    public String getNoRecomiendo(){
        return noRecomiendo;
    }

    public void setNoRecomiendo(String noRecomiendo){
        this.noRecomiendo =noRecomiendo;
    }
}