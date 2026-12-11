# Dashboard de Power BI - Hospital "Su Salud" (Grupo 4, Avance 3)

Forma parte de la **Propuesta de Valor**. El programa recorre el **Árbol Binario de Búsqueda** y exporta sus datos a CSV (menú **6. Módulo de BI > 4. Propuesta de Valor > 5. Exportar datos para Power BI**). Este dashboard lee esos archivos. Cada vez que se vuelve a exportar, en Power BI Desktop se presiona **Inicio > Actualizar**.

En `datos_ejemplo` están los CSV exportados por el programa con el JSON del profesor (20 pacientes, 37 citas, 37 medicamentos).

| Archivo | Contenido |
|---|---|
| `expedientes.csv` | Cedula, Nombre, Edad, Genero, Segmento, CantidadCitas, CantidadMedicamentos |
| `citas.csv` | Cedula, Fecha, Anio, Medico, Diagnostico, Segmento, Genero |
| `medicamentos.csv` | Cedula, Fecha, Anio, Medicamento, Segmento |
| `info.csv` | FechaExportacion, Origen |

## 1. Parámetro con la carpeta

Power BI Desktop > **Inicio > Transformar datos** > **Administrar parámetros > Nuevo parámetro**:
- Nombre: `CarpetaDatos`, Tipo: Texto.
- Valor: la carpeta de los CSV, sin barra al final. Ejemplos: `C:\Users\Jonathan UR\SuSalud_BI` (donde exporta el programa) o la ruta de `docs\powerbi\datos_ejemplo` del repositorio.

## 2. Funciones de apoyo

**Inicio > Nuevo origen > Consulta en blanco > Editor avanzado**, pegar y renombrar.

**`fnLeerCSV`**
```
(archivo as text) as table =>
let
    Origen = Csv.Document(
        File.Contents(CarpetaDatos & "\" & archivo),
        [Delimiter = ";", Encoding = 65001, QuoteStyle = QuoteStyle.Csv]
    ),
    Encabezados = Table.PromoteHeaders(Origen, [PromoteAllScalars = true]),
    SinBOM = Table.TransformColumnNames(Encabezados, each Text.Replace(_, Character.FromNumber(65279), ""))
in
    SinBOM
```

**`fnFecha`**
```
(valor as nullable text) as nullable datetime =>
    if valor = null or valor = "" then null
    else DateTime.FromText(valor, [Format = "yyyy-MM-dd HH:mm:ss", Culture = "en-US"])
```

## 3. Tablas

**`Expedientes`**
```
let
    Fuente = fnLeerCSV("expedientes.csv"),
    Tipos = Table.TransformColumnTypes(Fuente, {{"Edad", Int64.Type}, {"CantidadCitas", Int64.Type}, {"CantidadMedicamentos", Int64.Type}})
in
    Tipos
```

**`Citas`**
```
let
    Fuente = fnLeerCSV("citas.csv"),
    Tipos = Table.TransformColumnTypes(Fuente, {{"Anio", Int64.Type}}),
    Fechas = Table.TransformColumns(Tipos, {{"Fecha", fnFecha, type datetime}})
in
    Fechas
```

**`Medicamentos`**
```
let
    Fuente = fnLeerCSV("medicamentos.csv"),
    Tipos = Table.TransformColumnTypes(Fuente, {{"Anio", Int64.Type}}),
    Fechas = Table.TransformColumns(Tipos, {{"Fecha", fnFecha, type datetime}})
in
    Fechas
```

**`Info`**
```
let
    Fuente = fnLeerCSV("info.csv"),
    Fechas = Table.TransformColumns(Fuente, {{"FechaExportacion", fnFecha, type datetime}})
in
    Fechas
```

La cédula queda como **texto**. Al terminar: clic derecho sobre `CarpetaDatos`, `fnLeerCSV` y `fnFecha` > desmarcar **Habilitar carga** > **Cerrar y aplicar**.

## 4. Relaciones

Vista **Modelo**: arrastrar `Expedientes[Cedula]` a `Citas[Cedula]` y a `Medicamentos[Cedula]` (uno a varios, filtro único).

