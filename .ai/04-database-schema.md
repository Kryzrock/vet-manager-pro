# Esquema de Base de Datos H2 (Auditado)

### Tablas Principales
- **`MASCOTA`**:
  - `ID`: INT (PK)
  - `NOMBRE`: VARCHAR
  - `ESPECIE`: VARCHAR (Gato, Perro)        
  - `EDAD`: INT
  - `ESTADO`: VARCHAR (Disponible, Adoptado)
  - `FECHA_CREACION`: TIMESTAMP
  - `FECHA_MODIFICACION`: TIMESTAMP
  - `CREADO_POR`: VARCHAR
  - `MODIFICADO_POR`: VARCHAR
- **`ADOPTANTE`**:
  - `ID`: INT (PK)
  - `NOMBRE`: VARCHAR
  - `DNI`: VARCHAR (Unique)
  - `TELEFONO`: VARCHAR
  - `FECHA_CREACION`: TIMESTAMP
  - `FECHA_MODIFICACION`: TIMESTAMP
  - `CREADO_POR`: VARCHAR
  - `MODIFICADO_POR`: VARCHAR
- **`EMPLEADO`**:
  - `ID`: INT (PK)
  - `USERNAME`: VARCHAR (Unique)
  - `PASSWORD`: VARCHAR
  - `NOMBRE`: VARCHAR
  - `FECHA_CREACION`: TIMESTAMP
  - `FECHA_MODIFICACION`: TIMESTAMP
  - `CREADO_POR`: VARCHAR
  - `MODIFICADO_POR`: VARCHAR
- **`ADOPCION`**:
  - `ID`: INT (PK)
  - `ID_MASCOTA`: INT (FK -> MASCOTA)
  - `ID_ADOPTANTE`: INT (FK -> ADOPTANTE)
  - `ID_EMPLEADO`: INT (FK -> EMPLEADO)
  - `FECHA`: TIMESTAMP
  - `FECHA_CREACION`: TIMESTAMP
  - `FECHA_MODIFICACION`: TIMESTAMP
  - `CREADO_POR`: VARCHAR
  - `MODIFICADO_POR`: VARCHAR

### Inicialización
El esquema se inicializa mediante `src/main/resources/schema.sql` y es gestionado por `DatabaseInitializer`.
