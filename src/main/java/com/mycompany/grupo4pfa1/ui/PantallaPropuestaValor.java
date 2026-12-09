package com.mycompany.grupo4pfa1.ui;

import com.mycompany.grupo4pfa1.estructuras.arboles.ArbolExpedientes;
import com.mycompany.grupo4pfa1.estructuras.conteos.ListaConteos;
import com.mycompany.grupo4pfa1.estructuras.conteos.Nodo;
import com.mycompany.grupo4pfa1.modelo.IndicadoresGenerales;
import com.mycompany.grupo4pfa1.modelo.Segmentacion;
import com.mycompany.grupo4pfa1.servicio.ExportadorBI;
import com.mycompany.grupo4pfa1.servicio.PropuestaValor;
import java.io.IOException;

/**
 * Pantalla de la Propuesta de Valor del Grupo 4: "Tablero de indicadores para
 * la dirección médica".
 *
 * @author Jonathan Umaña Rivera
 */
public class PantallaPropuestaValor {

    private Consola consola;
    private ArbolExpedientes arbol;
    private PropuestaValor propuesta = new PropuestaValor();

    /**
     * Crea la pantalla.
     *
     * @author Jonathan Umaña Rivera
     * @param consola utilidades de lectura y formato
     * @param arbol árbol de expedientes
     */
    public PantallaPropuestaValor(Consola consola, ArbolExpedientes arbol) {
        this.consola = consola;
        this.arbol = arbol;
    }

    /**
     * Muestra el submenú de la propuesta de valor hasta elegir Regresar.
     *
     * @author Jonathan Umaña Rivera
     */
    public void menuPropuesta() {
        String opcion = "";
        while (!opcion.equals("6")) {
            System.out.println("\n===== PROPUESTA DE VALOR: TABLERO PARA LA DIRECCION MEDICA =====");
            System.out.println("1. Indicadores generales");
            System.out.println("2. Principales padecimientos por segmento de edad");
            System.out.println("3. Alerta de polifarmacia (" + PropuestaValor.MINIMO_POLIFARMACIA
                    + " o mas medicamentos)");
            System.out.println("4. Carga de trabajo por medico");
            System.out.println("5. Exportar datos para Power BI");
            System.out.println("6. Regresar");
            opcion = consola.leerTexto("Seleccione una opcion: ");
            if (opcion.equals("1")) {
                mostrarIndicadores();
            } else if (opcion.equals("2")) {
                mostrarPadecimientosPorSegmento();
            } else if (opcion.equals("3")) {
                mostrarPolifarmacia();
            } else if (opcion.equals("4")) {
                mostrarCargaMedicos();
            } else if (opcion.equals("5")) {
                exportar();
            } else if (opcion.equals("6")) {
                System.out.println("Regresando al modulo de BI...");
            } else {
                System.out.println("Opcion invalida.");
            }
        }
    }

    /**
     * Muestra los indicadores generales de la población atendida.
     *
     * @author Jonathan Umaña Rivera
     */
    private void mostrarIndicadores() {
        IndicadoresGenerales i = propuesta.indicadoresGenerales(arbol);
        System.out.println("\n--- Indicadores generales ---");
        System.out.println("Pacientes con expediente: " + i.getPacientes());
        System.out.println("Citas registradas: " + i.getCitas());
        System.out.println("Medicamentos prescritos: " + i.getMedicamentos());
        System.out.println(String.format("Promedio de citas por paciente: %.2f", i.getPromedioCitas()));
        System.out.println(String.format("Pacientes que regresan a consulta (2 o mas citas): %d (%.1f%%)",
                i.getRecurrentes(), i.getPorcentajeRecurrentes()));
        System.out.println(String.format("Edad promedio: %.1f anos", i.getEdadPromedio()));
    }

