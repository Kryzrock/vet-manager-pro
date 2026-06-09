# Changelog - Fase 5: Requerimientos Finales y CRUD Polimórfico

## Objetivos Alcanzados
- Implementación de herencia polimórfica en el modelo de dominio para Mascotas.
- Refactorización de la capa de persistencia para soportar el patrón *Single Table Inheritance*.
- Creación de una interfaz CRUD moderna basada en el Design System V2 (Shadcn Style).
- Integración de tipado fuerte para la gestión de fechas y validación inline.

## 1. Modelo de Dominio Polimórfico
- **Clase Base:** `Mascota` (abstracta) con atributos comunes (`id`, `nombre`, `raza`, `fechaNacimiento`, `peso`).
- **Subclases:** `Perro` y `Gato` con implementaciones específicas del método `obtenerRecomendacionesCuidado()`.
- **Contrato:** Definición de una lista inmutable de recomendaciones por especie mediante polimorfismo.

## 2. Persistencia (DAO)
- **MascotaDAOH2impl:** Refactorizado para manejar la lectura y escritura polimórfica.
- **Patrón Factory:** Implementación de un Factory Method interno que instancia la subclase correcta (`Perro` o `Gato`) basándose en el discriminador `tipoMascota` de la base de datos.
- **Esquema:** Actualización de `schema.sql` para incluir el campo `raza`.

## 3. Interfaz de Usuario (UI V2)
- **MascotasView:** Nueva vista principal con layout de dos columnas (Formulario ABM y Tabla de datos).
- **VetDataTable:** Componente de tabla optimizado para alta densidad y legibilidad.
- **Validación Inline:** Migración de `JOptionPane` a etiquetas de error contextuales (Slate/Red UX) para una experiencia SaaS más fluida.
- **DatePicker:** Integración de `LGoodDatePicker` para asegurar el tipado fuerte de fechas (`java.time.LocalDate`).

## 4. Controlador (MVC)
- **MascotasControllerImpl:** Orquestador de la lógica de negocio, validación y binding de datos.
- **Navegación:** Integración completa en el Dashboard principal mediante `HomeControllerImpl`.

## Blindaje Arquitectónico
- Actualización de `.ai/ui-ux-design-system.md` con reglas estrictas para prevenir errores de constantes de fuente y forzar estándares de validación y componentes.
