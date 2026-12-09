package com.mycompany.grupo4pfa1.modelo;

/**
 * Resumen de una carga de expedientes desde el archivo JSON.
 *
 * @author Jonathan Umaña Rivera
 */
public class ResultadoCarga {
    private int cargados = 0;
    private int repetidos = 0;
    private int citas = 0;
    private int medicamentos = 0;
    private int cantidadAdvertencias = 0;
    private String advertencias = "";

    /**
     * Cuenta un expediente agregado al árbol.
     *
     * @author Jonathan Umaña Rivera
     */
    public void sumarCargado() {
        cargados = cargados + 1;
    }

    /**
     * Cuenta un expediente que no se agregó porque su cédula ya existía.
     *
     * @author Jonathan Umaña Rivera
     */
    public void sumarRepetido() {
        repetidos = repetidos + 1;
    }

    /**
     * Suma las citas y medicamentos de un expediente cargado.
     *
     * @author Jonathan Umaña Rivera
     * @param cantidadCitas citas del expediente
     * @param cantidadMedicamentos medicamentos del expediente
     */
    public void sumarHistoricos(int cantidadCitas, int cantidadMedicamentos) {
        citas = citas + cantidadCitas;
        medicamentos = medicamentos + cantidadMedicamentos;
    }

    /**
     * Registra un problema del archivo que se pudo corregir o saltar.
     *
     * @author Jonathan Umaña Rivera
     * @param mensaje descripción del problema
     */
    public void agregarAdvertencia(String mensaje) {
        cantidadAdvertencias = cantidadAdvertencias + 1;
        advertencias = advertencias + " - " + mensaje + System.lineSeparator();
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return expedientes agregados al árbol
     */
    public int getCargados() {
        return cargados;
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return expedientes que ya existían
     */
    public int getRepetidos() {
        return repetidos;
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return citas cargadas
     */
    public int getCitas() {
        return citas;
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return medicamentos cargados
     */
    public int getMedicamentos() {
        return medicamentos;
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return cantidad de advertencias
     */
    public int getCantidadAdvertencias() {
        return cantidadAdvertencias;
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return texto con las advertencias, una por línea
     */
    public String getAdvertencias() {
        return advertencias;
    }
}
