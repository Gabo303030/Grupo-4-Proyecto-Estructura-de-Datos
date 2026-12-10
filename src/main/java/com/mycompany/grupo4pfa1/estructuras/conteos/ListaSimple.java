package com.mycompany.grupo4pfa1.estructuras.conteos;

import com.mycompany.grupo4pfa1.modelo.Conteo;

/**
 * Lista Enlazada Simple vista en clase (proyecto 02NovListasMejoradas del profesor).
 * Ajuste realizado para el proyecto: el dato pasa de Contacto a Conteo y el
 * criterio de ordenamiento es la cantidad, de mayor a menor (si empatan, por
 * nombre en orden alfabético).
 * Los métodos adicionales del proyecto están en la clase hija ListaConteos.
 *
 * @author GO-0140 (clase del profesor) - ajuste del dato: Jonathan Umaña Rivera
 */
public class ListaSimple {
    private Nodo cabeza;

    /**
     * Crea una lista vacía.
     *
     * @author GO-0140 (clase del profesor)
     */
    public ListaSimple() {
    }

    /**
     * Retorna el primer nodo.
     *
     * @author GO-0140 (clase del profesor)
     * @return la cabeza de la lista, o null
     */
    public Nodo getCabeza() {
        return cabeza;
    }

    /**
     * Cambia el primer nodo.
     *
     * @author GO-0140 (clase del profesor)
     * @param cabeza nueva cabeza
     */
    public void setCabeza(Nodo cabeza) {
        this.cabeza = cabeza;
    }

    /**
     * Indica si el conteo "a" va antes que "b": mayor cantidad primero y, si
     * empatan, orden alfabético.
     *
     * @author Jonathan Umaña Rivera
     * @param a primer conteo
     * @param b segundo conteo
     * @return true si "a" va antes que "b"
     */
    private boolean vaAntes(Conteo a, Conteo b) {
        if (a.getCantidad() != b.getCantidad()) {
            return a.getCantidad() > b.getCantidad();
        }
        return a.getNombre().compareTo(b.getNombre()) < 0;
    }

    /**
     * Método de la definición formal de Lista Enlazada Simple que permite
     * insertar bajo un criterio de ordenamiento establecido.
     *
     * @author GO-0140 (clase del profesor)
     * @param conteo conteo a insertar
     */
    public void insertarOrdenado(Conteo conteo) {
        Nodo nuevoNodo = new Nodo(conteo);
        if (this.getCabeza() == null) { // Caso 1: Cuando la lista está vacía.
            cabeza = nuevoNodo;
        } else if (vaAntes(conteo, this.getCabeza().getDato())) {
            // Caso 2: El elemento a insertar va antes que el primero.
            nuevoNodo.setSiguiente(cabeza);
            cabeza = nuevoNodo;
        } else {
            // Caso 3: Recorrer la lista para buscar el lugar donde insertar.
            Nodo auxiliar = cabeza;
            while (auxiliar.getSiguiente() != null
                    && !vaAntes(conteo, auxiliar.getSiguiente().getDato())) {
                auxiliar = auxiliar.getSiguiente();
            }
            nuevoNodo.setSiguiente(auxiliar.getSiguiente()); // Amarro la nueva cajita con el siguiente.
            auxiliar.setSiguiente(nuevoNodo); // Amarro la lista a la nueva caja.
        }
    }

    /**
     * Elimina de la lista el conteo con el nombre indicado.
     *
     * @author GO-0140 (clase del profesor)
     * @param nombreEliminar nombre del conteo a eliminar
     */
    public void eliminarNodo(String nombreEliminar) {
        Nodo actual = cabeza;
        Nodo anterior = null;
        while ((actual != null) && !(actual.getDato().getNombre().equals(nombreEliminar))) {
            anterior = actual;
            actual = actual.getSiguiente();
        }
        if (actual == null) {   // Caso 1: No está en la lista.
            return;
        }
        if (anterior == null) { // Caso 2: Es el primero.
            cabeza = actual.getSiguiente();
        } else {                // Caso 3: Es otro elemento.
            anterior.setSiguiente(actual.getSiguiente());
        }
    }

    /**
     * Recorre la lista e imprime sus elementos.
     *
     * @author GO-0140 (clase del profesor)
     */
    public void recorrerLista() {
        Nodo auxiliar = cabeza;
        while (auxiliar != null) {
            System.out.println(auxiliar.getDato().getNombre() + ": " + auxiliar.getDato().getCantidad());
            auxiliar = auxiliar.getSiguiente();
        }
    }
}
