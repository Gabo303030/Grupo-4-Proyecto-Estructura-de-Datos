package com.mycompany.grupo4pfa1.modelo;

/**
 * Totales de la segmentación de pacientes por edad: Menores de Edad (menos de
 * 18 años), Adultos (18 a 64 años) y Adultos Mayores (65 años o más).
 *
 * @author Jonathan Umaña Rivera
 */
public class Segmentacion {

    public static final String MENORES = "Menores de Edad";
    public static final String ADULTOS = "Adultos";
    public static final String ADULTOS_MAYORES = "Adultos Mayores";

    private int menores = 0;
    private int adultos = 0;
    private int adultosMayores = 0;

    /**
     * Indica a qué segmento pertenece una edad.
     *
     * @author Jonathan Umaña Rivera
     * @param edad edad del paciente
     * @return el nombre del segmento
     */
    public static String segmentoDe(int edad) {
        if (edad < 18) {
            return MENORES;
        } else if (edad < 65) {
            return ADULTOS;
        }
        return ADULTOS_MAYORES;
    }

    /**
     * Cuenta un paciente en su segmento.
     *
     * @author Jonathan Umaña Rivera
     * @param edad edad del paciente
     */
    public void contar(int edad) {
        String segmento = segmentoDe(edad);
        if (segmento.equals(MENORES)) {
            menores = menores + 1;
        } else if (segmento.equals(ADULTOS)) {
            adultos = adultos + 1;
        } else {
            adultosMayores = adultosMayores + 1;
        }
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return pacientes menores de 18 años
     */
    public int getMenores() {
        return menores;
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return pacientes de 18 a 64 años
     */
    public int getAdultos() {
        return adultos;
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return pacientes de 65 años o más
     */
    public int getAdultosMayores() {
        return adultosMayores;
    }

    /**
     * @author Jonathan Umaña Rivera
     * @return total de pacientes
     */
    public int getTotal() {
        return menores + adultos + adultosMayores;
    }
}
