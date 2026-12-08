<div align="center">

# 🔧 TallerMecanico

### Gestión integral de un taller mecánico

**Java · JavaFX · JDBC · MySQL · Maven**

![Java](https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/JavaFX-25-3776AB?style=for-the-badge)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Apache_Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![MVC](https://img.shields.io/badge/Arquitectura-MVC-208B65?style=for-the-badge)

*Una aplicación de escritorio para organizar clientes, vehículos, reparaciones y recambios desde un único lugar.*

[Funcionalidades](#-funcionalidades) · [Arquitectura](#-arquitectura) · [Instalación](#-instalación-y-ejecución) · [Autores](#-autores)

</div>

---

## 📖 Sobre el proyecto

**TallerMecanico** es un proyecto académico desarrollado en equipo para aplicar la programación orientada a objetos y el acceso a bases de datos relacionales en una aplicación realista de gestión.

Su objetivo es centralizar la información del taller, facilitar el seguimiento de las reparaciones y consultar los datos del almacén sin depender de registros manuales dispersos.

La aplicación utiliza JavaFX para la interfaz gráfica, JDBC para comunicarse con MySQL y los patrones **MVC, DAO y Singleton** para organizar el código.

## ✨ Funcionalidades

| Módulo | Funcionalidad |
| :--- | :--- |
| 👥 **Clientes** | Registro y gestión de los datos de contacto. |
| 🚗 **Vehículos** | Gestión de vehículos, propietarios, matrículas y kilometraje. |
| 🧑‍🔧 **Mecánicos** | Registro de trabajadores y especialidades. |
| 🔧 **Reparaciones** | Gestión de fechas, estados, vehículo, mecánico y mano de obra. |
| 📦 **Recambios** | Gestión del catálogo, referencias, precios y existencias. |
| 🧾 **Detalles de reparación** | Asociación de recambios a reparaciones, cantidades y precios históricos. |
| 🔍 **Consultas avanzadas** | Filtros, relaciones entre tablas y cálculo de costes. |

Los módulos representan el alcance del proyecto. La integración final de las pantallas, el resumen de inicio y las transacciones de stock deben verificarse antes de la entrega.


## 🛠️ Tecnologías utilizadas

| Tecnología | Uso |
| :--- | :--- |
| Java 25 | Lógica y programación orientada a objetos |
| JavaFX 25 / FXML | Interfaz gráfica de escritorio |
| JDBC / MySQL Connector/J | Acceso a datos mediante SQL |
| MySQL | Persistencia relacional |
| Maven | Dependencias, compilación y ejecución |
| Git y GitHub | Control de versiones y colaboración |

## 🏗️ Arquitectura

El proyecto separa las responsabilidades siguiendo el patrón **Modelo–Vista–Controlador**.

```mermaid
flowchart TD
    U[Usuario] --> V[Vista · JavaFX / FXML]
    V --> C[Controladores Java]
    C --> D[DAO]
    D --> E[Entidades Java]
    D --> S[MySQLConnection · Singleton]
    S --> B[(MySQL)]
    B -. ResultSet .-> D
    D -. Objetos .-> C
    C -. Actualización .-> V
```

- **Modelo:** entidades, DAO, conexión y enumeraciones.
- **Vista:** archivos FXML situados en `src/main/resources/fxml`.
- **Controlador:** eventos, validaciones, navegación y actualización de las tablas.
- **DAO:** encapsula las operaciones CRUD y consultas parametrizadas mediante `PreparedStatement`.
- **Singleton:** centraliza el acceso a una conexión compartida con MySQL.

### Estructura del proyecto

```text
TallerMecanico/
├── src/
│   └── main/
│       ├── java/org/example/model/
│       │   ├── connection/       # Conexión JDBC
│       │   ├── controller/       # Controladores JavaFX
│       │   ├── DAO/              # Acceso a datos
│       │   ├── entity/           # Entidades del taller
│       │   ├── utils/            # Estados de reparación
│       │   └── Principal.java    # Punto de entrada
│       └── resources/
│           └── fxml/             # Vistas de la aplicación
├── config.example.properties     # Plantilla de conexión
├── config.properties             # Configuración local (privada)
├── .gitignore
├── pom.xml
└── README.md
```

## 🗄️ Base de datos

La base de datos `taller_mecanico` está formada por seis tablas. La relación N:M entre reparaciones y recambios se resuelve mediante `detalle_reparacion`, que conserva la cantidad y el precio unitario aplicado.

```mermaid
erDiagram
    CLIENTE ||--o{ VEHICULO : posee
    VEHICULO ||--o{ REPARACION : recibe
    MECANICO ||--o{ REPARACION : realiza
    REPARACION ||--o{ DETALLE_REPARACION : contiene
    RECAMBIO ||--o{ DETALLE_REPARACION : aparece_en
```

### Impedancia objeto-relacional

En MySQL las relaciones se representan mediante claves foráneas. En Java, `Vehiculo` contiene un objeto `Cliente`, y `Reparacion` contiene objetos `Vehiculo` y `Mecanico`.

Los DAO transforman las filas de un `ResultSet` en objetos relacionados, sin necesidad de crear clases DTO adicionales.

## 🔎 Consultas avanzadas

| Consulta | Técnicas SQL |
| :--- | :--- |
| Vehículos con sus propietarios | `JOIN` |
| Reparaciones con vehículo, cliente y mecánico | `JOIN`, alias |
| Vehículos sin reparaciones | `LEFT JOIN`, `IS NULL` |
| Recambios con stock bajo | `WHERE`, `ORDER BY` |
| Recambios más utilizados | `JOIN`, `GROUP BY`, `SUM` |
| Coste total de una reparación | `LEFT JOIN`, `SUM`, `COALESCE` |
| Búsquedas por precio, kilometraje y fechas | `BETWEEN` |

<details>
<summary><b>Ver ejemplo SQL: vehículos sin reparaciones</b></summary>

```sql
SELECT v.*, c.dni, c.nombre, c.apellidos, c.telefono, c.email
FROM vehiculo v
JOIN cliente c ON v.id_cliente = c.id_cliente
LEFT JOIN reparacion r ON v.id_vehiculo = r.id_vehiculo
WHERE r.id_reparacion IS NULL;
```

El primer `JOIN` recupera al propietario. El `LEFT JOIN` conserva los vehículos sin reparaciones, y `IS NULL` selecciona únicamente los que no tienen coincidencias.

El DAO devuelve una lista de objetos `Vehiculo` con su correspondiente `Cliente`.

</details>

## 🚀 Instalación y ejecución

### 1. Requisitos previos

- JDK 25.
- Apache Maven.
- Servidor MySQL en funcionamiento.
- IntelliJ IDEA u otro IDE Java (opcional).

### 2. Obtener el proyecto

Clona el repositorio mediante el botón **Code** de GitHub, o descarga el ZIP y descomprímelo. Abre una terminal en la carpeta que contiene `pom.xml`.

Comprueba las versiones instaladas:

```bash
java -version
mvn -version
```

### 3. Preparar MySQL

Ejecuta el script SQL de creación de tablas del proyecto y, opcionalmente, el script de datos de prueba.

La base de datos debe llamarse `taller_mecanico`.

### 4. Configurar la conexión

Copia `config.example.properties` como `config.properties` en la raíz del proyecto y adapta los valores a tu instalación:

```properties
db.url=jdbc:mysql://localhost:3307/taller_mecanico
db.user=TU_USUARIO
db.password=TU_CONTRASEÑA
```

### 5. Compilar y ejecutar

```bash
mvn clean compile
mvn javafx:run
```

La clase principal es `org.example.model.Principal`.

## 👨‍💻 Autores

| Sergio Aguilar Alférez | 
| Nombre del integrante 2 | 


## 🔮 Posibles mejoras

- Gestión de citas y proveedores.
- Facturación y exportación a PDF.
- Autenticación y permisos de usuario.
- Estadísticas y avisos automáticos de almacén.
- Pruebas automatizadas y mejoras de accesibilidad.

---

<div align="center">

**🔧 TallerMecanico**

*Proyecto académico · Programación orientada a objetos y acceso a datos*

</div>
