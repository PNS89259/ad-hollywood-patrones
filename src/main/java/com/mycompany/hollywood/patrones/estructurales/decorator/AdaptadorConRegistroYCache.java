package com.mycompany.hollywood.patrones.estructurales.decorator;

import com.mycompany.hollywood.model.Pelicula;
import com.mycompany.hollywood.patrones.estructurales.adapter.AdaptadorDeCatalogoCsv;
import com.mycompany.hollywood.patrones.estructurales.adapter.CatalogoExternoCsv;

import java.util.List;

/** Problema: una subclase por cada combinación de funciones (aquí registro + caché). */
public class AdaptadorConRegistroYCache extends AdaptadorDeCatalogoCsv {

    private List<Pelicula> listaEnCache;

    public AdaptadorConRegistroYCache(CatalogoExternoCsv catalogoExterno) {
        super(catalogoExterno);
    }

    @Override
    public List<Pelicula> obtenerPeliculas() {
        System.out.println("[REGISTRO] se piden las películas");
        if (listaEnCache == null) {
            listaEnCache = super.obtenerPeliculas();
        }
        return listaEnCache;
    }
}
