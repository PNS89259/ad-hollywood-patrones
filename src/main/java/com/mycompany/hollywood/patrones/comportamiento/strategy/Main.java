package com.mycompany.hollywood.patrones.comportamiento.strategy;

import com.mycompany.hollywood.model.Pelicula;
import com.mycompany.hollywood.patrones.creacionales.singleton.CatalogoDePeliculas;

import java.util.Comparator;
import java.util.List;

/** Ordena el catálogo con if/else y después con estrategias intercambiables. */
public class Main {

    public static void main(String[] argumentosDeLaLinea) {
        List<Pelicula> listaDePeliculas = CatalogoDePeliculas.obtenerInstancia().obtenerPeliculas();

        System.out.println("=== SIN PATRÓN: un método con if/else por criterio ===");
        mostrar(ordenarSinEstrategia(listaDePeliculas, "titulo"));

        System.out.println();
        System.out.println("=== CON STRATEGY ===");
        OrganizadorDeCatalogo organizadorDeCatalogo = new OrganizadorDeCatalogo(new OrdenarPorTitulo());
        System.out.println("-- por título");
        mostrar(organizadorDeCatalogo.organizar(listaDePeliculas));

        organizadorDeCatalogo.establecerEstrategia(new OrdenarPorAnioDeEstreno());
        System.out.println("-- por año de estreno");
        mostrar(organizadorDeCatalogo.organizar(listaDePeliculas));

        organizadorDeCatalogo.establecerEstrategia(new OrdenarPorRecaudacion());
        System.out.println("-- por recaudación (mayor primero)");
        mostrar(organizadorDeCatalogo.organizar(listaDePeliculas));
    }

    /** Problema: cada criterio nuevo obliga a editar este método. */
    private static List<Pelicula> ordenarSinEstrategia(List<Pelicula> listaDePeliculas, String criterio) {
        if (criterio.equals("titulo")) {
            return listaDePeliculas.stream().sorted(Comparator.comparing(Pelicula::titulo)).toList();
        } else if (criterio.equals("anio")) {
            return listaDePeliculas.stream().sorted(Comparator.comparingInt(Pelicula::anioDeEstreno)).toList();
        } else {
            throw new IllegalArgumentException("Criterio desconocido: " + criterio);
        }
    }

    private static void mostrar(List<Pelicula> listaDePeliculas) {
        for (Pelicula peliculaActual : listaDePeliculas) {
            System.out.println("  " + peliculaActual.titulo() + " (" + peliculaActual.anioDeEstreno() + ")"
                    + " | " + peliculaActual.recaudacionEnDolares() + " $");
        }
    }
}
