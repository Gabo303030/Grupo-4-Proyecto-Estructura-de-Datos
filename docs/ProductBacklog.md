# Product Backlog - Grupo 4

Backlog único para todo el proyecto. Los códigos US-01 a US-13 son los mismos de los issues del repositorio.

| Código | Avance | Nombre | Descripción | Responsable (s) |
|---|---|---|---|---|
| US-01 | 1 | Mostrar bienvenida y menú principal | Al ingresar, el sistema recibe al usuario con un mensaje de bienvenida y muestra el menú principal: Gestionar Llegada de Pacientes, Ayuda, Salir. | Daniela Villegas |
| US-02 | 1 | Mostrar submenú de llegada de pacientes | Submenú con: Seleccionar Ficha, Atender Paciente, Abandonar Cola de Pacientes, Mostrar Fichas Pendientes, Mostrar Quejas recibidas, Regresar. | Daniela Villegas |
| US-03 | 1 | Registrar paciente regular y generar ficha | Asigna una ficha consecutiva R1, R2, R3..., la muestra con "Su número de ficha es la:" e inserta en la cola de regulares la ficha, cédula, nombre y fecha y hora de llegada. | Daniela Villegas |
| US-04 | 1 | Registrar paciente preferencial y generar ficha | Asigna una ficha consecutiva P1, P2, P3... (secuencia separada de las R) e inserta al paciente en la cola de preferenciales. | Daniela Villegas |
| US-05 | 1 | Atender al siguiente paciente | Saca de la cola al paciente que corresponde: cada 2 preferenciales se atiende 1 regular cuando hay pacientes mezclados, respetando Primero en Llegar Primero en Salir. Muestra "Ficha # ... con cédula ... pasar a consulta médica." | Jonathan Umaña Rivera |
| US-06 | 1 | Abandonar la cola de pacientes | El paciente indica su ficha y el motivo de salida. Se elimina de la cola sin alterar a los demás y se muestra "Ficha # ... con cédula ... abandona la cola sin ser atendido (a)." | Gabriel Alvarez |
| US-07 | 1 | Registrar abandonos en la pila de quejas | Cada abandono se inserta en la Pila de Quejas con ficha, cédula, motivo y fecha y hora del abandono. | Gabriel Alvarez |
| US-08 | 1 | Mostrar fichas pendientes | Lista las dos colas: en verde las fichas de Paciente Regular y en naranja las de Paciente Preferencial. | Mathias Solan |
| US-09 | 1 | Mostrar quejas recibidas | Lista la Pila de Quejas con el formato "Ficha # ... con cédula ... abandona la cola sin ser atendido (a) a la fecha y hora dd/MM/yyyy HH:mm:ss por el siguiente motivo ...". | Mathias Solan |
| US-10 | 1 | Mostrar ayuda del sistema | Muestra la versión de la herramienta y quiénes desarrollaron la solución. | Mathias Solan |
| US-11 | 1 | Regresar al menú principal | La opción Regresar de los submenús vuelve al menú anterior. | Daniela Villegas |
| US-12 | 1 | Salir del sistema | La opción Salir del menú principal concluye la ejecución del programa. | Daniela Villegas |
| US-13 | 1 | Implementar las colas de pacientes | Dos colas (regulares y preferenciales) con la clase ColaDinamica vista en clase y la clase hija ColaPacientes. | Jonathan Umaña Rivera |
| US-14 | 2 | Corregir el Avance 1 con las clases del profesor | Reemplazar las clases genéricas propias por ColaDinamica y PilaDinamica vistas en clase, ajustando el Nodo, y pasar los métodos adicionales a clases hijas (ColaPacientes, PilaQuejas). | Jonathan Umaña Rivera, Gabriel Alvarez |
| US-15 | 2 | Agregar opciones nuevas al menú principal | Agregar al menú principal: Consulta de Bitácora de Citas del día y Consulta de Expediente único de Pacientes. | Daniela Villegas |
| US-16 | 2 | Mostrar al doctor los datos del paciente | Al atender, mostrar los datos de la ficha. Si el paciente no tiene expediente: "Paciente ... asiste a consulta por primera vez." Si tiene: mostrar cédula, nombre, edad y género. | Jonathan Umaña Rivera |
| US-17 | 2 | Registrar la cita y distribuir los datos | El doctor ingresa los datos del expediente (primera vez), la cita actual y los medicamentos. Al concluir se crea o actualiza el expediente con sus listas internas, se alimenta la bitácora y se muestra "Paciente ..., su cita ha concluido." | Jonathan Umaña Rivera |
| US-18 | 2 | Implementar la Bitácora de Citas del día | Lista Simple (clase del profesor + clase hija BitacoraCitas) con ficha, cédula, nombre, fecha de llegada y fecha de atención, insertando por cédula de menor a mayor. | Mathias Solan |
| US-19 | 2 | Consultar la Bitácora de Citas del día | Lista las citas atendidas en la sesión: verde de 1 a 30 segundos de espera, amarillo más de 30 segundos y menos de 1 minuto, rojo más de 1 minuto. | Mathias Solan |
| US-20 | 2 | Implementar el Expediente Único de Pacientes | Lista Doble Circular (clase del profesor + clase hija ExpedienteUnico) con cédula, nombre, edad y género, insertando por cédula de menor a mayor. | Daniela Villegas |
| US-21 | 2 | Implementar los históricos del expediente | Listas Simples Circulares dentro de cada expediente: Histórico de Citas (fecha, doctor, diagnóstico) e Histórico de Medicamentos Prescritos (fecha, medicamento). | Gabriel Alvarez |
| US-22 | 2 | Consultar el Expediente Único de Pacientes | Ver los expedientes uno por uno (información del paciente, histórico de citas e histórico de medicamentos) navegando hacia adelante y hacia atrás. | Daniela Villegas |
| US-23 | 2 | Actualizar la Ayuda | Actualizar la versión de la herramienta y los integrantes que presentan el avance. | Mathias Solan |
| US-24 | 2 | Actualizar la documentación | Product Backlog, diagrama de clases del Avance 2 integrado al del Avance 1 y Javadoc generado. | Mathias Solan |
| US-25 | 3 | Exportar datos para Power BI | Desde la Propuesta de Valor, exportar los datos del Árbol Binario de Búsqueda (expedientes, citas y medicamentos) a archivos CSV para un dashboard de Power BI. | Jonathan Umaña Rivera |
| US-26 | 3 | Dashboard de Power BI | Dashboard que lee los CSV exportados y muestra diagnósticos, segmentos de edad, médicos y medicamentos. Se actualiza con el botón Actualizar. | Jonathan Umaña Rivera |
| US-27 | 3 | Implementar el Expediente Único con ABB | Árbol Binario de Búsqueda con las clases Nodo y ArbolBinario del profesor (dato Expediente, ordenado por cédula) y la clase hija ArbolExpedientes (buscar por cédula, evitar repetidos, recorrido inorden). | Jonathan Umaña Rivera |
| US-28 | 3 | Cargar el archivo JSON en el ABB | Leer el archivo JSON del profesor y construir el ABB: cada nodo guarda los datos generales del paciente y sus listas internas de citas y medicamentos (EEDD del Avance 2). Lectura tolerante a errores de formato. | Jonathan Umaña Rivera |
| US-29 | 3 | Opción "Cargar Expediente desde Archivo" | Agregar al menú principal las opciones del Avance 3 y la pantalla que pide la ruta del JSON y muestra el resumen de la carga. | Jonathan Umaña Rivera |
| US-30 | 3 | Consultar los expedientes del ABB | Listar los expedientes del árbol en inorden y ver el detalle de uno (datos, histórico de citas y de medicamentos) buscándolo por cédula. | Jonathan Umaña Rivera |
| US-31 | 3 | Lista de conteos para los reportes | Lista Simple del profesor (dato Conteo, ordenada de mayor a menor) y clase hija ListaConteos para acumular diagnósticos, médicos y medicamentos. | Jonathan Umaña Rivera |
| US-32 | 3 | Análisis de enfermedades más frecuentes | Recorrer el árbol y retornar cuántas veces aparece cada diagnóstico, de mayor a menor. | Jonathan Umaña Rivera |
| US-33 | 3 | Segmentación de pacientes | Totalizar los pacientes en Menores de Edad (< 18), Adultos (18 a 64) y Adultos Mayores (65 o más). | Jonathan Umaña Rivera |
| US-34 | 3 | Detección de patrones | Consulta avanzada con 1 a 4 parámetros (rango de edad, diagnóstico, género y medicamento) que muestra una ficha con los parámetros y la cantidad de pacientes que los cumplen. | Jonathan Umaña Rivera |
| US-35 | 3 | Propuesta de Valor: tablero para la dirección médica | Indicadores generales, principales padecimientos por segmento de edad, alerta de polifarmacia, carga de trabajo por médico y exportación para Power BI. | Jonathan Umaña Rivera |
| US-36 | 3 | Actualizar la Ayuda y la documentación | Versión Avance 3 V 3.0.1 en la Ayuda, Product Backlog con las historias de los 3 avances, diagrama de clases completo y Javadoc generado. | Jonathan Umaña Rivera |
