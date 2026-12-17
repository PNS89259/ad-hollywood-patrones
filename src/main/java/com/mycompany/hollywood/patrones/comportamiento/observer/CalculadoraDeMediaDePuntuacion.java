package com.mycompany.hollywood.patrones.comportamiento.observer;

import com.mycompany.hollywood.model.Resena;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Observer concreto: recuerda las puntuaciones recibidas y muestra la media. */
public class CalculadoraDeMediaDePuntuacion implements ObservadorDeResenas {

    private final List<Integer> listaDePuntuacionesRecibidas = new ArrayList<>();

    @Override
    public void alPublicarseUnaResena(Resena resena) {
        listaDePuntuacionesRecibidas.add(resena.puntuacionSobreDiez());
        double mediaDePuntuacion = listaDePuntuacionesRecibidas.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0);
        System.out.println(String.format(Locale.ROOT, "[MEDIA] %s: %.1f sobre 10",
                resena.pelicula().titulo(), mediaDePuntuacion));
    }
}
