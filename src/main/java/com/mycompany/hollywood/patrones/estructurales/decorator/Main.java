package com.mycompany.hollywood.patrones.estructurales.decorator;

import com.mycompany.hollywood.patrones.estructurales.adapter.AdaptadorDeCatalogoCsv;
import com.mycompany.hollywood.patrones.estructurales.adapter.CatalogoExternoCsv;
import com.mycompany.hollywood.patrones.estructurales.adapter.ProveedorDePeliculas;

/** Apila decoradores sobre el adaptador CSV sin modificarlo. */
public class Main {

    public static void main(String[] argumentosDeLaLinea) {
        System.out.println("=== SIN PATRÓN: subclase que mezcla registro y caché ===");
        ProveedorDePeliculas proveedorConHerencia = new AdaptadorConRegistroYCache(new CatalogoExternoCsv());
        System.out.println("Primera consulta: " + proveedorConHerencia.obtenerPeliculas().size() + " películas");
        System.out.println("Segunda consulta: " + proveedorConHerencia.obtenerPeliculas().size() + " películas");

        System.out.println();
        System.out.println("=== CON DECORATOR: caché( registro( adaptador ) ) ===");
        ProveedorDePeliculas proveedorBase = new AdaptadorDeCatalogoCsv(new CatalogoExternoCsv());
        ProveedorDePeliculas proveedorDecorado = new ProveedorConCache(new ProveedorConRegistro(proveedorBase));

        System.out.println("Primera consulta: " + proveedorDecorado.obtenerPeliculas().size() + " películas");
        System.out.println("Segunda consulta: " + proveedorDecorado.obtenerPeliculas().size() + " películas");

        System.out.println();
        System.out.println("=== CON DECORATOR: otra combinación, solo registro ===");
        ProveedorDePeliculas proveedorSoloConRegistro = new ProveedorConRegistro(proveedorBase);
        System.out.println("Consulta: " + proveedorSoloConRegistro.obtenerPeliculas().size() + " películas");
    }
}
