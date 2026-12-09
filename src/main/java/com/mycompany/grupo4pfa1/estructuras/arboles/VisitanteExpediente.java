package com.mycompany.grupo4pfa1.estructuras.arboles;

import com.mycompany.grupo4pfa1.modelo.Expediente;

/**
 * Acción que se ejecuta sobre cada expediente al recorrer el árbol. Permite
 * que los reportes del módulo de BI recorran el ABB sin copiar sus datos a
 * otra estructura.
 *
 * @author Jonathan Umaña Rivera
 */
public interface VisitanteExpediente {

    /**
     * Procesa un expediente del recorrido.
     *
     * @author Jonathan Umaña Rivera
     * @param expediente expediente visitado
     */
    void visitar(Expediente expediente);
}
