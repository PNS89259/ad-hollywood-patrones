package com.mycompany.hollywood.patrones.comportamiento.strategy;

import com.mycompany.hollywood.model.Pelicula;

import java.util.Comparator;
import java.util.List;

/** Estrategia concreta: de la más antigua a la más reciente. */
public class OrdenarPorAnioDeEstreno implements EstrategiaDeOrdenacion {

    @Override
    public List<Pelicula> ordenar(List<Pelicula> listaDePeliculas) {
        return listaDePeliculas.stream()
                .sorted(Comparator.comparingInt(Pelicula::anioDeEstreno))
                .toList();
    }
}
