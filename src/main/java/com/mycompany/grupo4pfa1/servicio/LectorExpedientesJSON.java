package com.mycompany.grupo4pfa1.servicio;

import com.mycompany.grupo4pfa1.estructuras.arboles.ArbolExpedientes;
import com.mycompany.grupo4pfa1.modelo.CitaHistorica;
import com.mycompany.grupo4pfa1.modelo.Expediente;
import com.mycompany.grupo4pfa1.modelo.MedicamentoPrescrito;
import com.mycompany.grupo4pfa1.modelo.ResultadoCarga;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Carga el archivo JSON de expedientes del profesor en el Árbol Binario de
 * Búsqueda. Cada paciente se convierte en un Expediente (datos generales) y
 * sus citas y medicamentos se guardan en las listas internas del Avance 2.
 *
 * El archivo se recorre carácter por carácter (sin librerías de JSON ni
 * estructuras de Java). La lectura es tolerante: acepta los campos en
 * cualquier orden, ignora campos desconocidos y, si falta una coma entre dos
 * elementos (como pasa en el archivo del profesor entre el paciente 10 y el 11),
 * la agrega como advertencia y sigue leyendo.
 *
 * Formato esperado:
 * [ { "CEDULA", "NOMBRE", "EDAD", "GENERO",
 *     "CITAS": [ { "FECHA", "MEDICO", "DIAGNOSTICO" } ],
 *     "MEDICAMENTOS": [ { "FECHA", "MEDICAMENTO" } ] } ]
 *
 * @author Jonathan Umaña Rivera
 */
public class LectorExpedientesJSON {

    private String texto;
    private int posicion;
    private ResultadoCarga resultado;

    /**
     * Error de formato que impide seguir leyendo el archivo.
     *
     * @author Jonathan Umaña Rivera
     */
    public static class ErrorFormato extends Exception {

        private static final long serialVersionUID = 1L;

        /**
         * Crea el error con su mensaje.
         *
         * @author Jonathan Umaña Rivera
         * @param mensaje descripción del error
         */
        public ErrorFormato(String mensaje) {
            super(mensaje);
        }
    }

    /**
     * Lee el archivo y agrega sus expedientes al árbol. Los expedientes cuya
     * cédula ya está en el árbol no se repiten.
     *
     * @author Jonathan Umaña Rivera
     * @param ruta ruta del archivo JSON
     * @param arbol árbol donde se cargan los expedientes
     * @return resumen de la carga
     * @throws IOException si el archivo no se puede leer
     * @throws ErrorFormato si el contenido no tiene la forma esperada
     */
    public ResultadoCarga cargar(String ruta, ArbolExpedientes arbol) throws IOException, ErrorFormato {
        texto = Files.readString(Path.of(ruta), StandardCharsets.UTF_8);
        if (texto.startsWith("﻿")) {           // Quita la marca BOM si la trae.
            texto = texto.substring(1);
        }
        posicion = 0;
        resultado = new ResultadoCarga();

        saltarEspacios();
        esperar('[');
        boolean hayComa = true;
        boolean primero = true;
        while (true) {
            saltarEspacios();
            char c = actual();
            if (c == ']') {
                posicion++;
                break;
            } else if (c == ',') {
                hayComa = true;
                posicion++;
            } else if (c == '{') {
                if (!primero && !hayComa) {
                    resultado.agregarAdvertencia("Falta una coma antes del paciente de la linea "
                            + lineaActual() + "; se leyo igual.");
                }
                Expediente expediente = leerPaciente();
                guardar(expediente, arbol);
                primero = false;
                hayComa = false;
            } else {
                throw error("Se esperaba un paciente '{' o el final de la lista ']'");
            }
        }
        return resultado;
    }

