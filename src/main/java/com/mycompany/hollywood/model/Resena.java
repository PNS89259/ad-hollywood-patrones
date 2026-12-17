package com.mycompany.hollywood.model;

/** Opinión de un crítico sobre una película (relación 1:N con {@link Pelicula}). */
public record Resena(Pelicula pelicula, String nombreDelCritico, int puntuacionSobreDiez, String comentario) {
}
