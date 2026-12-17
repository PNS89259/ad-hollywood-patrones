package com.mycompany.hollywood.patrones.comportamiento.observer;

import com.mycompany.hollywood.model.Resena;

/** Observer concreto: alerta cuando la puntuación es inferior al umbral. */
public class AvisadorDeResenaBaja implements ObservadorDeResenas {

    private static final int PUNTUACION_MINIMA_ACEPTABLE = 5;

    @Override
    public void alPublicarseUnaResena(Resena resena) {
        if (resena.puntuacionSobreDiez() < PUNTUACION_MINIMA_ACEPTABLE) {
            System.out.println("[ALERTA] " + resena.pelicula().titulo()
                    + ": reseña baja de " + resena.nombreDelCritico());
        }
    }
}
