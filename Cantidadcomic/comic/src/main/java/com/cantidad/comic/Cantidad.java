package com.cantidad.comic.model;

import jakarta.persistence.*;
import com.comics.comic.model.Comic;

@Entity
@Table(name = "cantidad")
public class Cantidad {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int cantidadComics;
    private int comicsVendidos;
    private int comicsQueQuedan;

    @ManytoOne
    @JoinColumn(name = "comic_id")
    private Comic comic;

    public Cantidad(){
    }
    
    public Cantidad(int cantidadComics, int comicsVendidos, int comicsQueQuedan){
        this.cantidadComics = cantidadComics;
        this.comicsVendidos = comicsVendidos;
        this.comicsQueQuedan =comicsQueQuedan;
    }

    public int getCantidadComics(){ 
        return cantidadComics; 
    }

    public void setCantidadComics(int cantidadComics){
        this.cantidadComics = cantidadComics; 
    }

    public int getComicsVendidos(){
        return comicsVendidos;
    }

    public void setComicsVendidos(int comicsVendidos){
        this.comicsVendidos = comicsVendidos;
    }

    public int getComicsQueQuedan(){
        return comicsQueQuedan;
    }

    public void setComicsQueQuedan(int comicsQueQuedan){
        this.comicsQueQuedan = comicsQueQuedan;
    }
}