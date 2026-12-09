package com.mycompany.grupo4pfa1.servicio;

import com.mycompany.grupo4pfa1.estructuras.arboles.ArbolExpedientes;
import com.mycompany.grupo4pfa1.estructuras.listas.ListaCircular;
import com.mycompany.grupo4pfa1.estructuras.listas.NodoSimple;
import com.mycompany.grupo4pfa1.modelo.CitaHistorica;
import com.mycompany.grupo4pfa1.modelo.Expediente;
import com.mycompany.grupo4pfa1.modelo.MedicamentoPrescrito;
import com.mycompany.grupo4pfa1.modelo.Segmentacion;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Parte de la Propuesta de Valor: exporta los datos del Árbol Binario de
 * Búsqueda a archivos CSV para analizarlos en un dashboard de Power BI.
 * Recorre el árbol en inorden y, en cada expediente, sus dos listas internas.
 * Formato: separador punto y coma, texto entre comillas, UTF-8 y fechas
 * yyyy-MM-dd HH:mm:ss. Los archivos se reemplazan en cada exportación.
 *
 * @author Jonathan Umaña Rivera
 */
public class ExportadorBI {

    /** Separador de columnas. */
    public static final String SEPARADOR = ";";

    private final SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /**
     * Contador que se puede modificar dentro del recorrido.
     *
     * @author Jonathan Umaña Rivera
     */
    private static class Contador {
        private int valor = 0;
    }

    /**
     * Guarda un error de escritura ocurrido dentro del recorrido.
     *
     * @author Jonathan Umaña Rivera
     */
    private static class ErrorEscritura {
        private IOException error = null;
    }

    /**
     * Carpeta por defecto: la del usuario + SuSalud_BI
     * (por ejemplo C:\Users\Nombre\SuSalud_BI).
     *
     * @author Jonathan Umaña Rivera
     * @return ruta de la carpeta
     */
    public static String carpetaPorDefecto() {
        return System.getProperty("user.home") + File.separator + "SuSalud_BI";
    }

    /**
     * Exporta expedientes.csv, citas.csv, medicamentos.csv e info.csv.
     *
     * @author Jonathan Umaña Rivera
     * @param arbol árbol de expedientes
     * @param carpeta carpeta de destino (se crea si no existe)
     * @return cantidad de filas exportadas
     * @throws IOException si no se puede escribir
     */
    public int exportar(ArbolExpedientes arbol, String carpeta) throws IOException {
        File directorio = new File(carpeta);
        if (!directorio.exists() && !directorio.mkdirs()) {
            throw new IOException("No se pudo crear la carpeta " + carpeta);
        }
        BufferedWriter expedientes = abrir(directorio, "expedientes.csv");
        BufferedWriter citas = abrir(directorio, "citas.csv");
        BufferedWriter medicamentos = abrir(directorio, "medicamentos.csv");
        expedientes.write("Cedula;Nombre;Edad;Genero;Segmento;CantidadCitas;CantidadMedicamentos");
        expedientes.newLine();
        citas.write("Cedula;Fecha;Anio;Medico;Diagnostico;Segmento;Genero");
        citas.newLine();
        medicamentos.write("Cedula;Fecha;Anio;Medicamento;Segmento");
        medicamentos.newLine();

        Contador filas = new Contador();
        ErrorEscritura fallo = new ErrorEscritura();
        arbol.recorrerInOrden(expediente -> {
            try {
                filas.valor = filas.valor + escribirExpediente(expediente, expedientes, citas, medicamentos);
            } catch (IOException e) {
                fallo.error = e;
            }
        });
        expedientes.close();
        citas.close();
        medicamentos.close();
        if (fallo.error != null) {
            throw fallo.error;
        }

        BufferedWriter info = abrir(directorio, "info.csv");
        info.write("FechaExportacion;Origen");
        info.newLine();
        info.write(formatoFecha.format(new Date()) + SEPARADOR + texto("Arbol Binario de Busqueda - Grupo 4"));
        info.newLine();
        info.close();
        return filas.valor;
    }

