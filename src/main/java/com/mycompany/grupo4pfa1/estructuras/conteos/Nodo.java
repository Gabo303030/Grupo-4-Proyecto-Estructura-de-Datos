package com.mycompany.grupo4pfa1.estructuras.conteos;

import com.mycompany.grupo4pfa1.modelo.Conteo;

/**
 * Nodo de la Lista Simple visto en clase (proyecto 02NovListasMejoradas del profesor).
 * Ajuste realizado para el proyecto: el dato pasa de Contacto a Conteo.
 *
 * @author GO-0140 (clase del profesor) - ajuste del dato: Jonathan Umaña Rivera
 */
public class Nodo {
    private Conteo dato;
    private Nodo siguiente;

    /**
     * Crea un nodo vacío.
     *
     * @author GO-0140 (clase del profesor)
     */
    public Nodo() {
    }

    /**
     * Crea un nodo con un conteo.
     *
     * @author GO-0140 (clase del profesor)
     * @param dato conteo que guarda el nodo
     */
    public Nodo(Conteo dato) {
        this.dato = dato;
    }

    /**
     * Cambia el conteo del nodo.
     *
     * @author GO-0140 (clase del profesor)
     * @param dato nuevo conteo
     */
    public void setDato(Conteo dato) {
        this.dato = dato;
    }

    /**
     * Cambia el siguiente nodo.
     *
     * @author GO-0140 (clase del profesor)
     * @param siguiente nodo siguiente
     */
    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }

    /**
     * Retorna el conteo del nodo.
     *
     * @author GO-0140 (clase del profesor)
     * @return el conteo
     */
    public Conteo getDato() {
        return dato;
    }

    /**
     * Retorna el siguiente nodo.
     *
     * @author GO-0140 (clase del profesor)
     * @return el siguiente nodo, o null
     */
    public Nodo getSiguiente() {
        return siguiente;
    }
}
