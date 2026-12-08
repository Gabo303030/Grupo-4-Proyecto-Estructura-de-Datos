package com.mycompany.grupo4pfa1.ui;

import com.mycompany.grupo4pfa1.estructuras.arboles.ArbolExpedientes;
import com.mycompany.grupo4pfa1.modelo.ResultadoCarga;
import com.mycompany.grupo4pfa1.servicio.LectorExpedientesJSON;
import java.io.IOException;

/**
 * Pantalla de la opción "Cargar Expediente desde Archivo" (Avance 3): pide la
 * ruta del archivo JSON, lo carga en el Árbol Binario de Búsqueda y muestra
 * el resumen de la carga.
 *
 * @author Jonathan Umaña Rivera
 */
public class PantallaCargaExpedientes {

    /** Archivo que se usa si el usuario presiona Enter (en la carpeta del proyecto). */
    public static final String ARCHIVO_POR_DEFECTO = "expedientes.json";

    private Consola consola;
    private ArbolExpedientes arbol;

    /**
     * Crea la pantalla.
     *
     * @author Jonathan Umaña Rivera
     * @param consola utilidades de lectura
     * @param arbol árbol de expedientes
     */
    public PantallaCargaExpedientes(Consola consola, ArbolExpedientes arbol) {
        this.consola = consola;
        this.arbol = arbol;
    }

    /**
     * Carga el archivo JSON en el árbol.
     *
     * @author Jonathan Umaña Rivera
     */
    public void cargar() {
        System.out.println("\n===== CARGAR EXPEDIENTE DESDE ARCHIVO =====");
        String ruta = consola.leerTexto("Ruta del archivo JSON (Enter = " + ARCHIVO_POR_DEFECTO + "): ");
        if (ruta.isEmpty()) {
            ruta = ARCHIVO_POR_DEFECTO;
        }
        ruta = ruta.replace("\"", "");      // Por si se pega la ruta con comillas.

        boolean reemplazar = false;
        if (!arbol.estaVacio()) {
            String respuesta = consola.leerTexto("El arbol ya tiene " + arbol.cantidadExpedientes()
                    + " expedientes. Desea reemplazarlos? (S = reemplazar / N = agregar): ");
            reemplazar = respuesta.equalsIgnoreCase("S");
        }

        try {
            // Al reemplazar se carga primero en un árbol aparte: si el archivo
            // tiene un error, los expedientes actuales no se pierden.
            ArbolExpedientes destino = reemplazar ? new ArbolExpedientes() : arbol;
            ResultadoCarga resultado = new LectorExpedientesJSON().cargar(ruta, destino);
            if (reemplazar) {
                arbol.setRaiz(destino.getRaiz());
            }
            System.out.println("Expedientes cargados en el arbol: " + resultado.getCargados());
            System.out.println("Citas cargadas: " + resultado.getCitas());
            System.out.println("Medicamentos cargados: " + resultado.getMedicamentos());
            if (resultado.getRepetidos() > 0) {
                System.out.println("Expedientes que ya existian (no se repitieron): " + resultado.getRepetidos());
            }
            if (resultado.getCantidadAdvertencias() > 0) {
                System.out.println(consola.pintar("Advertencias (" + resultado.getCantidadAdvertencias() + "):",
                        Consola.AMARILLO));
                System.out.print(resultado.getAdvertencias());
            }
            System.out.println("Total de expedientes en el arbol: " + arbol.cantidadExpedientes()
                    + " | Altura del arbol: " + arbol.obtenterAltura());
        } catch (IOException e) {
            System.out.println(consola.pintar("No se pudo leer el archivo: " + ruta, Consola.ROJO));
            System.out.println("Verifique la ruta. El archivo por defecto va en la carpeta del proyecto.");
        } catch (LectorExpedientesJSON.ErrorFormato e) {
            System.out.println(consola.pintar("El archivo no tiene el formato esperado: " + e.getMessage(),
                    Consola.ROJO));
        }
    }
}
