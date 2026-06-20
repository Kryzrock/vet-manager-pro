# Plan de Arquitectura y Rediseño: Fase 8 - ABM Mascotas Master-Detail

Este documento define la arquitectura técnica y el diseño de experiencia de usuario (UX/UI) para la reestructuración completa del módulo de Gestión de Mascotas, bajo una interfaz unificada **Master-Detail** inspirada en plataformas modernas de SaaS (Stripe, Notion, Jira).

---

## 1. Arquitectura MVC y Flujo de Navegación

El rediseño reemplazará la interfaz vertical arcaica actual por una pantalla única de alta densidad que centraliza la navegación, edición y visualización de relaciones (adopciones).

```mermaid
graph TD
    subgraph View [Vista - org.example.ui]
        A[GestionMascotasView] --> B[VetActionToolbar]
        A --> C[VetSearchBar]
        A --> D[VetPetList]
        A --> E[VetPetForm]
        A --> F[VetRecommendationPanel]
        A --> G[VetHistoryTable]
    end

    subgraph Controller [Controlador - org.example.controller]
        H[MascotasControllerImpl]
    end

    subgraph Model [Modelo - org.example.models]
        I[Mascota]
        J[Perro]
        K[Gato]
        L[Recomendacion Hierarchy]
    end

    subgraph DB [Persistencia - org.example.DAO]
        M[MascotaDAO]
        N[AdopcionDAO]
    end

    H -->|Escucha Eventos UI| A
    H -->|Lee/Escribe Modelos| I
    H -->|Consulta Persistencia| M
    H -->|Obtiene Historial Adopciones| N
    A -->|Actualiza UI de Recomendaciones| L
```

### Flujo de Navegación
1. **Selección de Mascota:** Al seleccionar una mascota en `VetPetList`, se dispara un evento. El controlador carga los detalles en `VetPetForm` y actualiza `VetHistoryTable` consultando `AdopcionDAO`.
2. **Cambio de Especie:** Al alternar la especie en el combobox de `VetPetForm`, se actualiza automáticamente el `VetRecommendationPanel` llamando a la lógica polimórfica sin condicionales.
3. **Búsqueda Instantánea:** Cada pulsación de tecla en `VetSearchBar` filtra la lista `VetPetList` en tiempo real.
4. **Validación Inline:** Al presionar "Guardar", el controlador valida y muestra errores visuales usando `VetValidationLabel` sin interrumpir al usuario con ventanas emergentes (`JOptionPane`).

---

## 2. Jerarquía de Componentes a Crear

Los nuevos componentes se crearán en `org.example.ui.components` (o directamente dentro de la vista si son específicos de este módulo) siguiendo estrictamente el sistema de diseño:

### 1. `VetActionToolbar`
- **Ubicación:** Superior.
- **Función:** Contiene el título de la sección y acciones globales:
  - Botón `[ + Nueva Mascota ]` (limpia el formulario y enfoca el campo de nombre).
  - Botón `[ Exportar ]` (para exportar los datos visibles).
  - Botón `[ Reporte ]` (acceso directo a métricas del módulo).
- **Estilo:** Fondo blanco, borde inferior fino (`#E2E8F0`).

### 2. `VetSearchBar`
- **Ubicación:** Columna izquierda, sobre la lista.
- **Función:** Input de búsqueda de alta fidelidad con texto de marcador de posición (`"Buscar mascota..."`) e icono de lupa.
- **Estilo:** `JTextField` con borde redondeado nativo de FlatLaf y padding interno controlado.

### 3. `VetPetList`
- **Ubicación:** Columna izquierda, debajo del buscador.
- **Función:** Panel que muestra las mascotas existentes. Utiliza una lista de alta densidad con celdas personalizadas (`ListCellRenderer`).
- **Estilo:** 
  - Cada ítem mostrará un icono de especie (`🐶` o `🐱`), el nombre de la mascota y su raza.
  - Estado vacío: Si no hay mascotas coincidentes, muestra una etiqueta centralizada en Slate-500: *"No se encontraron mascotas"*.

### 4. `VetPetForm`
- **Ubicación:** Columna derecha (Detalle superior).
- **Función:** Agrupa campos mediante bordes con título estilizados en dos secciones lógicas:
  - **DATOS BÁSICOS:** `Nombre` (JTextField), `Especie` (JComboBox), `Raza` (JTextField), `Fecha Nacimiento` (DatePicker usando `LGoodDatePicker`).
  - **DATOS FÍSICOS:** `Peso` (JTextField), `Estado` (JComboBox: Disponible / Adoptado).
- **Validaciones:** Integra `VetValidationLabel` debajo de cada campo para retroalimentación en rojo (`#EF4444`).

### 5. `VetRecommendationPanel`
- **Ubicación:** Columna derecha, debajo del formulario.
- **Función:** Muestra recomendaciones dinámicas basadas en la especie de la mascota seleccionada o editada, demostrando polimorfismo puro.
- **Estilo:** Borde suave, fondo slate claro (`#F8FAFC`), texto alineado con viñetas temáticas (`🐶` o `🐱`).

### 6. `VetValidationLabel`
- **Ubicación:** Debajo de cada campo del formulario.
- **Función:** Label oculta por defecto (`setVisible(false)`). Se activa dinámicamente con el mensaje de error.
- **Estilo:** Fuente `Inter` de 11px, color `#EF4444` (Rose-500), sin bordes complejos.

### 7. `VetHistoryTable`
- **Ubicación:** Panel inferior (ocupa el ancho completo).
- **Función:** Tabla de solo lectura que detalla el historial de adopciones relacionadas con la mascota seleccionada.
- **Estilo:** `VetDataTable` integrada dentro de un contenedor scrollable sin bordes toscos.

