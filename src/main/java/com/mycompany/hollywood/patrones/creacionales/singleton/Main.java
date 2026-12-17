package com.mycompany.hollywood.patrones.creacionales.singleton;

import com.mycompany.hollywood.model.Director;
import com.mycompany.hollywood.model.Pelicula;

import java.util.List;

/** Compara dos módulos con y sin Singleton. */
public class Main {

    public static void main(String[] argumentosDeLaLinea) {
        System.out.println("=== SIN PATRÓN: cada módulo crea su propio catálogo ===");
        CatalogoSinSingleton catalogoDelModuloDeAltas = new CatalogoSinSingleton();
        CatalogoSinSingleton catalogoDelModuloDeConsultas = new CatalogoSinSingleton();

        catalogoDelModuloDeAltas.registrarPelicula(crearPeliculaDeEjemplo());
        System.out.println("Películas que ve el módulo de altas: "
                + catalogoDelModuloDeAltas.obtenerPeliculas().size());
        System.out.println("Películas que ve el módulo de consultas: "
                + catalogoDelModuloDeConsultas.obtenerPeliculas().size());
        System.out.println("¿Son el mismo objeto? "
                + (catalogoDelModuloDeAltas == catalogoDelModuloDeConsultas));

        System.out.println();
        System.out.println("=== CON SINGLETON: todos piden la misma instancia ===");
        CatalogoDePeliculas catalogoDelModuloDeAltasConSingleton = CatalogoDePeliculas.obtenerInstancia();
        CatalogoDePeliculas catalogoDelModuloDeConsultasConSingleton = CatalogoDePeliculas.obtenerInstancia();

        catalogoDelModuloDeAltasConSingleton.registrarPelicula(crearPeliculaDeEjemplo());
        System.out.println("Películas que ve el módulo de altas: "
                + catalogoDelModuloDeAltasConSingleton.obtenerPeliculas().size());
        System.out.println("Películas que ve el módulo de consultas: "
                + catalogoDelModuloDeConsultasConSingleton.obtenerPeliculas().size());
        System.out.println("¿Son el mismo objeto? "
                + (catalogoDelModuloDeAltasConSingleton == catalogoDelModuloDeConsultasConSingleton));
    }

    private static Pelicula crearPeliculaDeEjemplo() {
        Director lanaWachowski = new Director("Lana Wachowski", "Estados Unidos");
        return new Pelicula("Matrix", 1999, lanaWachowski, 136, 467_000_000L, List.of("Keanu Reeves"));
    }
}