    /**
     * Muestra los 3 diagnósticos más frecuentes de cada segmento de edad.
     *
     * @author Jonathan Umaña Rivera
     */
    private void mostrarPadecimientosPorSegmento() {
        System.out.println("\n--- Principales padecimientos por segmento de edad ---");
        mostrarTop(Segmentacion.MENORES, propuesta.diagnosticosPorSegmento(arbol, Segmentacion.MENORES));
        mostrarTop(Segmentacion.ADULTOS, propuesta.diagnosticosPorSegmento(arbol, Segmentacion.ADULTOS));
        mostrarTop(Segmentacion.ADULTOS_MAYORES,
                propuesta.diagnosticosPorSegmento(arbol, Segmentacion.ADULTOS_MAYORES));
        System.out.println("Uso: orientar campanas de prevencion y compra de medicamentos por grupo de edad.");
    }

    /**
     * Imprime los 3 primeros conteos de una lista.
     *
     * @author Jonathan Umaña Rivera
     * @param titulo nombre del segmento
     * @param conteos diagnósticos del segmento
     */
    private void mostrarTop(String titulo, ListaConteos conteos) {
        System.out.println(titulo + ":");
        if (conteos.estaVacia()) {
            System.out.println("   Sin citas registradas.");
            return;
        }
        Nodo auxiliar = conteos.getCabeza();
        int posicion = 1;
        while (auxiliar != null && posicion <= 3) {
            System.out.println("   " + posicion + ". " + auxiliar.getDato().getNombre() + " ("
                    + auxiliar.getDato().getCantidad() + ")");
            auxiliar = auxiliar.getSiguiente();
            posicion++;
        }
    }

    /**
     * Muestra los pacientes con 3 o más medicamentos; marca a los adultos mayores.
     *
     * @author Jonathan Umaña Rivera
     */
    private void mostrarPolifarmacia() {
        System.out.println("\n--- Alerta de polifarmacia ---");
        int cantidad = propuesta.alertaPolifarmacia(arbol, e -> {
            boolean mayor = Segmentacion.segmentoDe(e.getEdad()).equals(Segmentacion.ADULTOS_MAYORES);
            String linea = "  - " + e.getCedula() + " " + e.getNombre() + " (" + e.getEdad() + " anos): "
                    + e.getHistoricoMedicamentos().contarMedicamentos() + " medicamentos"
                    + (mayor ? " [ADULTO MAYOR - PRIORIDAD]" : "");
            System.out.println(mayor ? consola.pintar(linea, Consola.ROJO) : linea);
        });
        if (cantidad == 0) {
            System.out.println("  Ningun paciente en alerta.");
        }
        System.out.println("Pacientes en alerta: " + cantidad
                + ". Uso: revisar interacciones entre medicamentos en la proxima cita.");
    }

    /**
     * Muestra cuántas citas atendió cada médico.
     *
     * @author Jonathan Umaña Rivera
     */
    private void mostrarCargaMedicos() {
        System.out.println("\n--- Carga de trabajo por medico ---");
        ListaConteos medicos = propuesta.citasPorMedico(arbol);
        Nodo auxiliar = medicos.getCabeza();
        while (auxiliar != null) {
            int citas = auxiliar.getDato().getCantidad();
            System.out.println(auxiliar.getDato().getNombre() + ": " + citas + (citas == 1 ? " cita" : " citas"));
            auxiliar = auxiliar.getSiguiente();
        }
        System.out.println("Uso: distribuir la agenda y detectar medicos con sobrecarga.");
    }

    /**
     * Exporta los datos del árbol a CSV para el dashboard de Power BI.
     *
     * @author Jonathan Umaña Rivera
     */
    private void exportar() {
        System.out.println("\n--- Exportar datos para Power BI ---");
        String carpeta = ExportadorBI.carpetaPorDefecto();
        System.out.println("Carpeta de destino: " + carpeta);
        String otra = consola.leerTexto("Presione Enter para usar esa carpeta o digite otra ruta: ");
        if (!otra.isEmpty()) {
            carpeta = otra.replace("\"", "");
        }
        try {
            int filas = new ExportadorBI().exportar(arbol, carpeta);
            System.out.println("Datos exportados: " + filas + " filas en expedientes.csv, citas.csv,"
                    + " medicamentos.csv e info.csv.");
            System.out.println("En Power BI presione Actualizar para ver los datos nuevos.");
        } catch (IOException e) {
            System.out.println(consola.pintar("No se pudo exportar: " + e.getMessage(), Consola.ROJO));
        }
    }
}
