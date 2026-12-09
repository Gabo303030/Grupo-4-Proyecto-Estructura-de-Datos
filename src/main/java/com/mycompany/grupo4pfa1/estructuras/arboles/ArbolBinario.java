package com.mycompany.grupo4pfa1.estructuras.arboles;

import com.mycompany.grupo4pfa1.modelo.Expediente;

/**
 * Árbol Binario de Búsqueda visto en clase (proyecto AAB16Nov26 del profesor,
 * semanas 10 y 11).
 * Ajuste realizado para el proyecto: el dato pasa de int a Expediente y el
 * criterio de ordenamiento es la cédula del paciente (de menor a mayor).
 * Se quitó el método inOrdenIterativo porque usa java.util.Stack, una
 * estructura de la librería de Java que el proyecto no permite.
 * Los métodos adicionales del proyecto están en la clase hija ArbolExpedientes.
 *
 * @author GO-0140 (clase del profesor) - ajuste del dato: Jonathan Umaña Rivera
 */
public class ArbolBinario {
    private Nodo raiz;

    /**
     * Crea un árbol vacío.
     *
     * @author GO-0140 (clase del profesor)
     */
    public ArbolBinario() {
    }

    /**
     * Crea un árbol con una raíz dada.
     *
     * @author GO-0140 (clase del profesor)
     * @param raiz nodo raíz
     */
    public ArbolBinario(Nodo raiz) {
        this.raiz = raiz;
    }

    /**
     * Retorna la raíz del árbol.
     *
     * @author GO-0140 (clase del profesor)
     * @return el nodo raíz, o null si el árbol está vacío
     */
    public Nodo getRaiz() {
        return raiz;
    }

    /**
     * Cambia la raíz del árbol.
     *
     * @author GO-0140 (clase del profesor)
     * @param raiz nueva raíz
     */
    public void setRaiz(Nodo raiz) {
        this.raiz = raiz;
    }

    /**
     * Método envoltura (wrapper) público que llama al método que tiene la lógica.
     *
     * @author GO-0140 (clase del profesor)
     * @param valor expediente a insertar
     */
    public void insertar(Expediente valor) {
        raiz = this.insertar(raiz, valor);
    }

    /**
     * Método recursivo de inserción, ordenado por cédula. Si la cédula ya
     * existe, no inserta (igual que el método del profesor con valores repetidos).
     *
     * @author GO-0140 (clase del profesor)
     * @param nodoActual nodo desde donde se busca el lugar
     * @param valor expediente a insertar
     * @return el nodo actual con el expediente ya insertado
     */
    private Nodo insertar(Nodo nodoActual, Expediente valor) {
        // Caso 1: El nodoActual está vacío.
        if (nodoActual == null) {
            return new Nodo(valor);
        } // Caso 2: El valor a insertar es menor al nodoActual.
        else if (valor.getCedulaNumerica() < nodoActual.getDato().getCedulaNumerica()) {
            Nodo aux = insertar(nodoActual.getNodoIzq(), valor);
            nodoActual.setNodoIzq(aux);
        } else if (valor.getCedulaNumerica() > nodoActual.getDato().getCedulaNumerica()) { // Caso 3: El valor es mayor.
            Nodo aux = insertar(nodoActual.getNodoDer(), valor);
            nodoActual.setNodoDer(aux);
        }
        return nodoActual;
    }

    // Recorridos

    /**
     * Método wrapper para el inorden: imprime los expedientes de menor a mayor cédula.
     *
     * @author GO-0140 (clase del profesor)
     */
    public void inOrden() {
        inOrden(raiz);
        System.out.println();
    }

    /**
     * Recorrido inorden recursivo.
     *
     * @author GO-0140 (clase del profesor)
     * @param nodoActual raíz del subárbol
     */
    private void inOrden(Nodo nodoActual) {
        if (nodoActual != null) {
            inOrden(nodoActual.getNodoIzq());
            System.out.print(nodoActual.getDato().getCedula() + " ");
            inOrden(nodoActual.getNodoDer());
        }
    }

    /**
     * Método wrapper para el preorden.
     *
     * @author GO-0140 (clase del profesor)
     */
    public void preOrden() {
        preOrden(raiz);
        System.out.println();
    }

    /**
     * Recorrido preorden recursivo.
     *
     * @author GO-0140 (clase del profesor)
     * @param nodoActual raíz del subárbol
     */
    private void preOrden(Nodo nodoActual) {
        if (nodoActual != null) {
            System.out.print(nodoActual.getDato().getCedula() + " ");
            preOrden(nodoActual.getNodoIzq());
            preOrden(nodoActual.getNodoDer());
        }
    }

    /**
     * Método wrapper para el postorden.
     *
     * @author GO-0140 (clase del profesor)
     */
    public void postOrden() {
        postOrden(raiz);
        System.out.println();
    }

    /**
     * Recorrido postorden recursivo.
     *
     * @author GO-0140 (clase del profesor)
     * @param nodoActual raíz del subárbol
     */
    private void postOrden(Nodo nodoActual) {
        if (nodoActual != null) {
            postOrden(nodoActual.getNodoIzq());
            postOrden(nodoActual.getNodoDer());
            System.out.print(nodoActual.getDato().getCedula() + " ");
        }
    }

