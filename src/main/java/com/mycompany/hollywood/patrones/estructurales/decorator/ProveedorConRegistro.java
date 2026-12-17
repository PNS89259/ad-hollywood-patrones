package com.mycompany.hollywood.patrones.estructurales.decorator;

import com.mycompany.hollywood.model.Pelicula;
import com.mycompany.hollywood.patrones.estructurales.adapter.ProveedorDePeliculas;

import java.util.List;

/** Decorator concreto: escribe en consola cada petición y el número de películas devueltas. */
public class ProveedorConRegistro extends ProveedorDecorador {

    public ProveedorConRegistro(ProveedorDePeliculas proveedorEnvuelto) {
        super(proveedorEnvuelto);
    }

    @Override
    public List<Pelicula> obtenerPeliculas() {
        System.out.println("[REGISTRO] se piden las películas");
        List<Pelicula> listaDePeliculas = super.obtenerPeliculas();
        System.out.println("[REGISTRO] se devuelven " + listaDePeliculas.size() + " películas");
        return listaDePeliculas;
    }
}
