# Changelog - Fase 8: Rediseño UX/UI ABM Mascotas

## Descripción General
Se reestructuró completamente el módulo de Gestión de Mascotas para pasar de una disposición vertical obsoleta a un patrón moderno de **Master-Detail (Maestro-Detalle)** unificado en una sola pantalla. Se implementó una jerarquía polimórfica estricta para resolver recomendaciones de cuidados específicas de cada especie y se añadieron validaciones de campo inline de manera nativa sin el uso de condicionales visuales ni cuadros de diálogo intrusivos para errores.

---

## Cambios Realizados

### 1. Dominio y Lógica Polimórfica (`org.example.domain.recomendaciones`)
- **`Recomendacion`**: Clase abstracta base que expone el contrato para obtener listas de recomendaciones de cuidado específicas.
- **Implementaciones Concretas**:
  - `RecomendacionPerro`: Recomendaciones específicas de paseos, cepillados y vacunas de perros.
  - `RecomendacionGato`: Recomendaciones específicas de cajas de arena, rascadores y dieta felina.
  - `RecomendacionAve`: Recomendaciones específicas de jaula, semillas y agua para aves.
- **`EspecieItem`**: Clase de utilidad usada en comboboxes de especies que encapsula un `Supplier<Recomendacion>` para inicializar y resolver el comportamiento polimórfico en tiempo de ejecución sin usar condicionales `if/else` en la vista.

### 2. Componentes de Interfaz Gráfica (`org.example.ui.components` y `org.example.ui`)
- **`VetActionToolbar`**: JPanel superior con título "Gestión de Mascotas" en 24px Bold y botones nativos premium (Nueva Mascota, Exportar, Reporte).
- **`VetSearchBar`**: Panel con campo de texto que incluye placeholder oficial de FlatLaf y botón con icono de lupa (`MaterialDesignM.MAGNIFY`).
- **`VetPetList`**: Componente de lista basado en `JList` con renderizador personalizado que muestra iconos por especie (🐶/🐱/🐦), raza y nombre de la mascota, incluyendo un estado vacío ("No hay mascotas") que se oculta/muestra automáticamente.
- **`VetPetForm`**: Formulario de detalles con Datos Básicos (Nombre, Raza, Fecha Nacimiento, Especie) y Datos Físicos (Peso, Estado). Integra un mapa interno de etiquetas de error rojas (`#EF4444`) para validaciones visuales inline.
- **`VetRecommendationPanel`**: Contenedor dinámico que renderiza las viñetas del cuidado de forma polimórfica según la especie del combo.
- **`VetHistoryTable`**: Tabla de solo lectura que aloja la tabla de historial de adopciones relacionadas (`VetDataTable`) mapeando las columnas 'Fecha', 'Adoptante', 'Empleado'.
- **`MascotasMasterDetailView`**: Vista unificada distribuyendo los componentes mediante `MigLayout`.

### 3. Controlador y Orquestación (`org.example.controller`)
- **`MascotasMasterDetailControllerImpl`**:
  - Enlaza el `ListSelectionListener` de la lista maestro para volcar los datos seleccionados al formulario de detalle.
  - Realiza consultas automáticas en el hilo EDT mediante `SwingUtilities.invokeLater` a la base de datos a través de `AdopcionDAO.buscarPorMascotaId(...)` para refrescar el historial.
  - Filtra la lista en tiempo real mediante un `DocumentListener` conectado al input de búsqueda.
  - Gestiona el guardado validando datos en el controlador y determinando polimórficamente si es un alta o modificación.
  - Maneja la eliminación mediante diálogos de confirmación nativos.

### 4. Ajustes Críticos de Calidad y UX (Ajustes TL)
- **Normalización de Raza:** Reemplazo de campo de texto por un `JComboBox<String>` en `VetPetForm` que se actualiza dinámicamente según la especie seleccionada (Perro, Gato, Ave).
- **Peso Decimal:** Adaptación del input a formato decimal (ej. 0.5) con indicador visual y parseo robusto en el controlador que soporta el uso de comas (`replace(',', '.')`) y previene `NumberFormatException` no controladas.
- **Script de Datos de Prueba (Seed Data):** Creación de `seed-data.sql` para poblar la base de datos con un juego completo de datos (3 empleados, 5 adoptantes, 12 mascotas y 8 adopciones distribuidas en los últimos 6 meses). Se configuró `DatabaseInitializer` para ejecutarlo automáticamente si la base de datos se detecta vacía.

### 5. Limpieza de Deuda Técnica (Warnings)
- Se eliminaron las variables e importaciones no utilizadas de `TitledBorder` en `MascotasMasterDetailView`.
- Se eliminó el antiguo controlador e instancias de `MascotasControllerImpl` en `HomeControllerImpl`.
- Se corrigió el bug de compilación/ejecución causado por la constraint inválida `shrink!` de MigLayout, reemplazándola por `[]` nativo para tamaños preferidos.

---

## Estado del Roadmap
- **Fase 8: Rediseño UX/UI ABM Mascotas**: Completada [x]
- **Fase Final: Empaquetado y Entrega**: Pendiente [ ]
