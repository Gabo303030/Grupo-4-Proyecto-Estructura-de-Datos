package com.mycompany.grupo4pfa1.ui;

import com.mycompany.grupo4pfa1.estructuras.arboles.ArbolExpedientes;
import com.mycompany.grupo4pfa1.estructuras.listas.ListaCircular;
import com.mycompany.grupo4pfa1.estructuras.listas.NodoSimple;
import com.mycompany.grupo4pfa1.modelo.Expediente;

/**
 * Pantalla de la Consulta de Expedientes del Árbol (Avance 3): lista los
 * expedientes en inorden (de menor a mayor cédula) y permite ver el detalle
 * de uno buscándolo por cédula en el ABB.
 *
 * @author Jonathan Umaña Rivera
 */
public class PantallaArbolExpedientes {

    private Consola consola;
    private ArbolExpedientes arbol;

    /**
     * Crea la pantalla.
     *
     * @author Jonathan Umaña Rivera
     * @param consola utilidades de lectura y formato
     * @param arbol árbol de expedientes
     */
    public PantallaArbolExpedientes(Consola consola, ArbolExpedientes arbol) {
        this.consola = consola;
        this.arbol = arbol;
    }

    /**
     * Muestra la lista de expedientes y permite consultar el detalle por cédula.
     *
     * @author Jonathan Umaña Rivera
     */
    public void consultar() {
        System.out.println("\n===== EXPEDIENTES DEL ARBOL BINARIO DE BUSQUEDA =====");
        if (arbol.estaVacio()) {
            System.out.println("No hay expedientes. Primero use la opcion Cargar Expediente desde Archivo.");
            return;
        }
        System.out.println("Expedientes: " + arbol.cantidadExpedientes() + " | Altura del arbol: "
                + arbol.obtenterAltura());
        arbol.recorrerInOrden(e -> System.out.println(e.getCedula() + " - " + e.getNombre() + " - "
                + e.getEdad() + " anos - " + e.getGenero() + " - Citas: " + e.getHistoricoCitas().contarCitas()
                + " - Medicamentos: " + e.getHistoricoMedicamentos().contarMedicamentos()));

        String cedula = consola.leerTexto("\nCedula para ver el detalle (Enter para regresar): ");
        while (!cedula.isEmpty()) {
            Expediente expediente = arbol.buscarPorCedula(cedula);
            if (expediente == null) {
                System.out.println("No existe un expediente con esa cedula.");
            } else {
                mostrarDetalle(expediente);
            }
            cedula = consola.leerTexto("\nOtra cedula (Enter para regresar): ");
        }
    }

    /**
     * Muestra la información plana del paciente y sus dos listas internas.
     *
     * @author Jonathan Umaña Rivera
     * @param expediente expediente a mostrar
     */
    private void mostrarDetalle(Expediente expediente) {
        System.out.println("\n--- Expediente " + expediente.getCedula() + " (nivel "
                + arbol.obtenerNivel(expediente.getCedulaNumerica()) + " del arbol) ---");
        System.out.println("Nombre: " + expediente.getNombre());
        System.out.println("Edad: " + expediente.getEdad());
        System.out.println("Genero: " + expediente.getGenero());
        System.out.println("Historico de citas (" + expediente.getHistoricoCitas().contarCitas() + "):");
        mostrarHistorico(expediente.getHistoricoCitas());
        System.out.println("Historico de medicamentos prescritos ("
                + expediente.getHistoricoMedicamentos().contarMedicamentos() + "):");
        mostrarHistorico(expediente.getHistoricoMedicamentos());
    }

    /**
     * Le da una vuelta completa a una lista interna (Lista Simple Circular).
     *
     * @author Jonathan Umaña Rivera
     * @param historico histórico de citas o de medicamentos
     */
    private void mostrarHistorico(ListaCircular historico) {
        NodoSimple nodo = historico.getPrimero();
        if (nodo == null) {
            System.out.println("   Sin registros.");
            return;
        }
        do {
            System.out.println("   " + consola.formatearFecha(nodo.getDato().getFecha()) + " - "
                    + nodo.getDato().getDetalle());
            nodo = nodo.getSiguiente();
        } while (nodo != historico.getPrimero());
    }
}
