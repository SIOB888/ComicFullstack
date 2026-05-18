package com.comics.comic.model;

import jakarta.persistence.*;

@Entity
@Table(name = "catalogo")
public class Catalogo{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String generoCatalogoComic;
    private String tamanioCatalogoComic;
    private String edadApropiadaCatalogoComic;
    private int anioCatalogoComic;
    private int cantidadCatalogoComic;

    @ManyToOne
    @JoinColumn(name = "comic_id")
    private Comic comic;

    public Catalogo(){
    }

    public Catalogo(String generoCatalogoComic, String tamanioCatalogoComic, String edadApropiadaCatalogoComic, int anioCatalogoComic, int cantidadCatalogoComic){
        this.generoCatalogoComic = generoCatalogoComic;
        this.tamanioCatalogoComic = tamanioCatalogoComic;
        this.edadApropiadaCatalogoComic = edadApropiadaCatalogoComic;
        this.anioCatalogoComic = anioCatalogoComic;
        this.cantidadCatalogoComic = cantidadCatalogoComic;
    }

    public String getGeneroCatalogoComic(){
        return generoCatalogoComic;
    }

    public void setGeneroCatalogoComic(String generoCatalogoComic){
        this.generoCatalogoComic = generoCatalogoComic;
    }

    public String getTamanioCatalogoComic(){
        return tamanioCatalogoComic;
    }

    public void setTamanioCatalogoComic(String tamanioCatalogoComic){
        this.tamanioCatalogoComic = tamanioCatalogoComic;
    }

    public String getEdadApropiadaCatalogoComic(){
        return edadApropiadaCatalogoComic;
    }

    public void setEdadApropiadaCatalogoComic(String edadApropiadaCatalogoComic){
        this.edadApropiadaCatalogoComic = edadApropiadaCatalogoComic;
    }

    public int getAnioCatalogoComic(){
        return anioCatalogoComic;
    }

    public void setAnioCatalogoComic(int anioCatalogoComic){
        this.anioCatalogoComic = anioCatalogoComic;
    }

    public int getCantidadCatalogoComic(){
        return cantidadCatalogoComic;
    }

    public void setCantidadCatalogoComic(int cantidadCatalogoComic){
        this.cantidadCatalogoComic = cantidadCatalogoComic;
    }
}