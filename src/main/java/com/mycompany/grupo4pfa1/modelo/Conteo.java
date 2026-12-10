package com.mycompany.grupo4pfa1.modelo;

/**
 * Un valor (por ejemplo un diagnóstico, un medicamento o un médico) y la
 * cantidad de veces que aparece. Es el dato de la lista de conteos que usan
 * los reportes del módulo de BI.
 *
 * @author Jonathan Umaña Rivera
 */
public class Conteo {
    private String nombre;
    private int cantidad;

    /**
     * Crea un conteo.
     *
     * @author Jonathan Umaña Rivera
     * @param nombre valor que se cuenta
     * @param cantidad veces que aparece
     */
    public Conteo(String nombre, int cantidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    /**
     * Suma una aparición.
     *
     * @author Jonathan Umaña Rivera
     */
    public void sumarUno() {
        cantidad = cantidad + 1;
    }

    /**
     * Retorna el valor que se cuenta.
     *
     * @author Jonathan Umaña Rivera
     * @return el nombre del valor
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Retorna cuántas veces aparece.
     *
     * @author Jonathan Umaña Rivera
     * @return la cantidad
     */
    public int getCantidad() {
        return cantidad;
    }
}
