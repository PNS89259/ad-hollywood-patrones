package com.mycompany.hollywood.patrones.comportamiento.strategy;

import com.mycompany.hollywood.model.Pelicula;

import java.util.List;

/** Strategy: contrato común de todos los criterios de ordenación. */
public interface EstrategiaDeOrdenacion {

    /** Devuelve una lista nueva ordenada; no modifica la original. */
    List<Pelicula> ordenar(List<Pelicula> listaDePeliculas);
}
