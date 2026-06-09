# UI/UX Design System: Modern Veterinary SaaS

## 1. Design Philosophy
Inspired by modern SaaS platforms like Linear, Notion, and Stripe, our design system follows the **Shadcn UI** aesthetic: clean, high-density, and focused on functional minimalism.

## 2. Branding & Color Palette (Sky Blue / Slate)
| Role | Color (HEX) | Intent |
| :--- | :--- | :--- |
| **Primary** | `#0EA5E9` | Sky Blue (Trust, Tech, Health) |
| **Surface** | `#F8FAFC` | Light Slate (App Background) |
| **Card/Sheet** | `#FFFFFF` | Pure White (Containers) |
| **Border** | `#E2E8F0` | Slate-200 (Dividers) |
| **Text Primary**| `#0F172A` | Deep Slate (Readability) |
| **Text Secondary**|`#64748B` | Slate-500 (Metadata/Muted) |
| **Success** | `#10B981` | Emerald (Recovery, Completed) |
| **Warning** | `#F59E0B` | Amber (Pending, Attention) |
| **Danger** | `#EF4444` | Rose (Errors, Alerts) |

## 3. Typography & Spacing
- **Font Family:** Inter (Primary) / Segoe UI (Fallback).
- **Density:** High-density SaaS standard.
- **Base Unit:** 8px (Atomic Design).
- **Sizing:**
  - **H1 (Page Title):** 24px, Semi-Bold.
  - **H2 (Section):** 16px, Bold.
  - **Body:** 13px, Regular.
  - **Metadata:** 11px, Medium.
- **Radius:**
  - `8px` for buttons and inputs.
  - `10px` for cards (Modern corner radius).
- **Shadows:** Soft Diffuse (0 1px 3px 0 rgba(0, 0, 0, 0.1)).

## 4. Architecture & Layout (3-Row Narrative)
The dashboard uses a structured 3-row architecture to provide a clear information hierarchy.

### Layout Structure
1. **Row 1: Metrics.** Summary cards with trend indicators.
2. **Row 2: Main Activity.** Primary data tables and secondary lists (e.g., Upcoming Consultations).
3. **Row 3: Critical Alerts.** Status-driven alerts for urgent attention.

### ASCII Wireframe
```text
+----------+------------------------------------------------------------+
| Sidebar  | [Search...]                                [Profile Dropv] |
+----------+------------------------------------------------------------+
| [O] Home |                                                            |
| [M] Pets |  ROW 1: METRICS                                            |
| [A] Adop |  [ Card: Total Pets ] [ Card: Adoptions ] [ Card: Revenue ]|
| [E] Empl |                                                            |
|          |  ROW 2: DATA & LISTS                                       |
|          |  +-----------------------------+  +---------------------+  |
|          |  | Recent Adoptions Table      |  | Upcoming Tasks      |  |
|          |  |                             |  | - Task 1            |  |
|          |  +-----------------------------+  +---------------------+  |
|          |                                                            |
| [?] Help |  ROW 3: ALERTS                                             |
| [X] Exit |  [ ! Low Stock ] [ ! Pending Follow-up ]                   |
+----------+------------------------------------------------------------+
```

## 5. Component Library (`org.example.ui.components`)
Visual logic is encapsulated into the **VetComponents** library:
- **`VetHeader`:** Global search and profile management.
- **`VetSidebar`:** Handles navigation with hover/active states.
  - *Active State:* Background `#E2E8F0`, Left Border `3px solid #0F172A`.
- **`VetMetricCard`:** Specialized for Row 1 with icons and stats.
- **`VetDataTable`:** High-density `JTable` with custom renderers.
- **`VetStatusBadge`:** Pill-shaped indicators for entity states.

## 6. Technical Implementation (Swing)
- **Look & Feel:** `FlatMacLightLaf` via FlatLaf.
- **HiDPI:** Support enabled for modern displays.
- **Layout Managers:** `MigLayout` for complex forms, `BorderLayout` for main shell.
- **Iconography:** **Ikonli** (Material Design / FontAwesome).

## 7. Reglas Estrictas Anti-Alucinaciones
Para mantener la estabilidad del sistema y evitar errores de compilación/ejecución:

1. **Fuentes:** PROHIBIDO usar constantes de fuente inexistentes en Java AWT (ej. `Font.MEDIUM`, `Font.SEMIBOLD`, `Font.REGULAR`). Usa ÚNICAMENTE:
   - `Font.PLAIN`
   - `Font.BOLD`
   - `Font.ITALIC`
2. **Validación:** PROHIBIDO usar `JOptionPane` para validaciones de formularios (campos vacíos, formatos). Usa SIEMPRE **Validación Inline** mediante etiquetas `JLabel` rojas (#EF4444) ocultas que se muestran dinámicamente.
3. **Fechas:** OBLIGATORIO usar `LGoodDatePicker` para cualquier campo de fecha. PROHIBIDO usar `JTextField` para entrada de fechas.
4. **Binding:** Todo campo de entrada debe tener un ID único para la gestión de errores inline.

## 8. Errores Críticos Swing/FlatLaf
- **PROHIBICIÓN TOTAL DE PSEUDO-CSS:** Estrictamente prohibido usar `FlatClientProperties.STYLE` con strings como `focusWidth`, `innerFocusWidth`, `borderWidth`, `arc`, `margin`, `padding`, etc.
- **Métodos Nativos:** Todo diseño (bordes, márgenes, colores) DEBE hacerse con métodos nativos de Java Swing:
  - `BorderFactory` para bordes.
  - `setBackground()`, `setForeground()` para colores.
  - `setFocusable(false)` o `setFocusPainted(false)` para quitar el foco visual.
  - `new Color(...)` o `Color.decode("#HEX")` para instanciar colores. **NUNCA** usar nombres de colores como strings (ej. "Blue").
