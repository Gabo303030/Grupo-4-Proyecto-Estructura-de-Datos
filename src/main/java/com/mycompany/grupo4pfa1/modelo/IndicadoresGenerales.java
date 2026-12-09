package com.mycompany.grupo4pfa1.modelo;

/**
 * Indicadores generales de la población atendida, para el tablero de la
 * Propuesta de Valor.
 *
 * @author Jonathan Umaña Rivera
 */
public class IndicadoresGenerales {
    private int pacientes = 0;
    private int citas = 0;
    private int medicamentos = 0;
    private int recurrentes = 0;
    private long sumaEdades = 0;

    /**
     * Suma los datos de un expediente.
     *
     * @author Jonathan Umaña Rivera
     * @param expediente expediente del paciente
     */
    public void agregar(Expediente expediente) {
        int cantidadCitas = expediente.getHistoricoCitas().contarCitas();
        pacientes = pacientes + 1;
        citas = citas + cantidadCitas;
        medicamentos = medicamentos + expediente.getHistoricoMedicamentos().contarMedicamentos();
        sumaEdades = sumaEdades + expediente.getEdad();
        if (cantidadCitas >= 2) {
            recurrentes = recurrentes + 1;      // Paciente que regresa a consulta.
        }
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return cantidad de pacientes
     */
    public int getPacientes() {
        return pacientes;
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return cantidad de citas
     */
    public int getCitas() {
        return citas;
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return cantidad de medicamentos prescritos
     */
    public int getMedicamentos() {
        return medicamentos;
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return pacientes con 2 o más citas
     */
    public int getRecurrentes() {
        return recurrentes;
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return promedio de citas por paciente
     */
    public double getPromedioCitas() {
        return pacientes == 0 ? 0 : (double) citas / pacientes;
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return porcentaje de pacientes recurrentes
     */
    public double getPorcentajeRecurrentes() {
        return pacientes == 0 ? 0 : recurrentes * 100.0 / pacientes;
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return edad promedio de los pacientes
     */
    public double getEdadPromedio() {
        return pacientes == 0 ? 0 : (double) sumaEdades / pacientes;
    }
}
