package com.mycompany.grupo4pfa1.ui;

import com.mycompany.grupo4pfa1.estructuras.arboles.ArbolExpedientes;
import com.mycompany.grupo4pfa1.estructuras.conteos.ListaConteos;
import com.mycompany.grupo4pfa1.estructuras.conteos.Nodo;
import com.mycompany.grupo4pfa1.modelo.Segmentacion;
import com.mycompany.grupo4pfa1.servicio.AnalisisEnfermedades;
import com.mycompany.grupo4pfa1.servicio.SegmentacionPacientes;

/**
 * Submenú del Módulo de Inteligencia Empresarial (BI). Todas las opciones
 * trabajan sobre los expedientes cargados en el Árbol Binario de Búsqueda.
 *
 * @author Jonathan Umaña Rivera
 */
public class PantallaBI {

    private Consola consola;
    private ArbolExpedientes arbol;
    private PantallaPatrones pantallaPatrones;
    private PantallaPropuestaValor pantallaPropuesta;

    /**
     * Crea la pantalla.
     *
     * @author Jonathan Umaña Rivera
     * @param consola utilidades de lectura y formato
     * @param arbol árbol de expedientes
     */
    public PantallaBI(Consola consola, ArbolExpedientes arbol) {
        this.consola = consola;
        this.arbol = arbol;
        this.pantallaPatrones = new PantallaPatrones(consola, arbol);
        this.pantallaPropuesta = new PantallaPropuestaValor(consola, arbol);
    }

    /**
     * Muestra el submenú de BI hasta que el usuario elija Regresar.
     *
     * @author Jonathan Umaña Rivera
     */
    public void menuBI() {
        if (arbol.estaVacio()) {
            System.out.println("\nNo hay expedientes en el arbol. Primero use la opcion Cargar Expediente desde Archivo.");
            return;
        }
        String opcion = "";
        while (!opcion.equals("5")) {
            System.out.println("\n===== MODULO DE INTELIGENCIA EMPRESARIAL (BI) =====");
            System.out.println("1. Analisis de enfermedades mas frecuentes");
            System.out.println("2. Segmentacion de pacientes");
            System.out.println("3. Deteccion de patrones");
            System.out.println("4. Propuesta de Valor");
            System.out.println("5. Regresar");
            opcion = consola.leerTexto("Seleccione una opcion: ");
            if (opcion.equals("1")) {
                mostrarEnfermedades();
            } else if (opcion.equals("2")) {
                mostrarSegmentacion();
            } else if (opcion.equals("3")) {
                pantallaPatrones.consultar();
            } else if (opcion.equals("4")) {
                pantallaPropuesta.menuPropuesta();
            } else if (opcion.equals("5")) {
                System.out.println("Regresando al menu principal...");
            } else {
                System.out.println("Opcion invalida.");
            }
        }
    }

    /**
     * Muestra cuántas veces aparece cada diagnóstico, de mayor a menor.
     *
     * @author Jonathan Umaña Rivera
     */
    private void mostrarEnfermedades() {
        System.out.println("\n===== ANALISIS DE ENFERMEDADES MAS FRECUENTES =====");
        ListaConteos diagnosticos = new AnalisisEnfermedades().contarDiagnosticos(arbol);
        if (diagnosticos.estaVacia()) {
            System.out.println("Los expedientes no tienen citas registradas.");
            return;
        }
        Nodo auxiliar = diagnosticos.getCabeza();
        while (auxiliar != null) {
            int casos = auxiliar.getDato().getCantidad();
            System.out.println(auxiliar.getDato().getNombre() + ": " + casos + (casos == 1 ? " caso" : " casos"));
            auxiliar = auxiliar.getSiguiente();
        }
        System.out.println("Total de citas analizadas: " + diagnosticos.total());
    }

    /**
     * Muestra el total de pacientes por segmento de edad.
     *
     * @author Jonathan Umaña Rivera
     */
    private void mostrarSegmentacion() {
        System.out.println("\n===== SEGMENTACION DE PACIENTES =====");
        Segmentacion segmentacion = new SegmentacionPacientes().segmentar(arbol);
        System.out.println(Segmentacion.MENORES + " (< 18 anos): " + segmentacion.getMenores() + " pacientes.");
        System.out.println(Segmentacion.ADULTOS + " (18 a 64 anos): " + segmentacion.getAdultos() + " pacientes.");
        System.out.println(Segmentacion.ADULTOS_MAYORES + " (65 anos o mas): " + segmentacion.getAdultosMayores()
                + " pacientes.");
        System.out.println("Total: " + segmentacion.getTotal() + " pacientes.");
    }
}
