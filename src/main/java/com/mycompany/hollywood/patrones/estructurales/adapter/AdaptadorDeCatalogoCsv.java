package com.mycompany.hollywood.patrones.estructurales.adapter;

import com.mycompany.hollywood.model.Director;
import com.mycompany.hollywood.model.Pelicula;

import java.util.List;

/** Adapter: traduce las líneas CSV del servicio externo a objetos {@link Pelicula}. */
public class AdaptadorDeCatalogoCsv implements ProveedorDePeliculas {

    private static final String SEPARADOR_DE_CAMPOS = ";";
    private static final String NACIONALIDAD_DESCONOCIDA = "Desconocida";

    private final CatalogoExternoCsv catalogoExterno;

    public AdaptadorDeCatalogoCsv(CatalogoExternoCsv catalogoExterno) {
        this.catalogoExterno = catalogoExterno;
    }

    @Override
    public List<Pelicula> obtenerPeliculas() {
        return catalogoExterno.obtenerLineasCsv().stream()
                .map(this::convertirLineaEnPelicula)
                .toList();
    }

    private Pelicula convertirLineaEnPelicula(String lineaCsv) {
        String[] camposDeLaLinea = lineaCsv.split(SEPARADOR_DE_CAMPOS);
        // El CSV no trae nacionalidad ni actores: se rellenan con valores neutros.
        Director directorDeLaPelicula = new Director(camposDeLaLinea[2], NACIONALIDAD_DESCONOCIDA);
        return new Pelicula(camposDeLaLinea[0], Integer.parseInt(camposDeLaLinea[1]), directorDeLaPelicula,
                Integer.parseInt(camposDeLaLinea[3]), Long.parseLong(camposDeLaLinea[4]), List.of());
    }
}
