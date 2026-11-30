# 🗺️ Diseño de Regiones — Teoría de Grafos y Árbol Generador Mínimo

Aplicación de escritorio desarrollada en **Java** para la materia **Programación III** (Universidad Nacional de General Sarmiento). El sistema permite modelar países y sus divisiones administrativas como grafos ponderados sobre un mapa interactivo y particionar el territorio en $k$ regiones conexas minimizando los costos de conexión mediante algoritmos de **Árbol Generador Mínimo (AGM)** y **Búsqueda en Anchura (BFS)**.

---

## 📋 ¿Qué hace el proyecto?

Dado un país seleccionado y un conjunto de provincias/estados conectados mediante aristas con peso (distancia, costo de conexión o similitud), la aplicación resuelve el problema de **agrupamiento (clustering) basado en grafos**:

1. **Construcción del subgrafo:** Toma únicamente las provincias marcadas en el mapa y sus aristas incidentes.
2. **Árbol Generador Mínimo (Prim):** Calcula el AGM sobre el subgrafo seleccionado para obtener la red conexa de menor peso total.
3. **Partición en $k$ regiones:** Elimina las $k - 1$ aristas de mayor peso del AGM, generando un bosque de $k$ componentes conexas.
4. **Identificación de componentes (BFS):** Recorre el bosque resultante mediante Búsqueda en Anchura para agrupar y listar las provincias pertenecientes a cada región, permitiendo visualizar tanto las regiones obtenidas como el grafo original sobre el mapa.

---

## ✨ Funcionalidades implementadas

* **Selección de países y carga dinámica:** Carga automática de países disponibles, centrado de coordenadas y nivel de zoom en el mapa, junto con el listado de provincias correspondientes.
* **Gestión interactiva de vértices y aristas:**
  * Agregar y quitar marcadores de provincias sobre el mapa (impidiendo eliminar vértices que aún posean aristas incidentes).
  * Mostrar u ocultar etiquetas con los nombres de las provincias en el mapa.
  * Crear y eliminar aristas ponderadas (admitiendo pesos positivos y negativos, y bloqueando *loops* o aristas duplicadas).
  * Visualización en tiempo real de las aristas cargadas y sus pesos.
* **Cálculo y visualización de regiones:**
  * Partición del grafo en $k$ regiones conexas validando previamente conectividad y rango de $k$ ($1 \le k \le \vert{}V\vert{}$).
  * Alternancia visual entre el **grafo de regiones resultante** (bosque) y el **grafo original completo**.
* **Validación robusta y UI personalizada:**
  * Validación centralizada de entradas con manejo mediante excepciones (`IllegalArgumentException`).
  * Interfaz gráfica Swing personalizada con paleta de colores cálidos, botones redondeados y cuadros de diálogo propios (`DialogoAviso`).

---

## 🏗️ Arquitectura del Proyecto

El sistema está diseñado bajo el patrón arquitectónico **MVP (Model-View-Presenter)** combinado con el patrón **Facade** para desacoplar completamente la interfaz gráfica de la lógica de dominio y las estructuras de datos:

```text
src/
├── app/          # Punto de entrada de la aplicación (Main)
├── bridge/       # Capa Presenter y validación de entradas (Presenter, ValidadorEntrada)
├── data/         # Modelos de datos geográficos y lectura de recursos (Pais, Paises, Provincia, Provincias)
├── model/        # Lógica de negocio y algoritmos de grafos (Fachada, Grafo, Arista, AGM, BFS)
└── view/         # Componentes gráficos Swing (VistaPrincipal, PanelMapa, DialogoAviso, BotonRedondeado)
```

* **`model`:** Implementa `Grafo` mediante matriz de adyacencia simétrica (`Integer[][]`, usando `null` para ausencia de aristas y sin *loops*), `AGM` (algoritmo de Prim), `BFS` (conexidad y componentes conexas) y `Fachada` (punto único de acceso que traduce el dominio de provincias/regiones a índices de grafo).
* **`bridge`:** `Presenter` coordina los eventos de la vista y delega las validaciones de formato/estado a `ValidadorEntrada`.
* **`view`:** Contiene exclusivamente componentes visuales Swing y la integración con el mapa interactivo, sin lógica de negocio.

---

## 🛠️ Tecnologías y Herramientas Utilizadas

* **Lenguaje:** Java (JDK 17+)
* **Interfaz Gráfica:** Java Swing / AWT
* **Mapas Interactivos:** JMapViewer (renderizado de mapas y marcadores geográficos)
* **Testing Unitario:** JUnit 4 (`GrafoTest`, `AGMTest`, `BFSTest`)
* **IDE y Control de Versiones:** Eclipse IDE & GitLab

---

## 🚀 Cómo ejecutar el proyecto

### Requisitos previos
* Tener instalado **Java JDK 17** o superior.
* Contar con un IDE como **Eclipse** o **IntelliJ IDEA** (con soporte para JUnit 4 y la librería `JMapViewer` incluida en el *Build Path* del proyecto).

### Pasos desde Eclipse IDE
1. Clonar el repositorio:
   ```bash
   git clone <URL_DEL_REPOSITORIO>
   ```
2. En Eclipse, ir a **File > Import > Existing Projects into Workspace** y seleccionar la carpeta del proyecto.
3. Verificar que las librerías externas (`JMapViewer` y `JUnit 4`) estén configuradas en **Build Path > Configure Build Path**.
4. Ejecutar la clase principal `app.Main` (**Run As > Java Application**).

### Ejecución de pruebas unitarias
Para verificar la integridad de la estructura de grafos y los algoritmos:
1. Ir al paquete `model` (o carpeta de tests).
2. Seleccionar `GrafoTest.java` (o las suites de `AGM` y `BFS`) y ejecutar con **Run As > JUnit Test**.

---

## 👥 Autor

* **Carlos Alberto Iturri**