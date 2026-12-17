package com.mycompany.hollywood.patrones.estructurales.decorator;

import com.mycompany.hollywood.model.Pelicula;
import com.mycompany.hollywood.patrones.estructurales.adapter.ProveedorDePeliculas;

import java.util.List;

/** Decorator concreto: guarda el resultado en memoria para no repetir la consulta. */
public class ProveedorConCache extends ProveedorDecorador {

    private List<Pelicula> listaEnCache;

    public ProveedorConCache(ProveedorDePeliculas proveedorEnvuelto) {
        super(proveedorEnvuelto);
    }

    @Override
    public List<Pelicula> obtenerPeliculas() {
        if (listaEnCache == null) {
            System.out.println("[CACHÉ] fallo: se consulta al proveedor envuelto");
            listaEnCache = super.obtenerPeliculas();
        } else {
            System.out.println("[CACHÉ] acierto: se responde desde memoria");
        }
        return listaEnCache;
    }
}
