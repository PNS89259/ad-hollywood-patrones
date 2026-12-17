package com.mycompany.hollywood.patrones.comportamiento.observer;

import com.mycompany.hollywood.model.Resena;

import java.util.ArrayList;
import java.util.List;

/** Subject: guarda la lista de observadores y los avisa cuando se publica una reseña. */
public class PublicadorDeResenas {

    private final List<ObservadorDeResenas> listaDeObservadores = new ArrayList<>();

    public void suscribir(ObservadorDeResenas observadorNuevo) {
        listaDeObservadores.add(observadorNuevo);
    }

    public void cancelarSuscripcion(ObservadorDeResenas observadorABorrar) {
        listaDeObservadores.remove(observadorABorrar);
    }

    public void publicarResena(Resena resena) {
        for (ObservadorDeResenas observadorActual : listaDeObservadores) {
            observadorActual.alPublicarseUnaResena(resena);
        }
    }
}