    /**
     * Agrega el expediente al árbol si es válido y no está repetido.
     *
     * @author Jonathan Umaña Rivera
     * @param expediente expediente leído
     * @param arbol árbol de expedientes
     */
    private void guardar(Expediente expediente, ArbolExpedientes arbol) {
        if (expediente.getCedula() == null || expediente.getCedula().isEmpty()
                || !expediente.getCedula().matches("[0-9]+")) {
            resultado.agregarAdvertencia("Paciente sin cedula valida (" + expediente.getNombre()
                    + "); no se cargo.");
            return;
        }
        if (arbol.agregarExpediente(expediente)) {
            resultado.sumarCargado();
            resultado.sumarHistoricos(expediente.getHistoricoCitas().contarCitas(),
                    expediente.getHistoricoMedicamentos().contarMedicamentos());
        } else {
            resultado.sumarRepetido();
        }
    }

    /**
     * Lee un paciente: { "CEDULA": ..., "NOMBRE": ..., "EDAD": ..., "GENERO": ...,
     * "CITAS": [...], "MEDICAMENTOS": [...] }.
     *
     * @author Jonathan Umaña Rivera
     * @return el expediente con sus listas internas
     * @throws ErrorFormato si el paciente no tiene la forma esperada
     */
    private Expediente leerPaciente() throws ErrorFormato {
        Expediente expediente = new Expediente();
        int lineaInicio = lineaActual();
        esperar('{');
        while (true) {
            saltarEspacios();
            char c = actual();
            if (c == '}') {
                posicion++;
                break;
            } else if (c == ',') {
                posicion++;
                continue;
            }
            String clave = leerCadena().trim().toUpperCase();
            saltarEspacios();
            esperar(':');
            saltarEspacios();
            switch (clave) {
                case "CEDULA":
                    expediente.setCedula(leerValorTexto().trim());
                    break;
                case "NOMBRE":
                    expediente.setNombre(leerValorTexto().trim());
                    break;
                case "EDAD":
                    expediente.setEdad(convertirEdad(leerValorTexto(), lineaInicio));
                    break;
                case "GENERO":
                    expediente.setGenero(leerValorTexto().trim());
                    break;
                case "CITAS":
                    leerCitas(expediente);
                    break;
                case "MEDICAMENTOS":
                    leerMedicamentos(expediente);
                    break;
                default:
                    saltarValor();      // Campo desconocido: se ignora.
            }
        }
        if (expediente.getNombre() == null) {
            expediente.setNombre("(SIN NOMBRE)");
        }
        if (expediente.getGenero() == null) {
            expediente.setGenero("NO INDICADO");
        }
        return expediente;
    }

    /**
     * Lee la lista de citas y las agrega al histórico de citas del expediente.
     *
     * @author Jonathan Umaña Rivera
     * @param expediente expediente del paciente
     * @throws ErrorFormato si la lista no tiene la forma esperada
     */
    private void leerCitas(Expediente expediente) throws ErrorFormato {
        esperar('[');
        while (true) {
            saltarEspacios();
            char c = actual();
            if (c == ']') {
                posicion++;
                return;
            } else if (c == ',') {
                posicion++;
                continue;
            }
            int linea = lineaActual();
            String fecha = null;
            String medico = "";
            String diagnostico = "";
            esperar('{');
            while (true) {
                saltarEspacios();
                char d = actual();
                if (d == '}') {
                    posicion++;
                    break;
                } else if (d == ',') {
                    posicion++;
                    continue;
                }
                String clave = leerCadena().trim().toUpperCase();
                saltarEspacios();
                esperar(':');
                saltarEspacios();
                if (clave.equals("FECHA")) {
                    fecha = leerValorTexto();
                } else if (clave.equals("MEDICO")) {
                    medico = leerValorTexto().trim();
                } else if (clave.equals("DIAGNOSTICO")) {
                    diagnostico = leerValorTexto().trim();
                } else {
                    saltarValor();
                }
            }
            Date fechaCita = convertirFecha(fecha);
            if (fechaCita == null) {
                resultado.agregarAdvertencia("Cita con fecha invalida en la linea " + linea + "; no se cargo.");
            } else {
                expediente.getHistoricoCitas().agregarCita(new CitaHistorica(fechaCita, medico, diagnostico));
            }
        }
    }

