package com.mycompany.grupo4pfa1.modelo;

import com.mycompany.grupo4pfa1.estructuras.listas.ListaCircular;
import com.mycompany.grupo4pfa1.estructuras.listas.NodoSimple;

/**
 * Parámetros de la consulta avanzada (Detección de patrones). Un parámetro
 * vacío no filtra. El rango de edad cuenta como un solo parámetro y puede
 * indicar solo la edad inicial, solo la final o ambas.
 * Los textos se comparan sin importar mayúsculas y aceptan coincidencias
 * parciales (por ejemplo "HIPERTENSION" encuentra "HIPERTENSION ARTERIAL").
 *
 * @author Jonathan Umaña Rivera
 */
public class FiltroPatrones {
    private Integer edadInicial;
    private Integer edadFinal;
    private String diagnostico;
    private String genero;
    private String medicamento;

    /**
     * Crea el filtro.
     *
     * @author Jonathan Umaña Rivera
     * @param edadInicial edad mínima, o null
     * @param edadFinal edad máxima, o null
     * @param diagnostico diagnóstico a buscar, o vacío
     * @param genero género a buscar, o vacío
     * @param medicamento medicamento a buscar, o vacío
     */
    public FiltroPatrones(Integer edadInicial, Integer edadFinal, String diagnostico,
            String genero, String medicamento) {
        this.edadInicial = edadInicial;
        this.edadFinal = edadFinal;
        this.diagnostico = normalizar(diagnostico);
        this.genero = normalizar(genero);
        this.medicamento = normalizar(medicamento);
    }

    /**
     * Pasa un texto a mayúsculas sin espacios sobrantes ("" si es null).
     *
     * @author Jonathan Umaña Rivera
     * @param valor texto
     * @return texto normalizado
     */
    private static String normalizar(String valor) {
        return valor == null ? "" : valor.trim().toUpperCase();
    }

    /**
     * Cuenta los parámetros indicados (el rango de edad cuenta como uno).
     *
     * @author Jonathan Umaña Rivera
     * @return de 0 a 4
     */
    public int cantidadParametros() {
        int cantidad = 0;
        if (edadInicial != null || edadFinal != null) {
            cantidad++;
        }
        if (!diagnostico.isEmpty()) {
            cantidad++;
        }
        if (!genero.isEmpty()) {
            cantidad++;
        }
        if (!medicamento.isEmpty()) {
            cantidad++;
        }
        return cantidad;
    }

    /**
     * Indica si un expediente cumple todos los parámetros indicados.
     *
     * @author Jonathan Umaña Rivera
     * @param expediente expediente a revisar
     * @return true si cumple
     */
    public boolean cumple(Expediente expediente) {
        if (edadInicial != null && expediente.getEdad() < edadInicial) {
            return false;
        }
        if (edadFinal != null && expediente.getEdad() > edadFinal) {
            return false;
        }
        if (!genero.isEmpty() && !coincideGenero(expediente.getGenero())) {
            return false;
        }
        if (!diagnostico.isEmpty() && !tieneDiagnostico(expediente)) {
            return false;
        }
        if (!medicamento.isEmpty() && !tieneMedicamento(expediente)) {
            return false;
        }
        return true;
    }

    /**
     * Compara el género aceptando la palabra completa o su inicial (M / F).
     *
     * @author Jonathan Umaña Rivera
     * @param generoPaciente género del expediente
     * @return true si coincide
     */
    private boolean coincideGenero(String generoPaciente) {
        String g = normalizar(generoPaciente);
        if (genero.length() == 1) {
            return g.startsWith(genero);
        }
        return g.equals(genero);
    }

    /**
     * Revisa el histórico de citas (lista circular) buscando el diagnóstico.
     *
     * @author Jonathan Umaña Rivera
     * @param expediente expediente del paciente
     * @return true si alguna cita lo tiene
     */
    private boolean tieneDiagnostico(Expediente expediente) {
        ListaCircular historico = expediente.getHistoricoCitas();
        NodoSimple nodo = historico.getPrimero();
        if (nodo == null) {
            return false;
        }
        do {
            CitaHistorica cita = (CitaHistorica) nodo.getDato();
            if (normalizar(cita.getDiagnostico()).contains(diagnostico)) {
                return true;
            }
            nodo = nodo.getSiguiente();
        } while (nodo != historico.getPrimero());
        return false;
    }

    /**
     * Revisa el histórico de medicamentos (lista circular) buscando el medicamento.
     *
     * @author Jonathan Umaña Rivera
     * @param expediente expediente del paciente
     * @return true si se le prescribió
     */
    private boolean tieneMedicamento(Expediente expediente) {
        ListaCircular historico = expediente.getHistoricoMedicamentos();
        NodoSimple nodo = historico.getPrimero();
        if (nodo == null) {
            return false;
        }
        do {
            MedicamentoPrescrito prescrito = (MedicamentoPrescrito) nodo.getDato();
            if (normalizar(prescrito.getMedicamento()).contains(medicamento)) {
                return true;
            }
            nodo = nodo.getSiguiente();
        } while (nodo != historico.getPrimero());
        return false;
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return edad inicial, o null
     */
    public Integer getEdadInicial() {
        return edadInicial;
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return edad final, o null
     */
    public Integer getEdadFinal() {
        return edadFinal;
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return diagnóstico buscado ("" si no se indicó)
     */
    public String getDiagnostico() {
        return diagnostico;
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return género buscado ("" si no se indicó)
     */
    public String getGenero() {
        return genero;
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return medicamento buscado ("" si no se indicó)
     */
    public String getMedicamento() {
        return medicamento;
    }
}
