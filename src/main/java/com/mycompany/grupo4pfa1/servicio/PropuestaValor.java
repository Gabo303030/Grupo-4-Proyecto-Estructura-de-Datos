package com.mycompany.grupo4pfa1.servicio;

import com.mycompany.grupo4pfa1.estructuras.arboles.ArbolExpedientes;
import com.mycompany.grupo4pfa1.estructuras.arboles.VisitanteExpediente;
import com.mycompany.grupo4pfa1.estructuras.conteos.ListaConteos;
import com.mycompany.grupo4pfa1.estructuras.listas.ListaCircular;
import com.mycompany.grupo4pfa1.estructuras.listas.NodoSimple;
import com.mycompany.grupo4pfa1.modelo.CitaHistorica;
import com.mycompany.grupo4pfa1.modelo.IndicadoresGenerales;
import com.mycompany.grupo4pfa1.modelo.Segmentacion;

/**
 * BI - Propuesta de Valor del Grupo 4: "Tablero de indicadores para la
 * dirección médica". Reúne en un solo lugar la información que necesita la
 * administración del hospital para planificar recursos:
 *  - Indicadores generales (pacientes, citas, recurrencia, edad promedio).
 *  - Principales padecimientos por segmento de edad, para orientar campañas
 *    de prevención (por ejemplo, en adultos mayores).
 *  - Alerta de polifarmacia: pacientes con 3 o más medicamentos prescritos,
 *    que requieren revisión de interacciones.
 *  - Carga de trabajo por médico, para distribuir la agenda.
 *  - Exportación de los datos del árbol para un dashboard en Power BI.
 * Todos los cálculos recorren el Árbol Binario de Búsqueda.
 *
 * @author Jonathan Umaña Rivera
 */
public class PropuestaValor {

    /** Cantidad mínima de medicamentos para la alerta de polifarmacia. */
    public static final int MINIMO_POLIFARMACIA = 3;

    /**
     * Contador que se puede modificar dentro del recorrido.
     *
     * @author Jonathan Umaña Rivera
     */
    private static class Contador {
        private int valor = 0;
    }

    /**
     * Calcula los indicadores generales de todos los expedientes.
     *
     * @author Jonathan Umaña Rivera
     * @param arbol árbol de expedientes
     * @return indicadores generales
     */
    public IndicadoresGenerales indicadoresGenerales(ArbolExpedientes arbol) {
        IndicadoresGenerales indicadores = new IndicadoresGenerales();
        arbol.recorrerInOrden(indicadores::agregar);
        return indicadores;
    }

    /**
     * Cuenta los diagnósticos de los pacientes de un segmento de edad.
     *
     * @author Jonathan Umaña Rivera
     * @param arbol árbol de expedientes
     * @param segmento uno de los segmentos de la clase Segmentacion
     * @return diagnósticos del segmento, de mayor a menor
     */
    public ListaConteos diagnosticosPorSegmento(ArbolExpedientes arbol, String segmento) {
        ListaConteos conteos = new ListaConteos();
        arbol.recorrerInOrden(expediente -> {
            if (Segmentacion.segmentoDe(expediente.getEdad()).equals(segmento)) {
                AnalisisEnfermedades.contarCitas(expediente, conteos);
            }
        });
        return conteos.ordenadaPorCantidad();
    }

    /**
     * Busca los pacientes con 3 o más medicamentos prescritos.
     *
     * @author Jonathan Umaña Rivera
     * @param arbol árbol de expedientes
     * @param alEncontrar acción para cada paciente encontrado
     * @return cantidad de pacientes en alerta
     */
    public int alertaPolifarmacia(ArbolExpedientes arbol, VisitanteExpediente alEncontrar) {
        Contador encontrados = new Contador();
        arbol.recorrerInOrden(expediente -> {
            if (expediente.getHistoricoMedicamentos().contarMedicamentos() >= MINIMO_POLIFARMACIA) {
                encontrados.valor = encontrados.valor + 1;
                alEncontrar.visitar(expediente);
            }
        });
        return encontrados.valor;
    }

    /**
     * Cuenta las citas atendidas por cada médico.
     *
     * @author Jonathan Umaña Rivera
     * @param arbol árbol de expedientes
     * @return médicos con su cantidad de citas, de mayor a menor
     */
    public ListaConteos citasPorMedico(ArbolExpedientes arbol) {
        ListaConteos conteos = new ListaConteos();
        arbol.recorrerInOrden(expediente -> {
            ListaCircular historico = expediente.getHistoricoCitas();
            NodoSimple nodo = historico.getPrimero();
            if (nodo == null) {
                return;
            }
            do {
                conteos.sumar(((CitaHistorica) nodo.getDato()).getNombreDoctor());
                nodo = nodo.getSiguiente();
            } while (nodo != historico.getPrimero());
        });
        return conteos.ordenadaPorCantidad();
    }
}
