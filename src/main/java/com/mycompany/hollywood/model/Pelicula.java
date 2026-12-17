package com.mycompany.hollywood.model;

import java.util.List;

/** Película con su director (relación 1:N) y la lista de nombres de sus actores. */
public record Pelicula(
        String titulo,
        int anioDeEstreno,
        Director director,
        int duracionEnMinutos,
        long recaudacionEnDolares,
        List<String> listaDeActores) {
}
