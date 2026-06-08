# Registro de Limpieza de Deuda Técnica - Fase 3

Este documento detalla las correcciones realizadas para eliminar los 19 problemas de compilación y advertencias del linter tras la refactorización de la Fase 2. Este proceso es fundamental para mantener la salud del código a largo plazo.

## 1. Código Inalcanzable (Unreachable Code)
**Ubicación:** `AdopcionDAOH2Impl.java`

**Problema:** El compilador detectó un `return false;` después de un bloque `try-catch` donde tanto el `try` (con un `return`) como el `catch` (lanzando una `RuntimeException`) garantizaban que el flujo nunca llegaría al final del método.
**Solución:** Se eliminó la instrucción redundante. Mantener código inalcanzable genera confusión sobre el flujo lógico y puede ocultar errores de diseño.

## 2. Prevención de Fugas de Recursos (Resource Leaks)
**Ubicación:** `DatabaseInitializer.java`

**Problema:** Los flujos de entrada (`InputStream`, `Reader`) no se cerraban explícitamente, lo que podía agotar los descriptores de archivos del sistema operativo.
**Solución:** Se implementó **try-with-resources** (disponible desde Java 7). Esta estructura garantiza que cualquier objeto que implemente `AutoCloseable` se cierre automáticamente al finalizar el bloque, incluso si ocurre una excepción.

## 3. Eliminación de Código Muerto
**Ubicación:** Múltiples DAOs, Modelos y Vistas.

**Problema:** Presencia de `imports` y variables declaradas que no se utilizaban.
**Solución:** Se realizó una limpieza exhaustiva. El código muerto aumenta la carga cognitiva del desarrollador, incrementa el tiempo de compilación innecesariamente y puede causar conflictos de nombres de clases.

## 4. Seguridad en Campos de Contraseña
**Ubicación:** `LoginView.java`

**Problema:** Uso de `getText()` en un `JPasswordField`.
**Solución:** Se cambió por `getPassword()`. `getText()` devuelve un `String`, el cual permanece en la memoria RAM de forma indeterminada hasta que el Garbage Collector lo limpie. `getPassword()` devuelve un `char[]`, que puede ser sobreescrito con ceros inmediatamente después de su uso, minimizando la ventana de vulnerabilidad ante volcados de memoria (memory dumps).

---

### Notas del Tech Lead
*   **Actualización de Entorno:** Se cambió la versión de Java de **14 a 21** en el `pom.xml` para alinear el compilador con el JRE local y aprovechar las mejoras de rendimiento y seguridad de la versión LTS más reciente.
*   **Limpieza Final:** Se eliminó el último import residual en `Main.java` para alcanzar un estado de cero advertencias.

---

## Hotfix: Patrón Singleton en Sesión de Usuario
**Ubicación:** `UserLogeado.java`

**Problema:** La aplicación lanzaba un `NullPointerException` durante el login porque el método `getInstance()` devolvía explícitamente `null` en lugar de la instancia creada. Además, la implementación carecía de mecanismos de seguridad para entornos multihilo, lo que podría derivar en la creación de múltiples instancias de la sesión.

**Solución:**
1.  **Lazy Initialization:** Se corrigió el retorno del método para que entregue la instancia de la clase.
2.  **Thread-Safety (Double-Checked Locking):** Se implementó un bloqueo de doble comprobación con un bloque `synchronized` y el modificador `volatile` en la variable de instancia.
    *   `volatile` asegura que los cambios realizados por un hilo en la instancia sean visibles inmediatamente para otros hilos.
    *   El doble chequeo minimiza la sobrecarga de sincronización, verificando si la instancia es nula antes y después de entrar al bloque sincronizado.

Esta implementación garantiza que solo exista una instancia de `UserLogeado` en toda la vida de la aplicación, evitando errores de estado nulo y asegurando la integridad de la sesión del usuario.