    /**
     * Escribe un expediente y sus listas internas.
     *
     * @author Jonathan Umaña Rivera
     * @param expediente expediente a exportar
     * @param expedientes archivo de expedientes
     * @param citas archivo de citas
     * @param medicamentos archivo de medicamentos
     * @return filas escritas
     * @throws IOException si no se puede escribir
     */
    private int escribirExpediente(Expediente expediente, BufferedWriter expedientes,
            BufferedWriter citas, BufferedWriter medicamentos) throws IOException {
        String segmento = Segmentacion.segmentoDe(expediente.getEdad());
        int filas = 1;
        expedientes.write(texto(expediente.getCedula()) + SEPARADOR + texto(expediente.getNombre()) + SEPARADOR
                + expediente.getEdad() + SEPARADOR + texto(expediente.getGenero()) + SEPARADOR
                + texto(segmento) + SEPARADOR + expediente.getHistoricoCitas().contarCitas() + SEPARADOR
                + expediente.getHistoricoMedicamentos().contarMedicamentos());
        expedientes.newLine();

        ListaCircular historico = expediente.getHistoricoCitas();
        NodoSimple nodo = historico.getPrimero();
        if (nodo != null) {
            do {
                CitaHistorica cita = (CitaHistorica) nodo.getDato();
                citas.write(texto(expediente.getCedula()) + SEPARADOR + formatoFecha.format(cita.getFecha())
                        + SEPARADOR + anio(cita.getFecha()) + SEPARADOR + texto(cita.getNombreDoctor())
                        + SEPARADOR + texto(cita.getDiagnostico()) + SEPARADOR + texto(segmento)
                        + SEPARADOR + texto(expediente.getGenero()));
                citas.newLine();
                filas++;
                nodo = nodo.getSiguiente();
            } while (nodo != historico.getPrimero());
        }

        historico = expediente.getHistoricoMedicamentos();
        nodo = historico.getPrimero();
        if (nodo != null) {
            do {
                MedicamentoPrescrito prescrito = (MedicamentoPrescrito) nodo.getDato();
                medicamentos.write(texto(expediente.getCedula()) + SEPARADOR
                        + formatoFecha.format(prescrito.getFecha()) + SEPARADOR + anio(prescrito.getFecha())
                        + SEPARADOR + texto(prescrito.getMedicamento()) + SEPARADOR + texto(segmento));
                medicamentos.newLine();
                filas++;
                nodo = nodo.getSiguiente();
            } while (nodo != historico.getPrimero());
        }
        return filas;
    }

    /**
     * Abre (o reemplaza) un archivo en UTF-8 con BOM, para que Excel y
     * Power BI muestren bien las tildes y la ñ.
     *
     * @author Jonathan Umaña Rivera
     * @param directorio carpeta
     * @param nombre nombre del archivo
     * @return el archivo listo para escribir
     * @throws IOException si no se puede abrir
     */
    private BufferedWriter abrir(File directorio, String nombre) throws IOException {
        BufferedWriter archivo = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(new File(directorio, nombre)), StandardCharsets.UTF_8));
        archivo.write('\uFEFF');
        return archivo;
    }

    /**
     * Pone un texto entre comillas y duplica las comillas internas.
     *
     * @author Jonathan Umaña Rivera
     * @param valor texto
     * @return texto listo para el CSV
     */
    private static String texto(String valor) {
        if (valor == null) {
            return "\"\"";
        }
        return "\"" + valor.replace("\"", "\"\"") + "\"";
    }

    /**
     * Año de una fecha.
     *
     * @author Jonathan Umaña Rivera
     * @param fecha fecha
     * @return año en cuatro dígitos
     */
    private String anio(Date fecha) {
        return new SimpleDateFormat("yyyy").format(fecha);
    }
}
