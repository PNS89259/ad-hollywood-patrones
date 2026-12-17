package com.mycompany.hollywood.patrones.comportamiento.strategy;

import com.mycompany.hollywood.model.Pelicula;

import java.util.List;

/** Contexto: usa la estrategia que tenga asignada sin saber cuál es. */
public class OrganizadorDeCatalogo {

    private EstrategiaDeOrdenacion estrategiaActual;

    public OrganizadorDeCatalogo(EstrategiaDeOrdenacion estrategiaInicial) {
        this.estrategiaActual = estrategiaInicial;
    }

    /** Permite cambiar el criterio en tiempo de ejecución. */
    public void establecerEstrategia(EstrategiaDeOrdenacion estrategiaNueva) {
        this.estrategiaActual = estrategiaNueva;
    }

    public List<Pelicula> organizar(List<Pelicula> listaDePeliculas) {
        return estrategiaActual.ordenar(listaDePeliculas);
    }
}
