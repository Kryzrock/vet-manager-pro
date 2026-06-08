# Directivas Estrictas para el Agente (V2)

## Desarrollo de Interfaz
- **Estándar Visual:** Todo nuevo componente DEBE seguir la estética "Modern SaaS" (Shadcn UI Style): bordes de 1px, radios de 10px, paleta Slate/Sky Blue.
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
