package com.mycompany.hollywood.patrones.creacionales.singleton;

import com.mycompany.hollywood.model.Director;
import com.mycompany.hollywood.model.Pelicula;

import java.util.ArrayList;
import java.util.List;

/** Singleton: una única instancia del catálogo, compartida por todo el programa. */
public class CatalogoDePeliculas {

    /** Guarda la única instancia; es null hasta que alguien la pide. */
    private static CatalogoDePeliculas instanciaUnica;

    private final List<Pelicula> listaDePeliculasEnMemoria = new ArrayList<>();

    /** Constructor privado: fuera de la clase no se puede hacer "new". */
    private CatalogoDePeliculas() {
        Director christopherNolan = new Director("Christopher Nolan", "Reino Unido");
        listaDePeliculasEnMemoria.add(
                new Pelicula("Origen", 2010, christopherNolan, 148, 836_000_000L, List.of("Leonardo DiCaprio")));
        listaDePeliculasEnMemoria.add(
                new Pelicula("Interstellar", 2014, christopherNolan, 169, 773_000_000L, List.of("Matthew McConaughey")));
        listaDePeliculasEnMemoria.add(
                new Pelicula("Memento", 2000, christopherNolan, 113, 40_000_000L, List.of("Guy Pearce")));
        System.out.println("  [CatalogoDePeliculas] Catálogo creado con "
                + listaDePeliculasEnMemoria.size() + " películas");
    }

    /** Crea la instancia la primera vez; "synchronized" evita duplicados si hay varios hilos. */
    public static synchronized CatalogoDePeliculas obtenerInstancia() {
        if (instanciaUnica == null) {
            instanciaUnica = new CatalogoDePeliculas();
        }
        return instanciaUnica;
    }

    public void registrarPelicula(Pelicula peliculaNueva) {
        listaDePeliculasEnMemoria.add(peliculaNueva);
    }

    public List<Pelicula> obtenerPeliculas() {
        return List.copyOf(listaDePeliculasEnMemoria);
    }
}
