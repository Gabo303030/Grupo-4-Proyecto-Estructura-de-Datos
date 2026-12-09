package com.mycompany.grupo4pfa1.estructuras.arboles;

import com.mycompany.grupo4pfa1.modelo.Expediente;

/**
 * Nodo del Árbol Binario de Búsqueda visto en clase (proyecto AAB16Nov26 del profesor).
 * Ajuste realizado para el proyecto: el dato pasa de int a Expediente, que
 * lleva los datos del paciente y sus dos listas internas (histórico de citas
 * e histórico de medicamentos).
 *
 * @author GO-0140 (clase del profesor) - ajuste del dato: Jonathan Umaña Rivera
 */
public class Nodo {
    private Expediente dato;
    private Nodo nodoIzq;
    private Nodo nodoDer;

    /**
     * Crea un nodo vacío.
     *
     * @author GO-0140 (clase del profesor)
     */
    public Nodo() {
    }

    /**
     * Crea un nodo con un expediente y sin hijos.
     *
     * @author GO-0140 (clase del profesor)
     * @param dato expediente que guarda el nodo
     */
    public Nodo(Expediente dato) {
        this.dato = dato;
        this.nodoIzq = this.nodoDer = null;
    }

    /**
     * Retorna el expediente del nodo.
     *
     * @author GO-0140 (clase del profesor)
     * @return el expediente guardado
     */
    public Expediente getDato() {
        return dato;
    }

    /**
     * Retorna el hijo izquierdo.
     *
     * @author GO-0140 (clase del profesor)
     * @return el nodo izquierdo, o null
     */
    public Nodo getNodoIzq() {
        return nodoIzq;
    }

    /**
     * Retorna el hijo derecho.
     *
     * @author GO-0140 (clase del profesor)
     * @return el nodo derecho, o null
     */
    public Nodo getNodoDer() {
        return nodoDer;
    }

    /**
     * Cambia el expediente del nodo.
     *
     * @author GO-0140 (clase del profesor)
     * @param dato nuevo expediente
     */
    public void setDato(Expediente dato) {
        this.dato = dato;
    }

    /**
     * Cambia el hijo izquierdo.
     *
     * @author GO-0140 (clase del profesor)
     * @param nodoIzq nuevo hijo izquierdo
     */
    public void setNodoIzq(Nodo nodoIzq) {
        this.nodoIzq = nodoIzq;
    }

    /**
     * Cambia el hijo derecho.
     *
     * @author GO-0140 (clase del profesor)
     * @param nodoDer nuevo hijo derecho
     */
    public void setNodoDer(Nodo nodoDer) {
        this.nodoDer = nodoDer;
    }
}
