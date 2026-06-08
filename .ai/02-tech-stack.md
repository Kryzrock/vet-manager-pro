# Stack Tecnológico y Arquitectura (V2)

- **Lenguaje:** Java 21 (LTS)
- **Build Tool:** Maven 3.x
- **UI Framework:** Java Swing / AWT
- **UI Enhancement:**
  - `FlatLaf` (v3.5.2): Look and Feel moderno (Temas Light/Dark).
  - `MigLayout`: Gestión de layouts flexible y precisa.
  - `Ikonli` (Material Design 2): Iconografía vectorial.
- **Base de Datos:** H2 Database Engine (v2.1.214) - Modo Embebido.
- **Arquitectura:**
  - **MVC (Modelo-Vista-Controlador)** estricto.
  - **DAO (Data Access Object)** con interfaces.
  - **Component-Driven UI**: Biblioteca interna `VetComponents`.
- **Patrones de Diseño:**
  - `Singleton`: Para conexiones de base de datos (`DatabaseConnection`).
  - `Factory/Interfaces`: Para la gestión de DAOs.
  - `Polimorfismo`: Aplicado en la jerarquía de `Mascota` (Gato/Perro).
