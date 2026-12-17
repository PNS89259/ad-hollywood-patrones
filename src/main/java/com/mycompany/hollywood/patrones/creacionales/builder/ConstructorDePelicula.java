package com.mycompany.hollywood.patrones.creacionales.builder;

import com.mycompany.hollywood.model.Director;
import com.mycompany.hollywood.model.Pelicula;

import java.util.ArrayList;
import java.util.List;

/** Builder: construye una película paso a paso, con llamadas encadenadas y validación final. */
public class ConstructorDePelicula {

    private String titulo;
    private int anioDeEstreno;
    private Director director;
    private int duracionEnMinutos;
    private long recaudacionEnDolares;
    private final List<String> listaDeActores = new ArrayList<>();

    // Cada método devuelve "this" para poder encadenar las llamadas.
    public ConstructorDePelicula conTitulo(String titulo) {
        this.titulo = titulo;
        return this;
    }

    public ConstructorDePelicula conAnioDeEstreno(int anioDeEstreno) {
        this.anioDeEstreno = anioDeEstreno;
        return this;
    }

    public ConstructorDePelicula dirigidaPor(Director director) {
        this.director = director;
        return this;
    }

    public ConstructorDePelicula conDuracionEnMinutos(int duracionEnMinutos) {
        this.duracionEnMinutos = duracionEnMinutos;
        return this;
    }

    public ConstructorDePelicula conRecaudacionEnDolares(long recaudacionEnDolares) {
        this.recaudacionEnDolares = recaudacionEnDolares;
        return this;
    }

    public ConstructorDePelicula conActor(String nombreDelActor) {
        this.listaDeActores.add(nombreDelActor);
        return this;
    }

    /** Entrega la película; falla si faltan los datos obligatorios. */
    public Pelicula construir() {
        if (titulo == null || director == null) {
            throw new IllegalStateException("Faltan datos obligatorios: título y director");
        }
        return new Pelicula(titulo, anioDeEstreno, director, duracionEnMinutos,
                recaudacionEnDolares, List.copyOf(listaDeActores));
    }
}
