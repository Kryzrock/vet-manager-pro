# Changelog Educativo: Fase 1 - Estabilización y Arranque

¡Bienvenido al sistema! Esta fase se centró en convertir un prototipo inestable en una aplicación con bases profesionales. Aquí detallamos los errores encontrados, sus peligros y cómo los solucionamos.

## 1. Gestión de Dependencias y Build (`pom.xml`)

*   **Error Original:** El archivo `pom.xml` no declaraba explícitamente el plugin del compilador de Maven.
*   **Peligro:** Sin una versión fija del plugin y una configuración clara de `source`/`target`, el build depende del entorno del desarrollador. Esto causa errores de "clase no encontrada" o versiones de lenguaje incompatibles al compilar en diferentes máquinas.
*   **Solución:** Se añadió el `maven-compiler-plugin` versión `3.8.1` configurado para Java 14.
*   **Mejor Práctica:** Siempre declara los plugins de Maven para garantizar que el proyecto compile igual en cualquier lugar (Reproducibilidad).

## 2. Fugas de Conexiones (Connection Leaks) en DAOs

*   **Error Original:** Las conexiones a H2 se abrían y se cerraban manualmente en bloques `try-catch` estándar, o a veces ni siquiera se cerraban ante un error.
*   **Peligro:** Cada conexión abierta consume memoria y recursos del sistema. Si una excepción ocurre antes del cierre manual, la conexión queda "huérfana". Con el tiempo, la base de datos rechaza nuevas conexiones y la app colapsa.
*   **Solución:** Implementamos el patrón **try-with-resources**. Ahora, `Connection`, `PreparedStatement` y `ResultSet` se cierran automáticamente incluso si ocurre una excepción.
*   **Mejor Práctica:** Usa `try-with-resources` para cualquier objeto que implemente `AutoCloseable`.

## 3. Concurrencia en la Interfaz Gráfica (Swing Threading)

*   **Error Original:** La ventana `LoginView` se iniciaba directamente en el hilo `main`.
*   **Peligro:** Swing no es "thread-safe". Manipular la UI desde el hilo principal puede causar bloqueos (deadlocks) o que los botones y textos no se dibujen correctamente.
*   **Solución:** Envolvimos el arranque en `SwingUtilities.invokeLater()`. Esto delega la creación de la ventana al **Event Dispatch Thread (EDT)**, el hilo único y seguro para la UI.
*   **Mejor Práctica:** Nunca toques componentes de Swing fuera del EDT.

## 4. Inicialización de Base de Datos (DDL Fragmentado)

*   **Error Original:** Cada DAO tenía un string de SQL en su constructor para crear "su" propia tabla.
*   **Peligro:** Si un DAO no se usaba, su tabla no existía. Además, no se podían definir claves foráneas (Foreign Keys) porque no había garantía de qué tabla se crearía primero.
*   **Solución:** Centralizamos todo en `src/main/resources/schema.sql` y creamos un `DatabaseInitializer` que se ejecuta una sola vez al arrancar el programa.
*   **Mejor Práctica:** Mantén el esquema de tu base de datos centralizado y versionado para asegurar la integridad referencial.

---
*Este documento sirve como guía para mantener estos estándares en las siguientes fases.*
