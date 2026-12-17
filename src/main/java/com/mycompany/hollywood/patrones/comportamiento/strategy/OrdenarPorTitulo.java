package com.mycompany.hollywood.patrones.comportamiento.strategy;

import com.mycompany.hollywood.model.Pelicula;

import java.util.Comparator;
import java.util.List;

/** Estrategia concreta: orden alfabético por título. */
public class OrdenarPorTitulo implements EstrategiaDeOrdenacion {

    @Override
    public List<Pelicula> ordenar(List<Pelicula> listaDePeliculas) {
        return listaDePeliculas.stream()
                .sorted(Comparator.comparing(Pelicula::titulo))
                .toList();
    }
}
