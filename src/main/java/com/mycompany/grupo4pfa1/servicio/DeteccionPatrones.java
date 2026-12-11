package com.mycompany.grupo4pfa1.servicio;

import com.mycompany.grupo4pfa1.estructuras.arboles.ArbolExpedientes;
import com.mycompany.grupo4pfa1.estructuras.arboles.VisitanteExpediente;
import com.mycompany.grupo4pfa1.modelo.FiltroPatrones;

/**
 * BI - Detección de patrones (consulta avanzada): recorre el árbol y cuenta
 * los pacientes que cumplen los parámetros indicados por el usuario.
 *
 * @author Jonathan Umaña Rivera
 */
public class DeteccionPatrones {

    /**
     * Contador que se puede modificar dentro del recorrido.
     *
     * @author Jonathan Umaña Rivera
     */
    private static class Contador {
        private int valor = 0;
    }

    /**
     * Busca los pacientes que cumplen el filtro. Por cada uno ejecuta la
     * acción indicada (por ejemplo, mostrarlo en pantalla).
     *
     * @author Jonathan Umaña Rivera
     * @param arbol árbol de expedientes
     * @param filtro parámetros de la consulta
     * @param alEncontrar acción para cada paciente encontrado (puede ser null)
     * @return cantidad de pacientes que cumplen los parámetros
     */
    public int buscar(ArbolExpedientes arbol, FiltroPatrones filtro, VisitanteExpediente alEncontrar) {
        Contador encontrados = new Contador();
        arbol.recorrerInOrden(expediente -> {
            if (filtro.cumple(expediente)) {
                encontrados.valor = encontrados.valor + 1;
                if (alEncontrar != null) {
                    alEncontrar.visitar(expediente);
                }
            }
        });
        return encontrados.valor;
    }
}
