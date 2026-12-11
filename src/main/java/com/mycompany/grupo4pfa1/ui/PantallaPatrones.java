package com.mycompany.grupo4pfa1.ui;

import com.mycompany.grupo4pfa1.estructuras.arboles.ArbolExpedientes;
import com.mycompany.grupo4pfa1.modelo.FiltroPatrones;
import com.mycompany.grupo4pfa1.servicio.DeteccionPatrones;

/**
 * Pantalla de Detección de patrones (consulta avanzada): el usuario indica de
 * 1 a 4 parámetros (rango de edad, diagnóstico, género y medicamento) y se
 * muestra una ficha con los parámetros y la cantidad de pacientes que los cumplen.
 *
 * @author Jonathan Umaña Rivera
 */
public class PantallaPatrones {

    private Consola consola;
    private ArbolExpedientes arbol;

    /**
     * Crea la pantalla.
     *
     * @author Jonathan Umaña Rivera
     * @param consola utilidades de lectura
     * @param arbol árbol de expedientes
     */
    public PantallaPatrones(Consola consola, ArbolExpedientes arbol) {
        this.consola = consola;
        this.arbol = arbol;
    }

    /**
     * Pide los parámetros, valida que haya al menos uno y muestra la ficha.
     *
     * @author Jonathan Umaña Rivera
     */
    public void consultar() {
        System.out.println("\n===== DETECCION DE PATRONES (CONSULTA AVANZADA) =====");
        System.out.println("Indique de 1 a 4 parametros. Presione Enter para dejar uno vacio.");
        FiltroPatrones filtro = pedirParametros();
        while (filtro.cantidadParametros() == 0) {
            System.out.println(consola.pintar("Debe indicar al menos un parametro.", Consola.ROJO));
            filtro = pedirParametros();
        }

        System.out.println("\n========== FICHA DE CONSULTA ==========");
        System.out.println("Parametros de entrada:");
        System.out.println("  Rango de edad: " + textoRango(filtro));
        System.out.println("  Diagnostico:   " + textoParametro(filtro.getDiagnostico()));
        System.out.println("  Genero:        " + textoParametro(filtro.getGenero()));
        System.out.println("  Medicamento:   " + textoParametro(filtro.getMedicamento()));
        System.out.println("Pacientes encontrados:");
        int cantidad = new DeteccionPatrones().buscar(arbol, filtro, e -> System.out.println("  - "
                + e.getCedula() + " " + e.getNombre() + " (" + e.getEdad() + " anos, " + e.getGenero() + ")"));
        if (cantidad == 0) {
            System.out.println("  (ninguno)");
        }
        System.out.println("Resultado de la busqueda: " + cantidad
                + (cantidad == 1 ? " paciente cumple" : " pacientes cumplen") + " con los parametros.");
        System.out.println("=======================================");
    }

    /**
     * Pide los cuatro parámetros.
     *
     * @author Jonathan Umaña Rivera
     * @return filtro con lo indicado
     */
    private FiltroPatrones pedirParametros() {
        Integer edadInicial = leerEdadOpcional("Edad inicial: ");
        Integer edadFinal = leerEdadOpcional("Edad final: ");
        while (edadInicial != null && edadFinal != null && edadFinal < edadInicial) {
            System.out.println("La edad final no puede ser menor que la inicial.");
            edadFinal = leerEdadOpcional("Edad final: ");
        }
        String diagnostico = consola.leerTexto("Diagnostico: ");
        String genero = consola.leerTexto("Genero (MASCULINO / FEMENINO): ");
        String medicamento = consola.leerTexto("Medicamento: ");
        return new FiltroPatrones(edadInicial, edadFinal, diagnostico, genero, medicamento);
    }

    /**
     * Lee una edad que puede quedar vacía.
     *
     * @author Jonathan Umaña Rivera
     * @param mensaje texto que se muestra
     * @return la edad, o null si se dejó vacía
     */
    private Integer leerEdadOpcional(String mensaje) {
        while (true) {
            String texto = consola.leerTexto(mensaje);
            if (texto.isEmpty()) {
                return null;
            }
            try {
                int edad = Integer.parseInt(texto);
                if (edad >= 0 && edad <= 130) {
                    return edad;
                }
            } catch (NumberFormatException e) {
                // Se vuelve a preguntar.
            }
            System.out.println("Edad invalida. Digite un numero entre 0 y 130 o deje vacio.");
        }
    }

    /**
     * Texto del rango de edad para la ficha.
     *
     * @author Jonathan Umaña Rivera
     * @param filtro filtro de la consulta
     * @return descripción del rango
     */
    private String textoRango(FiltroPatrones filtro) {
        if (filtro.getEdadInicial() == null && filtro.getEdadFinal() == null) {
            return "(no indicado)";
        }
        String desde = filtro.getEdadInicial() == null ? "0" : String.valueOf(filtro.getEdadInicial());
        String hasta = filtro.getEdadFinal() == null ? "sin limite" : String.valueOf(filtro.getEdadFinal());
        return desde + " a " + hasta + " anos";
    }

    /**
     * Texto de un parámetro para la ficha.
     *
     * @author Jonathan Umaña Rivera
     * @param valor valor indicado
     * @return el valor, o "(no indicado)"
     */
    private String textoParametro(String valor) {
        return valor.isEmpty() ? "(no indicado)" : valor;
    }
}
