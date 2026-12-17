package com.mycompany.hollywood.patrones.comportamiento.observer;

import com.mycompany.hollywood.model.Resena;

/** Observer: quien quiera enterarse de nuevas reseñas implementa este contrato. */
public interface ObservadorDeResenas {

    void alPublicarseUnaResena(Resena resena);
}