---

## 3. Polimorfismo Académico Obligatorio (Recomendaciones)

Para cumplir con el requerimiento académico de cero condicionales en la UI, se implementará la siguiente estructura:

### Clase Abstracta `Recomendacion`
```java
package org.example.models.Mascotas.recomendaciones;

import java.util.List;

public abstract class Recomendacion {
    public abstract String getIconoEspecie();
    public abstract String getTituloSeccion();
    public abstract List<String> getRecomendacionesGenerales();
}
```

### Implementaciones Concretas
```java
// RecomendacionPerro.java
public class RecomendacionPerro extends Recomendacion {
    @Override
    public String getIconoEspecie() { return "🐶"; }
    @Override
    public String getTituloSeccion() { return "Recomendaciones para Perros"; }
    @Override
    public List<String> getRecomendacionesGenerales() {
        return List.of(
            "Paseos diarios de al menos 30 minutos.",
            "Vacunación obligatoria anual contra la rabia.",
            "Alimentación adaptada a su tamaño y nivel de actividad."
        );
    }
}

// RecomendacionGato.java
public class RecomendacionGato extends Recomendacion {
    @Override
    public String getIconoEspecie() { return "🐱"; }
    @Override
    public String getTituloSeccion() { return "Recomendaciones para Gatos"; }
    @Override
    public List<String> getRecomendacionesGenerales() {
        return List.of(
            "Mantener caja de arena limpia y en lugar tranquilo.",
            "Proveer rascadores verticales para evitar estrés.",
            "Asegurar visitas periódicas al veterinario para control renal."
        );
    }
}
```

### Patrón de Registro Polymorph (Cero Condicionales en Vista)
En el JComboBox del formulario se inyectarán objetos del tipo `EspecieItem` en lugar de Strings planos:

```java
public class EspecieItem {
    private final String nombre;
    private final java.util.function.Supplier<Recomendacion> recomendacionSupplier;

    public EspecieItem(String nombre, java.util.function.Supplier<Recomendacion> recomendacionSupplier) {
        this.nombre = nombre;
        this.recomendacionSupplier = recomendacionSupplier;
    }

    public Recomendacion crearRecomendacion() {
        return recomendacionSupplier.get();
    }

    @Override
    public String toString() {
        return nombre;
    }
}
```

Al inicializar el ComboBox en `VetPetForm`:
```java
cbEspecie.addItem(new EspecieItem("Perro", RecomendacionPerro::new));
cbEspecie.addItem(new EspecieItem("Gato", RecomendacionGato::new));
```

Al cambiar la selección, el panel se refresca invocando el comportamiento polimórfico de forma natural:
```java
cbEspecie.addActionListener(e -> {
    EspecieItem selected = (EspecieItem) cbEspecie.getSelectedItem();
    if (selected != null) {
        Recomendacion rec = selected.crearRecomendacion();
        recommendationPanel.mostrarRecomendacion(rec); // Llama a métodos de rec sin un solo "if"
    }
});
```

---

## 4. Diseño del Layout en Swing (MigLayout Grid)

Para lograr la UI moderna "Master-Detail" con secciones bien distribuidas, utilizaremos `MigLayout` con la siguiente definición de filas y columnas en el panel principal:

```java
// Layout Principal
setLayout(new MigLayout("fill, insets 20 24 24 24, gap 16", "[320!]16[grow, fill]", "[shrink!]12[grow, fill]16[200!]"));
```

### Distribución de Componentes en el Grid:
1. **Toolbar superior (`VetActionToolbar`):** `cell 0 0 2 1` (ocupa ambas columnas en la fila 0).
2. **Master Panel (Buscador + Lista):** `cell 0 1` (ancho fijo de 320px, alto dinámico).
   - Internamente gestiona `VetSearchBar` en la parte superior y `VetPetList` debajo ocupando el espacio restante.
3. **Detail Panel (Formulario + Recomendaciones):** `cell 1 1` (se expande horizontalmente, alto dinámico).
   - Contiene a `VetPetForm` en la sección superior y `VetRecommendationPanel` inmediatamente debajo.
4. **Historial de Adopciones (`VetHistoryTable`):** `cell 0 2 2 1` (ocupa ambas columnas en el fondo, con altura fija de 200px para evitar scrolls excesivos).

---

## 5. Reglas Técnicas Críticas (FlatLaf y Swing)

1. **Cero Pseudo-CSS:** Queda terminantemente prohibido utilizar `FlatClientProperties.STYLE` para modificar bordes, márgenes o colores a través de pseudo-propiedades inexistentes.
2. **Bordes y Colores Nativos:**
   - Líneas de separación y tarjetas: `BorderFactory.createLineBorder(Color.decode("#E2E8F0"), 1)`.
   - Padding interno en formularios: `BorderFactory.createEmptyBorder(12, 16, 12, 16)`.
   - Botones planos Shadcn UI:
     - Botón Primario: Fondo `#0EA5E9`, texto blanco, `setFocusPainted(false)`.
     - Botón Secundario/Eliminar: Fondo blanco, texto `#EF4444` (Rose-500), borde `#FCA5A5`, `setFocusPainted(false)`.
3. **Manejo de Fechas:** Integración obligatoria de `LGoodDatePicker` configurado de la siguiente manera:
   ```java
   DatePickerSettings settings = new DatePickerSettings();
   settings.setAllowEmptyDates(false);
   settings.setFormatForDatesCommonEra("dd/MM/yyyy");
   DatePicker datePicker = new DatePicker(settings);
   ```
4. **Concurrencia:** Toda actualización de datos del modelo a la UI se ejecutará dentro del hilo EDT mediante `SwingUtilities.invokeLater`.
