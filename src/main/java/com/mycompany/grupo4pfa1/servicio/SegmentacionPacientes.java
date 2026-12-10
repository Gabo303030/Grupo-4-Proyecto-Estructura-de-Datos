package com.mycompany.grupo4pfa1.servicio;

import com.mycompany.grupo4pfa1.estructuras.arboles.ArbolExpedientes;
import com.mycompany.grupo4pfa1.modelo.Segmentacion;

/**
 * BI - Segmentación de pacientes: recorre el árbol y totaliza los pacientes
 * en Menores de Edad, Adultos y Adultos Mayores.
 *
 * @author Jonathan Umaña Rivera
 */
public class SegmentacionPacientes {

    /**
     * Genera la segmentación de todos los expedientes del árbol.
     *
     * @author Jonathan Umaña Rivera
     * @param arbol árbol de expedientes
     * @return totales por segmento
     */
    public Segmentacion segmentar(ArbolExpedientes arbol) {
        Segmentacion segmentacion = new Segmentacion();
        arbol.recorrerInOrden(expediente -> segmentacion.contar(expediente.getEdad()));
        return segmentacion;
    }
}
