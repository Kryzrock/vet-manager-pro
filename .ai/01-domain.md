# Dominio: Sistema de Gestión Veterinaria y Centro de Adopción (SaaS V2)

- **Core Business:** Gestión integral de mascotas, procesamiento de adopciones, administración de adoptantes y control de personal veterinario.
- **Entidades Principales:**
  - `Persona`: Clase base (Abstracta) para entidades humanas.
  - `Mascota`: Clase base para animales (Gato, Perro). Implementa lógica polimórfica para sonidos/comportamientos.
  - `Adoptante`: Persona que concreta una adopción.
  - `Adopcion`: Vínculo legal y administrativo entre una Mascota y un Adoptante.
  - `EmpleadoEncargado`: Usuario administrativo del sistema (Soporta Roles/Login).
- **Componentes de Interfaz (Dominio UI):**
  - `VetSidebar`: Navegación principal.
  - `VetHeader`: Contexto de usuario y búsqueda.
  - `VetMetricCard`: Visualización de KPIs del negocio.