## 5. Columnas calculadas

En `Expedientes` (**Nueva columna**), para ordenar los segmentos:
```
OrdenSegmento =
SWITCH ( Expedientes[Segmento], "Menores de Edad", 1, "Adultos", 2, "Adultos Mayores", 3 )
```
Seleccionar `Segmento` > **Ordenar por columna > OrdenSegmento**. Hacer lo mismo en `Citas` y `Medicamentos` con su columna `Segmento`.

## 6. Medidas

**Inicio > Especificar datos** > tabla vacía `Medidas` > Cargar. Con `Medidas` seleccionada, **Nueva medida**:

```
Pacientes = COUNTROWS ( Expedientes )
```
```
Citas atendidas = COUNTROWS ( Citas )
```
```
Medicamentos recetados = COUNTROWS ( Medicamentos )
```
```
Pacientes recurrentes = CALCULATE ( [Pacientes], Expedientes[CantidadCitas] >= 2 )
```
```
% recurrentes = DIVIDE ( [Pacientes recurrentes], [Pacientes] )
```
```
Edad promedio = AVERAGE ( Expedientes[Edad] )
```
```
Pacientes en polifarmacia = CALCULATE ( [Pacientes], Expedientes[CantidadMedicamentos] >= 3 )
```
```
Promedio citas por paciente = DIVIDE ( [Citas atendidas], [Pacientes] )
```
```
Última actualización =
"Datos exportados del ABB: " & FORMAT ( MAX ( Info[FechaExportacion] ), "dd/MM/yyyy HH:mm" )
```

Formato: `% recurrentes` como Porcentaje (1 decimal); `Edad promedio` y `Promedio citas por paciente` con 1 decimal.

## 7. Tema

**Vista > Temas > Examinar temas** > `tema_SuSalud.json`.

## 8. Páginas

**Página 1 - Resumen de la población**
- Tarjetas: `Pacientes`, `Citas atendidas`, `Medicamentos recetados`, `% recurrentes`, `Edad promedio`.
- Texto con `Última actualización` (arriba a la derecha).
- Anillo: Leyenda `Expedientes[Segmento]`, Valores `Pacientes` (equivale a la Segmentación del módulo de BI).
- Barras: Eje `Citas[Diagnostico]`, Valores `Citas atendidas`, filtro **N superior = 10** (equivale a Enfermedades más frecuentes).
- Columnas: Eje `Citas[Anio]`, Valores `Citas atendidas` (tendencia por año).

**Página 2 - Epidemiología**
- Matriz: Filas `Citas[Diagnostico]`, Columnas `Citas[Segmento]`, Valores `Citas atendidas` (principales padecimientos por segmento).
- Barras agrupadas: Eje `Citas[Diagnostico]`, Leyenda `Citas[Genero]`.
- Segmentadores: `Expedientes[Segmento]`, `Expedientes[Genero]`, `Citas[Anio]`, `Medicamentos[Medicamento]`. Con estos filtros se reproduce la Detección de patrones de forma visual.

**Página 3 - Gestión**
- Barras: Eje `Citas[Medico]`, Valores `Citas atendidas` (carga de trabajo por médico).
- Barras: Eje `Medicamentos[Medicamento]`, Valores `Medicamentos recetados`, N superior = 10.
- Tarjeta: `Pacientes en polifarmacia`.
- Tabla de alerta: `Expedientes[Nombre]`, `Edad`, `Segmento`, `CantidadMedicamentos`, con filtro de objeto visual `CantidadMedicamentos` mayor o igual a 3 y formato condicional en rojo para Adultos Mayores.

## 9. Demostración en la exposición

1. Correr el programa: opción 4 (cargar el JSON).
2. Opción 6 > 4 > 5: exportar para Power BI.
3. En Power BI: **Inicio > Actualizar**. Los totales deben coincidir con los reportes del programa (por ejemplo 20 pacientes; segmentación 4 / 12 / 4; Hipertensión arterial con 3 casos).

Guardar el archivo como `docs/powerbi/Dashboard_SuSalud.pbix`.
