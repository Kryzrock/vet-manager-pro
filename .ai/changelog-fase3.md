# Registro de Cierre - Fase 3: Refactorización y Arquitectura

Este documento resume los avances arquitectónicos logrados durante la Fase 3, enfocándose en la robustez del código y la eficiencia del sistema.

## 1. Inyección de Dependencias (DI)
**Concepto Educativo:** La Inyección de Dependencias es un patrón de diseño donde un objeto recibe otros objetos de los que depende (sus dependencias) en lugar de crearlos internamente.
**Aplicación:**
- **El Bug:** El `RegisterControllerImpl` fallaba con un `NullPointerException` porque intentaba usar un DAO que nunca fue inicializado.
- **La Solución:** En lugar de dejar que el controlador "adivine" o cree su propio DAO, el `LoginControllerImpl` ahora le "inyecta" la instancia correcta de `EmpleadoEncargadoDAO` al momento de su creación.
- **Beneficio:** Esto desacopla el código, facilita las pruebas unitarias y asegura que todos los componentes utilicen la misma instancia de servicio.

## 2. Patrón Singleton para la Conexión (DatabaseConnection)
**Concepto Educativo:** El patrón Singleton asegura que una clase tenga una única instancia y proporciona un punto de acceso global a ella.
**Aplicación:**
- **Antes:** Cada método de cada DAO abría una nueva conexión a H2 usando `DriverManager.getConnection()`. Esto es costoso en términos de rendimiento y memoria.
- **Ahora:** Creamos la clase `DatabaseConnection` que mantiene una única instancia de `Connection`. Todos los DAOs llaman a `DatabaseConnection.getConnection()`.
- **Beneficio:** 
    - **Eficiencia:** Se reduce drásticamente el overhead de abrir/cerrar conexiones.
    - **Centralización:** Si la URL o las credenciales cambian, solo se modifica un archivo.
    - **Estabilidad:** Evita el agotamiento de recursos del sistema operativo por conexiones mal cerradas.

## 3. Limpieza de MVC (Model-View-Controller)
**Concepto Educativo:** El principio de separación de responsabilidades dicta que la Vista solo debe ocuparse de la representación visual, mientras que el Controlador maneja la lógica y el flujo.
**Aplicación:**
- Se eliminaron fragmentos de lógica de validación y persistencia que residían en los archivos `.java` de las vistas Swing.
- Las vistas ahora solo exponen métodos `get` para los datos de entrada y métodos `setActionListener` para que el controlador reaccione a los eventos.
- **Beneficio:** El código es mucho más fácil de mantener. Si decidimos cambiar Swing por JavaFX o una interfaz web, la lógica de negocio en los controladores permanecerá intacta.
