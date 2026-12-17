package com.mycompany.hollywood.patrones.comportamiento.observer;

import com.mycompany.hollywood.model.Resena;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Problema: el gestor conoce y llama directamente a cada interesado.
 * Para avisar a uno más hay que editar esta clase.
 */
public class GestorDeResenasSinObserver {

    private final List<Integer> listaDePuntuacionesRecibidas = new ArrayList<>();

    public void publicarResena(Resena resena) {
        // Aviso 1: recalcular la media
        listaDePuntuacionesRecibidas.add(resena.puntuacionSobreDiez());
        double media = listaDePuntuacionesRecibidas.stream().mapToInt(Integer::intValue).average().orElse(0);
        System.out.println(String.format(Locale.ROOT, "[MEDIA] %s: %.1f sobre 10", resena.pelicula().titulo(), media));

        // Aviso 2: alertar si la nota es baja
        if (resena.puntuacionSobreDiez() < 5) {
            System.out.println("[ALERTA] " + resena.pelicula().titulo() + ": reseña baja de " + resena.nombreDelCritico());
        }
    }
}
