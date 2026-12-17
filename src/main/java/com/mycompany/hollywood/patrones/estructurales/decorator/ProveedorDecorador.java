package com.mycompany.hollywood.patrones.estructurales.decorator;

import com.mycompany.hollywood.model.Pelicula;
import com.mycompany.hollywood.patrones.estructurales.adapter.ProveedorDePeliculas;

import java.util.List;

/** Decorator base: es un proveedor y además envuelve a otro; por defecto delega en él. */
public abstract class ProveedorDecorador implements ProveedorDePeliculas {

    private final ProveedorDePeliculas proveedorEnvuelto;

    protected ProveedorDecorador(ProveedorDePeliculas proveedorEnvuelto) {
        this.proveedorEnvuelto = proveedorEnvuelto;
    }

    @Override
    public List<Pelicula> obtenerPeliculas() {
        return proveedorEnvuelto.obtenerPeliculas();
    }
}
