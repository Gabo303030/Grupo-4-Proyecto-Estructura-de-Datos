package com.mycompany.grupo4pfa1.estructuras.arboles;

import com.mycompany.grupo4pfa1.modelo.Expediente;
import com.mycompany.grupo4pfa1.modelo.Paciente;

/**
 * Expediente Único de Pacientes con Árbol Binario de Búsqueda (Avance 3).
 * Hereda del ArbolBinario visto en clase (insertar, cuentaNodos, obtenerNivel,
 * altura) y agrega lo que necesita el proyecto: buscar por cédula, evitar
 * repetidos y recorrer en inorden ejecutando una acción en cada expediente.
 *
 * @author Jonathan Umaña Rivera
 */
public class ArbolExpedientes extends ArbolBinario {

    /**
     * Crea el árbol vacío.
     *
     * @author Jonathan Umaña Rivera
     */
    public ArbolExpedientes() {
        super();
    }

    /**
     * Agrega un expediente si su cédula todavía no está en el árbol.
     *
     * @author Jonathan Umaña Rivera
     * @param expediente expediente a agregar
     * @return true si se agregó, false si la cédula ya existía
     */
    public boolean agregarExpediente(Expediente expediente) {
        if (buscarPorCedula(expediente.getCedula()) != null) {
            return false;
        }
        this.insertar(expediente);      // Reutiliza insertar del profesor.
        return true;
    }

    /**
     * Busca un expediente por cédula aprovechando el orden del árbol: en cada
     * nodo decide si seguir por la izquierda o por la derecha.
     *
     * @author Jonathan Umaña Rivera
     * @param cedula cédula a buscar
     * @return el expediente, o null si no existe
     */
    public Expediente buscarPorCedula(String cedula) {
        long buscada = Paciente.cedulaANumero(cedula);
        Nodo actual = this.getRaiz();
        while (actual != null) {
            long cedulaActual = actual.getDato().getCedulaNumerica();
            if (buscada == cedulaActual) {
                return actual.getDato();
            } else if (buscada < cedulaActual) {
                actual = actual.getNodoIzq();
            } else {
                actual = actual.getNodoDer();
            }
        }
        return null;
    }

    /**
     * Indica si el árbol no tiene expedientes.
     *
     * @author Jonathan Umaña Rivera
     * @return true si está vacío
     */
    public boolean estaVacio() {
        return this.getRaiz() == null;
    }

    /**
     * Cantidad de expedientes cargados (reutiliza cuentaNodos del profesor).
     *
     * @author Jonathan Umaña Rivera
     * @return cantidad de expedientes
     */
    public int cantidadExpedientes() {
        return this.cuentaNodos();
    }

    /**
     * Borra todos los expedientes del árbol.
     *
     * @author Jonathan Umaña Rivera
     */
    public void vaciar() {
        this.setRaiz(null);
    }

    /**
     * Recorre el árbol en inorden (de menor a mayor cédula) y ejecuta la
     * acción indicada en cada expediente.
     *
     * @author Jonathan Umaña Rivera
     * @param visitante acción a ejecutar en cada expediente
     */
    public void recorrerInOrden(VisitanteExpediente visitante) {
        recorrerInOrden(this.getRaiz(), visitante);
    }

    /**
     * Recorrido inorden recursivo con acción.
     *
     * @author Jonathan Umaña Rivera
     * @param nodoActual raíz del subárbol
     * @param visitante acción a ejecutar
     */
    private void recorrerInOrden(Nodo nodoActual, VisitanteExpediente visitante) {
        if (nodoActual != null) {
            recorrerInOrden(nodoActual.getNodoIzq(), visitante);
            visitante.visitar(nodoActual.getDato());
            recorrerInOrden(nodoActual.getNodoDer(), visitante);
        }
    }
}