    /**
     * Lee la lista de medicamentos y los agrega al histórico de medicamentos.
     *
     * @author Jonathan Umaña Rivera
     * @param expediente expediente del paciente
     * @throws ErrorFormato si la lista no tiene la forma esperada
     */
    private void leerMedicamentos(Expediente expediente) throws ErrorFormato {
        esperar('[');
        while (true) {
            saltarEspacios();
            char c = actual();
            if (c == ']') {
                posicion++;
                return;
            } else if (c == ',') {
                posicion++;
                continue;
            }
            int linea = lineaActual();
            String fecha = null;
            String medicamento = "";
            esperar('{');
            while (true) {
                saltarEspacios();
                char d = actual();
                if (d == '}') {
                    posicion++;
                    break;
                } else if (d == ',') {
                    posicion++;
                    continue;
                }
                String clave = leerCadena().trim().toUpperCase();
                saltarEspacios();
                esperar(':');
                saltarEspacios();
                if (clave.equals("FECHA")) {
                    fecha = leerValorTexto();
                } else if (clave.equals("MEDICAMENTO")) {
                    medicamento = leerValorTexto().trim();
                } else {
                    saltarValor();
                }
            }
            Date fechaMedicamento = convertirFecha(fecha);
            if (fechaMedicamento == null) {
                resultado.agregarAdvertencia("Medicamento con fecha invalida en la linea " + linea + "; no se cargo.");
            } else {
                expediente.getHistoricoMedicamentos().agregarMedicamento(
                        new MedicamentoPrescrito(fechaMedicamento, medicamento));
            }
        }
    }

    // ------------------------------------------------------------------
    // Lectura de bajo nivel
    // ------------------------------------------------------------------

    /**
     * Retorna el carácter actual sin avanzar.
     *
     * @author Jonathan Umaña Rivera
     * @return el carácter actual
     * @throws ErrorFormato si el archivo terminó antes de tiempo
     */
    private char actual() throws ErrorFormato {
        if (posicion >= texto.length()) {
            throw new ErrorFormato("El archivo termino antes de tiempo (linea " + lineaActual() + ").");
        }
        return texto.charAt(posicion);
    }

    /**
     * Salta espacios, tabuladores y cambios de línea.
     *
     * @author Jonathan Umaña Rivera
     */
    private void saltarEspacios() {
        while (posicion < texto.length() && Character.isWhitespace(texto.charAt(posicion))) {
            posicion++;
        }
    }

    /**
     * Verifica que el carácter actual sea el esperado y avanza.
     *
     * @author Jonathan Umaña Rivera
     * @param esperado carácter esperado
     * @throws ErrorFormato si el carácter es otro
     */
    private void esperar(char esperado) throws ErrorFormato {
        saltarEspacios();
        if (actual() != esperado) {
            throw error("Se esperaba '" + esperado + "' pero se encontro '" + actual() + "'");
        }
        posicion++;
    }

    /**
     * Lee un texto entre comillas, interpretando las secuencias de escape.
     *
     * @author Jonathan Umaña Rivera
     * @return el texto sin comillas
     * @throws ErrorFormato si no empieza con comillas o no se cierra
     */
    private String leerCadena() throws ErrorFormato {
        saltarEspacios();
        if (actual() != '"') {
            throw error("Se esperaba un texto entre comillas");
        }
        posicion++;
        String valor = "";
        while (true) {
            char c = actual();
            posicion++;
            if (c == '"') {
                return valor;
            }
            if (c == '\\') {
                char e = actual();
                posicion++;
                switch (e) {
                    case 'n': valor = valor + '\n'; break;
                    case 't': valor = valor + '\t'; break;
                    case 'r': valor = valor + '\r'; break;
                    case 'b': valor = valor + '\b'; break;
                    case 'f': valor = valor + '\f'; break;
                    case 'u':
                        if (posicion + 4 > texto.length()) {
                            throw error("Secuencia \\u incompleta");
                        }
                        valor = valor + (char) Integer.parseInt(texto.substring(posicion, posicion + 4), 16);
                        posicion = posicion + 4;
                        break;
                    default: valor = valor + e;  // \" \\ \/
                }
            } else {
                valor = valor + c;
            }
        }
    }

