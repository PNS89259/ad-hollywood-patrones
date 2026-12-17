package com.mycompany.hollywood.patrones.estructurales.adapter;

import com.mycompany.hollywood.model.Pelicula;
import com.mycompany.hollywood.patrones.creacionales.singleton.CatalogoDePeliculas;

/** Muestra películas de dos orígenes distintos (catálogo propio y CSV) con el mismo código de cliente. */
public class Main {

    public static void main(String[] argumentosDeLaLinea) {
        CatalogoExternoCsv catalogoExterno = new CatalogoExternoCsv();

        System.out.println("=== SIN PATRÓN: el cliente interpreta el CSV él mismo ===");
        for (String lineaCsv : catalogoExterno.obtenerLineasCsv()) {
            String[] camposDeLaLinea = lineaCsv.split(";"); // el cliente conoce el formato externo
            System.out.println(camposDeLaLinea[0] + " (" + camposDeLaLinea[1] + ")");
        }

        // Ambos orígenes cumplen ProveedorDePeliculas: el cliente no sabe cuál usa.
        ProveedorDePeliculas proveedorDelCatalogoPropio = CatalogoDePeliculas.obtenerInstancia()::obtenerPeliculas;
        ProveedorDePeliculas proveedorDesdeCsv = new AdaptadorDeCatalogoCsv(catalogoExterno);

        System.out.println();
        System.out.println("=== CON ADAPTER: origen catálogo propio ===");
        mostrarCatalogo(proveedorDelCatalogoPropio);

        System.out.println();
        System.out.println("=== CON ADAPTER: origen CSV externo ===");
        mostrarCatalogo(proveedorDesdeCsv);
    }

    /** Código de cliente: solo conoce la interfaz, no el formato de origen. */
    private static void mostrarCatalogo(ProveedorDePeliculas proveedorDePeliculas) {
        for (Pelicula peliculaActual : proveedorDePeliculas.obtenerPeliculas()) {
            System.out.println(peliculaActual.titulo() + " (" + peliculaActual.anioDeEstreno() + ")"
                    + " | director: " + peliculaActual.director().nombreCompleto()
                    + " | " + peliculaActual.duracionEnMinutos() + " min");
        }
    }
}
