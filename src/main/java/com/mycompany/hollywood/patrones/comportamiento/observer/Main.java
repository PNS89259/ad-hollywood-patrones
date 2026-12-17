package com.mycompany.hollywood.patrones.comportamiento.observer;

import com.mycompany.hollywood.model.Director;
import com.mycompany.hollywood.model.Pelicula;
import com.mycompany.hollywood.model.Resena;
import com.mycompany.hollywood.patrones.creacionales.builder.ConstructorDePelicula;

/** Publica reseñas y comprueba que los observadores suscritos reciben el aviso. */
public class Main {

    public static void main(String[] argumentosDeLaLinea) {
        Pelicula peliculaOrigen = new ConstructorDePelicula()
                .conTitulo("Origen")
                .conAnioDeEstreno(2010)
                .dirigidaPor(new Director("Christopher Nolan", "Reino Unido"))
                .construir();

        System.out.println("=== SIN PATRÓN: el gestor llama directamente a cada aviso ===");
        new GestorDeResenasSinObserver().publicarResena(
                new Resena(peliculaOrigen, "Ana", 3, "Demasiado confusa"));

        System.out.println();
        System.out.println("=== CON OBSERVER: los interesados se suscriben ===");
        PublicadorDeResenas publicadorDeResenas = new PublicadorDeResenas();
        ObservadorDeResenas calculadoraDeMedia = new CalculadoraDeMediaDePuntuacion();
        publicadorDeResenas.suscribir(calculadoraDeMedia);
        publicadorDeResenas.suscribir(new AvisadorDeResenaBaja());

        publicadorDeResenas.publicarResena(new Resena(peliculaOrigen, "Luis", 4, "Esperaba más"));
        publicadorDeResenas.publicarResena(new Resena(peliculaOrigen, "Marta", 9, "Una obra maestra"));

        System.out.println("--- se cancela la suscripción de la calculadora ---");
        publicadorDeResenas.cancelarSuscripcion(calculadoraDeMedia);
        publicadorDeResenas.publicarResena(new Resena(peliculaOrigen, "Pablo", 2, "No me gustó"));
    }
}
