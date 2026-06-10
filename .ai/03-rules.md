# Directivas Estrictas para el Agente (V2)

## Errores Críticos Swing/FlatLaf
- **PROHIBICIÓN TOTAL DE PSEUDO-CSS:** Queda estrictamente prohibido usar `FlatClientProperties.STYLE` con propiedades CSS imaginarias como `focusWidth`, `innerFocusWidth`, `borderWidth`, `arc`, `margin`, `padding`, etc.
- **Diseño Nativo:** Todo diseño (bordes, márgenes, estados de foco) DEBE realizarse mediante métodos nativos de Java Swing:
  - Bordes: `BorderFactory.create...`
  - Foco: `setFocusable(false)` o `setFocusPainted(false)`
  - Colores: Usar `Color.decode("#HEX")` o constantes como `Color.BLUE`. NUNCA pasar nombres de colores como strings (ej. "Blue") a métodos que esperan componentes de color.
- **Propiedades Válidas:** Solo utiliza propiedades documentadas oficialmente (ej. `placeholderText` para `JTextField`, `showRevealButton` para `JPasswordField`).

## Desarrollo de Interfaz
- **Estándar Visual:** Todo nuevo componente DEBE seguir la estética "Modern SaaS" (Shadcn UI Style).

- **Biblioteca VetComponents:** Antes de crear un panel complejo, verifica si puede ser abstraído en un componente reutilizable en `org.example.ui.components`.
- **Concurrencia:** Toda actualización de UI DEBE ocurrir en el EDT (`SwingUtilities.invokeLater`).

## Lógica de Negocio y Datos
- **CRUD Polimórfico:** Al implementar CRUDs de mascotas, utiliza la jerarquía `Mascota` -> `Gato`/`Perro` para manejar comportamientos específicos.
- **DAOs Seguros:** Uso obligatorio de `try-with-resources`. Prohibido el uso de `Statement` directo (usar siempre `PreparedStatement`).
- **Validación:** Validar datos en el controlador antes de enviarlos al servicio/DAO.

## Gestión de Proyecto
- **Roadmap:** Actualizar `05-roadmap.md` al finalizar cada tarea importante.
- **Changelogs:** Mantener un registro detallado por fase (`changelog-faseX.md`).
- **Git:** Commits atómicos siguiendo **Conventional Commits**. No commitear bases de datos (`.mv.db`).

## Anti-Alucinaciones
- **VetDataTable:** PROHIBIDO instanciar `VetDataTable` pasando arrays de columnas en el constructor. Siempre se debe usar el constructor vacío `new VetDataTable()` y luego inyectar un `DefaultTableModel` con las columnas y datos correspondientes mediante `.setModel()`.

## Definition of Done (DoD)
Ninguna fase o feature se considera COMPLETADA hasta que cumpla TODOS estos puntos:
1. El código compila sin errores y cumple estrictamente las reglas de UI (cero pseudo-CSS).
2. Se han superado las pruebas de integración pertinentes.
3. Se ha actualizado el Roadmap (.ai/05-roadmap.md) marcando con [x] las tareas exactas.
4. Documentación: Se DEBE redactar obligatoriamente el changelog de la fase (ej. .ai/changelog-faseX.md). Además, si hubo nuevos aprendizajes, decisiones de diseño o cambios de esquema, se deben actualizar los archivos .ai/03-rules.md, .ai/ui-ux-design-system.md o .ai/04-database-schema.md para reflejarlos.
