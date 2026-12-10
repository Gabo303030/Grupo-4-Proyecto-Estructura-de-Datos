package com.mycompany.grupo4pfa1.servicio;

import com.mycompany.grupo4pfa1.estructuras.arboles.ArbolExpedientes;
import com.mycompany.grupo4pfa1.estructuras.conteos.ListaConteos;
import com.mycompany.grupo4pfa1.estructuras.listas.ListaCircular;
import com.mycompany.grupo4pfa1.estructuras.listas.NodoSimple;
import com.mycompany.grupo4pfa1.modelo.CitaHistorica;
import com.mycompany.grupo4pfa1.modelo.Expediente;

/**
 * BI - Análisis de enfermedades más frecuentes: recorre el árbol y, dentro de
 * cada expediente, su histórico de citas (lista circular), contando cuántas
 * veces aparece cada diagnóstico.
 *
 * @author Jonathan Umaña Rivera
 */
public class AnalisisEnfermedades {

    /**
     * Cuenta los diagnósticos de todas las citas de todos los expedientes.
     *
     * @author Jonathan Umaña Rivera
     * @param arbol árbol de expedientes
     * @return diagnósticos con su cantidad de casos, de mayor a menor
     */
    public ListaConteos contarDiagnosticos(ArbolExpedientes arbol) {
        ListaConteos conteos = new ListaConteos();
        arbol.recorrerInOrden(expediente -> contarCitas(expediente, conteos));
        return conteos.ordenadaPorCantidad();
    }

    /**
     * Da una vuelta al histórico de citas de un expediente sumando cada diagnóstico.
     *
     * @author Jonathan Umaña Rivera
     * @param expediente expediente del paciente
     * @param conteos lista donde se acumulan los diagnósticos
     */
    public static void contarCitas(Expediente expediente, ListaConteos conteos) {
        ListaCircular historico = expediente.getHistoricoCitas();
        NodoSimple nodo = historico.getPrimero();
        if (nodo == null) {
            return;
        }
        do {
            CitaHistorica cita = (CitaHistorica) nodo.getDato();
            conteos.sumar(cita.getDiagnostico());
            nodo = nodo.getSiguiente();
        } while (nodo != historico.getPrimero());
    }
}
