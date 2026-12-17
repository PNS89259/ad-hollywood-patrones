package com.mycompany.hollywood.patrones.estructurales.adapter;

import com.mycompany.hollywood.model.Pelicula;

import java.util.List;

/** Interfaz que espera nuestra aplicación (el "objetivo" del Adapter). */
@FunctionalInterface
public interface ProveedorDePeliculas {

    List<Pelicula> obtenerPeliculas();
}
