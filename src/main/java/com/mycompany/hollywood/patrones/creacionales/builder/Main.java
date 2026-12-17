package com.mycompany.hollywood.patrones.creacionales.builder;

import com.mycompany.hollywood.model.Director;
import com.mycompany.hollywood.model.Pelicula;

import java.util.List;

/** Crea la misma película con el constructor largo y con el Builder. */
public class Main {

    public static void main(String[] argumentosDeLaLinea) {
        Director quentinTarantino = new Director("Quentin Tarantino", "Estados Unidos");

        System.out.println("=== SIN PATRÓN: constructor con seis parámetros posicionales ===");
        Pelicula peliculaSinBuilder = new Pelicula("Kill Bill: Volumen 2", 2004, quentinTarantino,
                137, 152_000_000L, // dos números seguidos: fácil intercambiarlos sin darse cuenta
                List.of("Uma Thurman", "David Carradine"));
        mostrarPelicula(peliculaSinBuilder);

        System.out.println();
        System.out.println("=== CON BUILDER: cada dato indica qué es ===");
        Pelicula peliculaConBuilder = new ConstructorDePelicula()
                .conTitulo("Kill Bill: Volumen 2")
                .conAnioDeEstreno(2004)
                .dirigidaPor(quentinTarantino)
                .conDuracionEnMinutos(137)
                .conRecaudacionEnDolares(152_000_000L)
                .conActor("Uma Thurman")
                .conActor("David Carradine")
                .construir();
        mostrarPelicula(peliculaConBuilder);

        System.out.println();
        System.out.println("=== VALIDACIÓN: película sin director ===");
        try {
            new ConstructorDePelicula().conTitulo("Película incompleta").construir();
        } catch (IllegalStateException excepcionDeDatosIncompletos) {
            System.out.println("Error controlado: " + excepcionDeDatosIncompletos.getMessage());
        }
    }

    private static void mostrarPelicula(Pelicula peliculaAMostrar) {
        System.out.println(peliculaAMostrar.titulo() + " (" + peliculaAMostrar.anioDeEstreno() + ")"
                + " | director: " + peliculaAMostrar.director().nombreCompleto()
                + " | " + peliculaAMostrar.duracionEnMinutos() + " min"
                + " | actores: " + peliculaAMostrar.listaDeActores().size());
    }
}
