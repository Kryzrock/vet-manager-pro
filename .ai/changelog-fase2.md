# Changelog Educativo: Fase 2 - Auditoría Lógica de Negocio

Esta fase se centró en la integridad de los datos y la robustez del sistema frente a errores, implementando una arquitectura más profesional.

## 1. Introducción de la Capa de Servicio (Patrón MVC Completo)

*   **Error Original:** La lógica de negocio (validaciones de adopción) estaba ausente o se planeaba poner directamente en los DAOs o Controladores.
*   **Peligro:** Mezclar lógica de negocio en el DAO rompe el principio de responsabilidad única. Si la lógica está en el Controlador, no es reutilizable. Esto lleva a un código difícil de testear y mantener.
*   **Solución:** Se creó `org.example.service`. Ahora, los Controladores hablan con los Servicios, y los Servicios coordinan a los DAOs.
*   **Mejor Práctica:** Los DAOs solo deben encargarse del CRUD (Crear, Leer, Actualizar, Borrar). Toda validación de "negocio" (ej: "¿puede esta mascota ser adoptada?") debe vivir en el Servicio.

## 2. Integridad Relacional y Validación de Datos

*   **Error Original:** No había validación para evitar que una mascota fuera adoptada dos veces. Tampoco se verificaba si el adoptante o la mascota existían realmente en la base de datos antes de crear la adopción.
*   **Peligro:** Corrupción de datos. Podrías tener una mascota asignada a múltiples personas, o registros de adopción apuntando a IDs inexistentes, causando fallos en los listados y reportes.
*   **Solución:** Se implementó `AdopcionServiceImpl.registrarAdopcion()`, que realiza un chequeo exhaustivo:
    1.  Verifica nulos en el modelo.
    2.  Confirma la existencia del Adoptante en la BD.
    3.  Confirma la existencia de la Mascota en la BD.
    4.  Usa el nuevo método `estaMascotaAdoptada()` en el DAO para bloquear duplicados.
*   **Mejor Práctica:** Nunca confíes en que los datos que llegan de la UI son válidos o que la BD mantendrá la integridad solo por las claves foráneas; la lógica de aplicación debe ser la primera barrera.

## 3. Manejo de Excepciones y Experiencia de Usuario (UI Stability)

*   **Error Original:** Uso extensivo de `e.printStackTrace()` en los bloques `catch` de los DAOs.
*   **Peligro:** El desarrollador ve el error en la consola, pero el usuario no sabe por qué falló la acción (ej: hace clic en "Adoptar" y no pasa nada). Además, silenciar excepciones puede dejar la aplicación en un estado inconsistente.
*   **Solución:** 
    1.  Se eliminaron los `e.printStackTrace()` de los DAOs, reemplazándolos por `throw new RuntimeException(...)` para que el error se propague.
    2.  En el Controlador, se envuelven las llamadas al Servicio en bloques `try-catch` que muestran un `JOptionPane.showMessageDialog()` con el mensaje de error específico.
*   **Mejor Práctica:** Informa siempre al usuario de lo que falló de forma comprensible. Captura las excepciones en el punto más cercano a la UI para decidir cómo mostrarlas.

---
*Con estos cambios, el sistema es ahora "tolerante a fallos" y protege la consistencia de la base de datos.*
