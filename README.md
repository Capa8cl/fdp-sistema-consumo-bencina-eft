# Examen Final: Sistema de Consumo de Bencina 🚗⛽

* **Autor:** Fabrizio Fernandini
* **Ramo:** Fundamentos de Programación
* **Sección:** 005A

## 📝 Descripción
Este proyecto corresponde al Examen Final de la asignatura. Consiste en una aplicación de escritorio desarrollada en Java diseñada para el control y análisis del rendimiento de combustible en flotas de vehículos. La aplicación calcula automáticamente la eficiencia de consumo en base a los kilómetros recorridos y los litros cargados, almacena los datos de manera persistente en un archivo plano (`.txt`), lee el historial al arrancar y provee un módulo avanzado de analítica para auditar vehículos con bajo rendimiento comercial.

---

## 🚀 Características y Componentes

* **Persistencia de Datos Automática:** Lectura y escritura optimizada sobre un archivo local (`vehiculos.txt`) mediante las clases nativas `FileReader`, `BufferedReader`, `FileWriter` y `BufferedWriter`. El historial se recupera automáticamente al iniciar la app.
* **Separación de Responsabilidades:** Arquitectura limpia dividida en paquetes independientes para el arranque (`sistemaconsumobencina.app`), la lógica de cálculo y archivos (`sistemaconsumobencina.logica`) y la interfaz visual (`sistemaconsumobencina.gui`).
* **Cálculo de Rendimiento en Tiempo Real:** Algoritmo matemático encargado de procesar la razón de eficiencia de combustible y formatear de manera estandarizada los decimales.
* **Filtros de Auditoría Operacional:** Sistema de alertas embebido capaz de aislar y listar exclusivamente los vehículos cuyo rendimiento sea crítico para la operación del negocio.

---

## 📊 Reglas de Negocio Aplicadas

El sistema procesa los datos ingresados bajo las siguientes normativas lógicas:
* **Persistencia Estructurada:** Cada registro se guarda en el archivo `vehiculos.txt` utilizando un formato plano delimitado por punto y coma (`;`):
  `[Patente];[Kilómetros];[Litros];[Rendimiento km/L]`
* **Criterio de Bajo Rendimiento:** El software evalúa de forma automática la eficiencia de cada auto. Si el rendimiento calculado es **menor a 10.00 km/L**, el vehículo es clasificado e indexado dentro del reporte de auditoría por consumo excesivo.

---

## 🛠️ Requisitos e Instalación
* Tener instalado el **Java Development Kit (JDK) versión 26** (Desarrollado y testeado en la versión de Java más reciente).
* Entorno gráfico compatible con **Java Swing**.

### 💻 Ejecución desde la Terminal
Al trabajar con un JDK moderno, puedes iniciar toda la aplicación modularizada con un único comando directo sin compilar componentes sueltos. Posiciónate en la carpeta raíz de tus códigos fuentes (`src`) y ejecuta:

```bash
java sistemaconsumobencina/app/Main.java
```

📝 Simulación de Flujos del Sistema
1️⃣ Registro y Persistencia Automática
Al ingresar un vehículo en el formulario con los siguientes datos:

Patente: BBCC11

km Recorridos: 250

Litros cargados: 31.2

El sistema calcula la relación de consumo (250 / 31.2), guarda físicamente la línea en el archivo de texto y refresca la interfaz mostrando de forma aislada el último movimiento:

```bash
--- ÚLTIMO REGISTRO ---
Patente: BBCC11
Kilómetros: 250
Litros: 31.2
Rendimiento: 8.01 km/L
```

2️⃣ Reportes Estadísticos de la Flota
Al presionar el botón Estadísticas, la capa lógica recorre secuencialmente el arreglo dinámico en memoria, calcula los balances generales y renderiza el reporte directamente en el área de datos:

```bash
--- Estadísticas (promedio, mínimo, máximo) ---

Promedio General: 12.45 km/L

Peor Rendimiento: 8.01 km/L (Patente: BBCC11)

Mejor Rendimiento: 16.20 km/L (Patente: HRGG45)
```

3️⃣ Auditoría de Rendimiento Crítico
Al hacer clic en Filtrar bajo Rendimiento, el software descarta los vehículos eficientes y expone únicamente aquellos que representan un gasto excesivo para la empresa (eficiencia menor a 10 km/L). Las líneas se acortan para evitar scrolls incómodos en la visualización:
```bash
--- VEHÍCULOS BAJO RENDIMIENTO (menor a 10 km/L) ---

Patente: BBCC11
Rendimiento: 8.01 km/L

Patente: DDFE22
Rendimiento: 9.15 km/L
```