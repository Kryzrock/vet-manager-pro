# Roadmap y Planificación del Proyecto (Sistema de Adopciones)

## Estado Actual
- **Fase Activa:** Fase 5 (Lógica de Negocio y Polimorfismo)
- **Objetivo Principal:** Implementar CRUDs completos con persistencia real y comportamiento polimórfico.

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

### [/] Fase 6: Sistema de Reportes Avanzados (EN PROGRESO)
- [x] Backend: ReportesDAO con SQL avanzado y esquema auditado en español.
- [ ] Interfaz Gráfica de Reportes (Dashboard de Métricas).
- [ ] Pruebas de integración completas.
- [ ] Generación de JAR ejecutable.
- [ ] Documentación final de usuario.

---

## 📝 Notas Técnicas y Hallazgos
- **Hito UI:** Se logró una estética de nivel profesional (9/10) usando FlatLaf y MigLayout.
- **Deuda Resuelta:** Se eliminaron las alucinaciones tipográficas y se estabilizó el renderizado del Sidebar.
- **Próximo Paso:** Conectar los `VetMetricCard` a consultas `COUNT(*)` reales de la base de datos.
