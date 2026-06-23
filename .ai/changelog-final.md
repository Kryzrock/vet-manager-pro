# Changelog - Fase Final: Empaquetado y Entrega

## Descripción General
Esta fase concluye el desarrollo del sistema implementando mejoras críticas de accesibilidad y visualización en la interfaz de usuario, rediseñando la experiencia de autenticación (Login y Registro) bajo el estándar SaaS 2026, configurando la automatización para generar un ejecutable autónomo y redactando la documentación técnica del proyecto.

---

## Cambios Realizados

### 1. Hotfixes de Usabilidad (UX)
* **Simplificación de la Barra de Herramientas:** Se eliminó el botón redundant "Reporte" de [VetActionToolbar.java](file:///C:/Users/cagomez/Documents/GitHub/JavaTest/src/main/java/org/example/ui/components/VetActionToolbar.java) en la vista de Mascotas, evitando duplicidad con el módulo centralizado de reportes.
* **Compatibilidad de Pantalla:** Se envolvió el formulario de detalles de mascotas (`VetPetForm`) en un [JScrollPane](file:///C:/Users/cagomez/Documents/GitHub/JavaTest/src/main/java/org/example/ui/MascotasMasterDetailView.java#L49-L55) sin bordes ni cabeceras con barra de desplazamiento vertical autogestionable, garantizando la accesibilidad completa a los campos en pantallas de baja densidad o resolución limitada.

### 2. Autenticación Premium (Split Screen)
* **Login Moderno:** Se rediseñó [LoginView.java](file:///C:/Users/cagomez/Documents/GitHub/JavaTest/src/main/java/org/example/ui/LoginView.java) mediante un `MigLayout` estructurado en dos columnas de igual anchura (`[50%, fill][50%, fill]`).
  * **Columna Izquierda (Formulario):** Fondo blanco puro con placeholders de FlatLaf y botón primario color celeste marca (`#0EA5E9`).
  * **Columna Derecha (Hero Panel):** Color verde salvia pastel (`#A5C1B0`), textos en gris oscuro (`#333333`) para garantizar óptimo contraste accesible, e inclusión de la etiqueta vacía `lblIlustracion` expuesta con su correspondiente getter.
* **Registro Modal Estricto:** Se refactorizó [RegisterView.java](file:///C:/Users/cagomez/Documents/GitHub/JavaTest/src/main/java/org/example/ui/RegisterView.java) para heredar de `JDialog` en lugar de `JFrame`, obligando a la modalidad estricta al invocar `super(parent, title, true)`. 
  * Se vinculó el botón mediante la función `getBtnRegistrar()` en [RegisterControllerImpl.java](file:///C:/Users/cagomez/Documents/GitHub/JavaTest/src/main/java/org/example/controller/RegisterControllerImpl.java) para su correcta escucha de eventos.

### 3. Empaquetado Autónomo (Fat JAR)
* **Maven Assembly Plugin:** Configurado en [pom.xml](file:///C:/Users/cagomez/Documents/GitHub/JavaTest/pom.xml) el descriptor `jar-with-dependencies` dentro del ciclo `package` de Maven.
* **Clase Principal:** Declaración explícita de `org.example.Main` en la metadata del manifiesto para su ejecución automática de tipo doble-clic.

### 4. Documentación del Sistema
* **Manual de Inicio Rápido:** Generación de un [README.md](file:///C:/Users/cagomez/Documents/GitHub/JavaTest/README.md) en formato Markdown profesional en la raíz del proyecto. El documento detalla requisitos de JDK 21, comandos de compilación/ejecución, usuarios y claves por defecto cargados desde el archivo de datos de prueba `seed-data.sql` y desglose de los cuatro pilares arquitectónicos (MVC, H2 relacional, Polimorfismo y Empaquetado).

### 5. Hotfixes de Control de Calidad (QA RC1/RC2)
* **Bloqueo de Edición en Tablas:** Se sobrescribió `isCellEditable` retornando `false` en las tablas de Reportes para impedir la modificación accidental de celdas.
* **Limpiar Filtros en Reportes:** Integración de un botón de limpieza en `ReportesView` para resetear fechas y vaciar la grilla visual, llamando a `resetearVista()` desde `HomeControllerImpl`.
* **Solución de Crash de EDT por Inmutabilidad:** Corrección de un crash de EDT (`UnsupportedOperationException`) al seleccionar mascotas mediante la instanciación de un `DefaultComboBoxModel` basado en `java.util.Vector` mutable para el combo de Razas.
* **Carga Segura de Historial:** Envoltura robusta en bloques `try-catch` para la carga y renderizado del historial de adopciones en `MascotasMasterDetailControllerImpl` previniendo caídas del hilo gráfico.
* **Alineación Simétrica del Buscador:** Asignación de la misma altura (`h 36!`) para el textfield y botón de búsqueda en la cabecera `VetHeader`.
* **Diseño Adaptable en Reportes:** Reestructuración del panel de filtros en `ReportesView` implementando la propiedad `wrap` de MigLayout para evitar cortes visuales en pantallas angostas.
* **Navegación Directa de Búsqueda:** Adición de una columna "Acción" con renderizador y editor personalizados para un botón "Ver" que navega directamente a la mascota seleccionada.

### 6. Hotfixes QA Final
* **Resolución de Cierre Prematuro de ResultSet (Database):** Corrección en `AdopcionDAOH2Impl` (métodos `buscarPorMascotaId`, `obtenerAdopciones` y `obtenerAdopcionPorId`) donde las consultas anidadas a otros DAOs sobre la misma conexión estática compartida causaban el cierre de la conexión y por consiguiente de la declaración de ResultSet activa en bucle, arrojando `JdbcSQLNonTransientException: The object is already closed`. Se solucionó almacenando los identificadores intermedios en una lista temporal en memoria e instanciando los modelos de dominio fuera del ciclo de vida del cursor SQL.
* **Eliminación Definitiva de Inmutabilidad en UI (Crash EDT):** Se reemplazó el uso de `List.of()` en las recomendaciones de cuidado de las mascotas (`RecomendacionAve`, `RecomendacionGato`, `RecomendacionPerro` y los modelos `Ave`, `Gato`, `Perro`) por `new ArrayList<>(List.of(...))` mutables, previniendo crashes persistentes por `UnsupportedOperationException` cuando la UI intenta limpiar o alterar estas listas en el EDT.
* **Rediseño del Layout de Filtros (ReportesView):** Se reconstruyó el panel superior usando el MigLayout `insets 10, fillx`, con las restricciones de columnas `[][150!][][150!][push][]`. Los botones de filtrar y limpiar se movieron a un subpanel con altura fija de `h 35!` alineados simétricamente a la derecha.

---

## Estado del Roadmap
* **Fase Final: Empaquetado y Entrega**: Completada [x]
