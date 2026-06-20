# Changelog - Fase 7: Buscador Global e Integración

## Cambios Realizados
- **UI (ResultadosBusquedaView):** Implementada nueva vista para mostrar resultados globales usando VetDataTable y MigLayout.
- **Componentes (VetHeader):** Refactorizado para exponer el campo de búsqueda (JTextField) y permitir la inyección de listeners.
- **Controlador (BuscadorControllerImpl):** Implementada lógica de búsqueda que captura eventos de 'Enter', añade comodines ILIKE y actualiza la tabla de resultados.
- **Integración (HomeControllerImpl):** Orquestación del nuevo flujo de búsqueda y registro de la vista en el CardLayout principal con la clave 'BUSQUEDA'.

## Hallazgos Técnicos
- La consulta SQL en BuscadorDAOH2Impl ya manejaba comodines, pero se respetó la instrucción de añadirlos en el controlador para mayor seguridad en la capa de negocio.
- Se mantuvo la estética Shadcn UI/Modern SaaS en todos los nuevos componentes.

## Estado de la Fase
- [x] Buscador Global Funcional.
- [ ] Sistema de Backup (Pendiente).
