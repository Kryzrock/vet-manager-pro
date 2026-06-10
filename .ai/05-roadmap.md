# Roadmap y Planificación del Proyecto (Sistema de Adopciones)

## Estado Actual
- **Fase Activa:** Fase 7 (Buscador Global y Backup)
- **Objetivo Principal:** Implementar funcionalidades transversales de búsqueda y seguridad de datos.

---

## Fases de Desarrollo

### [x] Fase 1: Estabilización y Arranque
- [x] Auditoría de dependencias y compatibilidad Java 21.
- [x] Script de inicialización `schema.sql`.
- [x] Conexión base de datos robusta con `try-with-resources`.

### [x] Fase 2: Auditoría Lógica de Negocio
- [x] Validación de Login y seguridad básica.
- [x] Integridad relacional en procesos de adopción.

### [x] Fase 3: Refactorización y Deuda Técnica
- [x] Centralización de conexión en `DatabaseConnection`.
- [x] Separación estricta de responsabilidades (MVC).

### [x] Fase 4: Modernización UI Premium (SaaS V2)
- [x] Implementación de biblioteca `VetComponents`.
- [x] Dashboard de 3 filas con métricas y alertas.
- [x] Refactorización de `HomeView` con estética Shadcn UI.
- [x] Sistema de navegación (Sidebar) con estados y Logout funcional.

### [x] Fase 5: CRUDs y Polimorfismo (COMPLETADA)
- [x] Implementar CRUD real de Mascotas (Soporte Gato/Perro).
- [x] Implementar CRUD de Adoptantes con validación de DNI.
- [x] Gestión de Adopciones vinculando DAOs reales.
- [x] Aplicar métodos polimórficos en la lógica de visualización de mascotas.

### [x] Fase 6: Sistema de Reportes Avanzados (COMPLETADA)
- [x] Backend: ReportesDAO con SQL avanzado y esquema auditado en español.
- [x] Interfaz Gráfica de Reportes (Dashboard de Métricas).

### [/] Fase 7: Buscador Global y Backup (EN PROGRESO)
- [x] Backend: BuscadorDAO con consultas UNION ILIKE.
- [x] UI: Integración del buscador en VetHeader.
- [ ] Utilidad de Backup: Exportación de base de datos SQL.

### [ ] Fase 8: Empaquetado y Entrega Final
- [ ] Pruebas de integración completas.
- [ ] Generación de JAR ejecutable.
- [ ] Documentación final de usuario.

---

## 📝 Notas Técnicas y Hallazgos
- **Hito UI:** Se logró una estética de nivel profesional (9/10) usando FlatLaf y MigLayout.
- **Definición de Terminado (DoD):** Se establecieron criterios estrictos para el cierre de fases.
- **Auditoría:** Todas las tablas cuentan ahora con campos de trazabilidad en español.
