package com.mycompany.hollywood.patrones.comportamiento.strategy;

import com.mycompany.hollywood.model.Pelicula;

import java.util.Comparator;
import java.util.List;

/** Estrategia concreta: de mayor a menor recaudación. */
public class OrdenarPorRecaudacion implements EstrategiaDeOrdenacion {

    @Override
    public List<Pelicula> ordenar(List<Pelicula> listaDePeliculas) {
        return listaDePeliculas.stream()
                .sorted(Comparator.comparingLong(Pelicula::recaudacionEnDolares).reversed())
                .toList();
    }
}