    /**
     * Método wrapper de eliminar.
     *
     * @author GO-0140 (clase del profesor)
     * @param cedula cédula (como número) del expediente a eliminar
     */
    public void eliminar(long cedula) {
        this.raiz = this.eliminar(raiz, cedula);
    }

    /**
     * Elimina recursivamente el expediente con la cédula indicada.
     *
     * @author GO-0140 (clase del profesor)
     * @param nodoActual raíz del subárbol
     * @param cedula cédula a eliminar
     * @return la raíz del subárbol después de eliminar
     */
    private Nodo eliminar(Nodo nodoActual, long cedula) {
        if (nodoActual == null) {
            return null;  // No lo encontró.
        }
        if (cedula < nodoActual.getDato().getCedulaNumerica()) {  // Me voy por la izquierda.
            nodoActual.setNodoIzq(eliminar(nodoActual.getNodoIzq(), cedula));
        } else if (cedula > nodoActual.getDato().getCedulaNumerica()) { // Me voy por la derecha.
            nodoActual.setNodoDer(eliminar(nodoActual.getNodoDer(), cedula));
        } else {  // Lo encontré:
            //Caso 1: Nodo sin hijos (hoja) → Se elimina directamente.
            if (nodoActual.getNodoIzq() == null && nodoActual.getNodoDer() == null) {
                return null;
            }
            //Caso 2: Nodo con un hijo → Se enlaza el padre con el hijo.
            if (nodoActual.getNodoIzq() == null) {
                return nodoActual.getNodoDer();
            } else if (nodoActual.getNodoDer() == null) {
                return nodoActual.getNodoIzq();
            }
            //Caso 3: Nodo con dos hijos → Se reemplaza por su sucesor inorden.
            Nodo sucesor = minValorNodo(nodoActual.getNodoDer());
            nodoActual.setDato(sucesor.getDato());
            nodoActual.setNodoDer(eliminar(nodoActual.getNodoDer(), sucesor.getDato().getCedulaNumerica()));
        }
        return nodoActual;
    }

    /**
     * Método misceláneo que devuelve el sucesor inorden (el menor del subárbol).
     *
     * @author GO-0140 (clase del profesor)
     * @param nodo raíz del subárbol derecho
     * @return el nodo con la menor cédula del subárbol
     */
    private Nodo minValorNodo(Nodo nodo) {
        while (nodo.getNodoIzq() != null) {
            nodo = nodo.getNodoIzq();
        }
        return nodo;
    }

    /**
     * Retorna el nivel en que se encuentra una cédula (la raíz es el nivel 0).
     *
     * @author GO-0140 (clase del profesor)
     * @param cedula cédula a buscar
     * @return el nivel, o -1 si no está
     */
    public int obtenerNivel(long cedula) {
        return obtenerNivelRec(raiz, cedula, 0);
    }

    /**
     * Método recursivo que obtiene el nivel de una cédula en el árbol.
     *
     * @author GO-0140 (clase del profesor)
     * @param nodoActual raíz del subárbol
     * @param cedula cédula a buscar
     * @param nivel nivel del nodo actual
     * @return el nivel, o -1 si no está
     */
    private int obtenerNivelRec(Nodo nodoActual, long cedula, int nivel) {
        if (nodoActual == null) {
            return -1; //  Indicador de que no lo encontró.
        }
        if (nodoActual.getDato().getCedulaNumerica() == cedula) {
            return nivel;
        }
        int nivelIzq = obtenerNivelRec(nodoActual.getNodoIzq(), cedula, nivel + 1);
        if (nivelIzq != -1) {   // Significa que lo encontró
            return nivelIzq;
        } else {
            return obtenerNivelRec(nodoActual.getNodoDer(), cedula, nivel + 1);
        }
    }

    /**
     * Retorna la altura del árbol (un árbol de un solo nodo tiene altura 0).
     *
     * @author GO-0140 (clase del profesor)
     * @return la altura, o -1 si el árbol está vacío
     */
    public int obtenterAltura() {
        return obtenerAlturaRec(raiz);
    }

    /**
     * Calcula recursivamente la altura de un subárbol.
     *
     * @author GO-0140 (clase del profesor)
     * @param nodoActual raíz del subárbol
     * @return la altura del subárbol
     */
    private int obtenerAlturaRec(Nodo nodoActual) {
        if (nodoActual == null) {
            return -1;
        } else {
            int alturaIzq = obtenerAlturaRec(nodoActual.getNodoIzq());
            int alturaDer = obtenerAlturaRec(nodoActual.getNodoDer());
            return Math.max(alturaIzq, alturaDer) + 1;
        }
    }

    /**
     * Método wrapper que cuenta los nodos del árbol.
     *
     * @author GO-0140 (clase del profesor)
     * @return cantidad de nodos
     */
    public int cuentaNodos() {
        return cuentaNodosRec(raiz);
    }

    /**
     * Cuenta recursivamente los nodos de un subárbol.
     *
     * @author GO-0140 (clase del profesor)
     * @param nodoActual raíz del subárbol
     * @return cantidad de nodos del subárbol
     */
    private int cuentaNodosRec(Nodo nodoActual) {
        if (nodoActual != null) {
            int cuentaNodos = 1;
            cuentaNodos = cuentaNodos + cuentaNodosRec(nodoActual.getNodoIzq());
            cuentaNodos = cuentaNodos + cuentaNodosRec(nodoActual.getNodoDer());
            return cuentaNodos;
        } else {
            return 0;
        }
    }
}
