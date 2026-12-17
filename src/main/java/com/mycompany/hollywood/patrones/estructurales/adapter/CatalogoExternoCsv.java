package com.mycompany.hollywood.patrones.estructurales.adapter;

import java.util.List;

/**
 * Servicio externo que simulamos: entrega las películas como líneas CSV.
 * Formato: titulo;anio;director;duracion_min;recaudacion_usd. No se puede modificar.
 */
public class CatalogoExternoCsv {

    public List<String> obtenerLineasCsv() {
        System.out.println("  [CSV] Leyendo el servicio externo...");
        return List.of(
                "Tenet;2020;Christopher Nolan;150;365000000",
                "Dunkerque;2017;Christopher Nolan;106;527000000",
                "Jackie Brown;1997;Quentin Tarantino;154;74000000");
    }
}
