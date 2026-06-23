# Sistema de Gestión Veterinaria SaaS

Este proyecto es un sistema de administración veterinaria desarrollado bajo especificaciones de nivel empresarial y estética **Modern SaaS (Shadcn UI)**. El sistema integra el control de mascotas, adoptantes, procesos de adopción, reportes avanzados y seguridad mediante un esquema de base de datos relacional H2.

## Requisitos del Sistema
* **Java:** JDK 21 o superior.
* **Maven:** Apache Maven 3.8 o superior (para compilación y empaquetado).
* **Dependencias Principales:**
  * **FlatLaf (FlatMacLightLaf):** Look and Feel moderno de macOS.
  * **MigLayout:** Gestión avanzada de rejilla y layouts fluidos.
  * **Ikonli:** Iconografía vectorial (Material Design Pack).
  * **LGoodDatePicker:** Componente moderno y seguro para la selección de fechas.
  * **H2 Database:** Base de datos relacional integrada.

## Pasos de Ejecución

### Ejecución en Modo Desarrollo
Para ejecutar la aplicación localmente en modo desarrollo, utilice el siguiente comando Maven en la raíz del proyecto:
```bash
mvn compile exec:java -Dexec.mainClass="org.example.Main"
```

### Empaquetado y Generación del Fat JAR
Para generar el archivo JAR autónomo y ejecutable con todas sus dependencias integradas:
1. Limpie y empaquete el proyecto:
   ```bash
   mvn clean package
   ```
2. Ejecute el archivo JAR generado en el directorio `target/`:
   ```bash
   java -jar target/Parcial2-1.0-SNAPSHOT-jar-with-dependencies.jar
   ```

## Credenciales por Defecto (Seed Data)
El sistema inicializa la base de datos con los siguientes usuarios de prueba:

| Rol / Empleado | Usuario | Contraseña | DNI |
| :--- | :--- | :--- | :--- |
| **Dr. Carlos Mendoza** | `carlos.mendoza` | `vet123` | `10000001` |
| **Dra. Laura Silva** | `laura.silva` | `vet456` | `10000002` |
| **Sofi Ramirez** | `sofi.ramirez` | `vet789` | `10000003` |

## Hitos Arquitectónicos

### 1. Patrón MVC (Model-View-Controller)
El sistema implementa una separación estricta de responsabilidades:
* **Models:** Entidades que modelan el negocio y la persistencia de datos (ej., `Mascota`, `Adoptante`, `EmpleadoEncargado`).
* **Views:** Componentes visuales organizados jerárquicamente utilizando `MigLayout` y estilizados nativamente mediante `FlatLaf` (ej., `LoginView`, `MascotasMasterDetailView`, `RegisterView`).
* **Controllers:** Orquestan la lógica del negocio, la validación de datos del lado del cliente y la comunicación bidireccional entre la interfaz gráfica de usuario y la persistencia de datos.

### 2. Base de Datos H2 Relacional
* Base de datos integrada con soporte para transacciones.
* Consultas SQL preparadas (`PreparedStatement`) mediante el uso obligatorio de `try-with-resources` para garantizar la seguridad de la información y prevenir fugas de recursos.
* Módulo de respaldo y backup que permite la exportación dinámica de la estructura y datos de la base de datos.

### 3. Polimorfismo en Lógica de Dominio
* Implementación de la jerarquía polimórfica `Recomendacion` -> `RecomendacionPerro`, `RecomendacionGato`, `RecomendacionAve`.
* Carga dinámica de cuidados específicos en tiempo de ejecución sin dependencias de condicionales visuales (`if/else`), mediante encapsulado de firmas funcionales.

### 4. Empaquetado Fat JAR (`maven-assembly-plugin`)
* Configuración del empaquetado autónomo que integra de forma compacta los assets, recursos SQL y librerías externas (FlatLaf, Ikonli, H2) en una sola entrega ejecutable.
