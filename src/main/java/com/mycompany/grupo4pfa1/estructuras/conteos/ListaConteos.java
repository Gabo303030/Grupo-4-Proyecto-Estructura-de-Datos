package com.mycompany.grupo4pfa1.estructuras.conteos;

import com.mycompany.grupo4pfa1.modelo.Conteo;

/**
 * Lista de conteos para los reportes del módulo de BI (diagnósticos,
 * medicamentos, médicos). Hereda de la ListaSimple vista en clase y reutiliza
 * su insertarOrdenado para dejar el resultado de mayor a menor.
 *
 * @author Jonathan Umaña Rivera
 */
public class ListaConteos extends ListaSimple {

    /**
     * Crea la lista vacía.
     *
     * @author Jonathan Umaña Rivera
     */
    public ListaConteos() {
        super();
    }

    /**
     * Suma una aparición del valor indicado. Si todavía no está en la lista,
     * lo agrega con cantidad 1. El texto se compara sin importar mayúsculas
     * ni espacios al inicio o al final.
     *
     * @author Jonathan Umaña Rivera
     * @param nombre valor a contar
     */
    public void sumar(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return;
        }
        String clave = nombre.trim().toUpperCase();
        Conteo existente = buscar(clave);
        if (existente != null) {
            existente.sumarUno();
        } else {
            this.insertarOrdenado(new Conteo(clave, 1));
        }
    }

    /**
     * Busca un conteo por nombre.
     *
     * @author Jonathan Umaña Rivera
     * @param nombre nombre a buscar (ya normalizado)
     * @return el conteo, o null si no está
     */
    public Conteo buscar(String nombre) {
        Nodo auxiliar = this.getCabeza();
        while (auxiliar != null) {
            if (auxiliar.getDato().getNombre().equals(nombre)) {
                return auxiliar.getDato();
            }
            auxiliar = auxiliar.getSiguiente();
        }
        return null;
    }

    /**
     * Como al sumar cambian las cantidades, devuelve una lista nueva con los
     * mismos conteos insertados otra vez con insertarOrdenado: queda de mayor
     * a menor.
     *
     * @author Jonathan Umaña Rivera
     * @return lista ordenada de mayor a menor cantidad
     */
    public ListaConteos ordenadaPorCantidad() {
        ListaConteos ordenada = new ListaConteos();
        Nodo auxiliar = this.getCabeza();
        while (auxiliar != null) {
            ordenada.insertarOrdenado(auxiliar.getDato());
            auxiliar = auxiliar.getSiguiente();
        }
        return ordenada;
    }

    /**
     * Indica si la lista no tiene conteos.
     *
     * @author Jonathan Umaña Rivera
     * @return true si está vacía
     */
    public boolean estaVacia() {
        return this.getCabeza() == null;
    }

    /**
     * Suma las cantidades de todos los conteos.
     *
     * @author Jonathan Umaña Rivera
     * @return total de apariciones
     */
    public int total() {
        int suma = 0;
        Nodo auxiliar = this.getCabeza();
        while (auxiliar != null) {
            suma = suma + auxiliar.getDato().getCantidad();
            auxiliar = auxiliar.getSiguiente();
        }
        return suma;
    }
}