    /**
     * Lee un valor simple como texto: si viene entre comillas lo lee como
     * cadena; si no (números, true, false, null), lee hasta el siguiente
     * separador.
     *
     * @author Jonathan Umaña Rivera
     * @return el valor como texto ("" si es null)
     * @throws ErrorFormato si el valor no se puede leer
     */
    private String leerValorTexto() throws ErrorFormato {
        saltarEspacios();
        if (actual() == '"') {
            return leerCadena();
        }
        int inicio = posicion;
        while (posicion < texto.length()) {
            char c = texto.charAt(posicion);
            if (c == ',' || c == '}' || c == ']' || Character.isWhitespace(c)) {
                break;
            }
            posicion++;
        }
        String valor = texto.substring(inicio, posicion);
        return valor.equals("null") ? "" : valor;
    }

    /**
     * Salta un valor de cualquier tipo (texto, número, objeto o lista),
     * respetando los niveles de llaves y corchetes.
     *
     * @author Jonathan Umaña Rivera
     * @throws ErrorFormato si el valor no se puede leer
     */
    private void saltarValor() throws ErrorFormato {
        saltarEspacios();
        char c = actual();
        if (c == '"') {
            leerCadena();
        } else if (c == '{' || c == '[') {
            int nivel = 0;
            do {
                char d = actual();
                if (d == '"') {
                    leerCadena();
                    continue;
                }
                if (d == '{' || d == '[') {
                    nivel++;
                } else if (d == '}' || d == ']') {
                    nivel--;
                }
                posicion++;
            } while (nivel > 0);
        } else {
            leerValorTexto();
        }
    }

    /**
     * Convierte el texto de la edad a número.
     *
     * @author Jonathan Umaña Rivera
     * @param valor edad leída
     * @param linea línea del paciente (para la advertencia)
     * @return la edad, o 0 si no es válida
     */
    private int convertirEdad(String valor, int linea) {
        try {
            return (int) Math.round(Double.parseDouble(valor.trim()));
        } catch (NumberFormatException e) {
            resultado.agregarAdvertencia("Edad invalida en el paciente de la linea " + linea + "; se dejo en 0.");
            return 0;
        }
    }

    /**
     * Convierte la fecha del archivo (yyyy-MM-dd HH:mm:ss) a timestamp.
     * También acepta el formato con "T" y la fecha sin hora.
     *
     * @author Jonathan Umaña Rivera
     * @param valor fecha leída
     * @return la fecha, o null si no se pudo convertir
     */
    private Date convertirFecha(String valor) {
        if (valor == null) {
            return null;
        }
        String limpio = valor.trim().replace('T', ' ');
        String formato1 = "yyyy-MM-dd HH:mm:ss";
        String formato2 = "yyyy-MM-dd HH:mm";
        String formato3 = "yyyy-MM-dd";
        Date fecha = intentarFecha(limpio, formato1);
        if (fecha == null) {
            fecha = intentarFecha(limpio, formato2);
        }
        if (fecha == null) {
            fecha = intentarFecha(limpio, formato3);
        }
        return fecha;
    }

    /**
     * Intenta convertir una fecha con un formato.
     *
     * @author Jonathan Umaña Rivera
     * @param valor fecha en texto
     * @param patron formato de SimpleDateFormat
     * @return la fecha, o null si no coincide
     */
    private Date intentarFecha(String valor, String patron) {
        SimpleDateFormat formato = new SimpleDateFormat(patron);
        formato.setLenient(false);
        try {
            return formato.parse(valor);
        } catch (ParseException e) {
            return null;
        }
    }

    /**
     * Calcula la línea del archivo en la posición actual (para los mensajes).
     *
     * @author Jonathan Umaña Rivera
     * @return número de línea, empezando en 1
     */
    private int lineaActual() {
        int linea = 1;
        int limite = Math.min(posicion, texto.length());
        for (int i = 0; i < limite; i++) {
            if (texto.charAt(i) == '\n') {
                linea++;
            }
        }
        return linea;
    }

    /**
     * Crea un error de formato con la línea donde ocurrió.
     *
     * @author Jonathan Umaña Rivera
     * @param mensaje descripción del error
     * @return el error listo para lanzar
     */
    private ErrorFormato error(String mensaje) {
        return new ErrorFormato(mensaje + " (linea " + lineaActual() + ").");
    }
}
