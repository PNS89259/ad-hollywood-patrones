package com.mycompany.hollywood.patrones.creacionales.singleton;

import com.mycompany.hollywood.model.Director;
import com.mycompany.hollywood.model.Pelicula;

import java.util.ArrayList;
import java.util.List;

/** Problema: constructor público, cada "new" crea un catálogo independiente. */
public class CatalogoSinSingleton {

    private final List<Pelicula> listaDePeliculasEnMemoria = new ArrayList<>();

    public CatalogoSinSingleton() {
        Director christopherNolan = new Director("Christopher Nolan", "Reino Unido");
        listaDePeliculasEnMemoria.add(
                new Pelicula("Origen", 2010, christopherNolan, 148, 836_000_000L, List.of("Leonardo DiCaprio")));
        listaDePeliculasEnMemoria.add(
                new Pelicula("Interstellar", 2014, christopherNolan, 169, 773_000_000L, List.of("Matthew McConaughey")));
        listaDePeliculasEnMemoria.add(
                new Pelicula("Memento", 2000, christopherNolan, 113, 40_000_000L, List.of("Guy Pearce")));
        System.out.println("  [CatalogoSinSingleton] Catálogo creado con "
                + listaDePeliculasEnMemoria.size() + " películas");
    }

    public void registrarPelicula(Pelicula peliculaNueva) {
        listaDePeliculasEnMemoria.add(peliculaNueva);
    }

    public List<Pelicula> obtenerPeliculas() {
        return List.copyOf(listaDePeliculasEnMemoria);
    }
}
