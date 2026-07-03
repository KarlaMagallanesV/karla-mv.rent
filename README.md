# Microservicio de Alquiler (WebFlux)

Microservicio transaccional para la gestión de alquileres de vehículos, desarrollado con Spring WebFlux (reactive) y arquitectura hexagonal.

## Tecnologías utilizadas
- Java 26
- Spring Boot 4.1.0
- Spring WebFlux
- Spring Data R2DBC
- PostgreSQL (Neon)
- Lombok
- Maven

## Estructura del Proyecto (Arquitectura Hexagonal)

```
karla-mv.rent/
├── src/
│   └── main/
│       ├── java/pe/edu/vallegrande/karla_mv/rent/
│       │   ├── MsAlquileresApplication.java          # Clase principal
│       │   ├── application/
│       │   │   └── service/
│       │   │       └── AlquilerService.java           # Lógica de negocio
│       │   ├── domain/
│       │   │   └── model/
│       │   │       ├── Alquiler.java                  # Entidad principal
│       │   │       ├── Cliente.java                   # Modelo de cliente (consumido)
│       │   │       └── Vehiculo.java                  # Modelo de vehículo (consumido)
│       │   └── infrastructure/
│       │       └── adapter/
│       │           ├── in/
│       │           │   └── rest/
│       │           │       └── AlquilerRest.java      # Controlador REST
│       │           └── out/
│       │               ├── client/
│       │               │   ├── ClienteClient.java     # Cliente para ms-clientes
│       │               │   └── VehiculoClient.java    # Cliente para ms-vehiculos
│       │               └── persistence/
│       │                   ├── AlquilerRepository.java    # Repositorio R2DBC
│       │                   └── AlquilerRepositoryAdapter.java
│       └── resources/
│           └── application.yml                        # Configuración
├── manifest/                                           # Archivos Kubernetes
│   ├── ms-alquileres-namespace.yaml
│   ├── ms-alquileres-deployment.yaml
│   └── ms-alquileres-service.yaml
└── pom.xml                                             # Dependencias Maven
```

## 1. Dependencias Principales (pom.xml)

| Dependencia                          | Descripción                                                                 |
|--------------------------------------|-----------------------------------------------------------------------------|
| spring-boot-starter-webflux          | Framework para aplicaciones web reactivas                                   |
| spring-boot-starter-data-r2dbc       | Acceso a datos reactivo para bases de datos relacionales                   |
| r2dbc-postgresql                     | Driver R2DBC para PostgreSQL                                                |
| postgresql                           | Driver JDBC (para compatibilidad)                                           |
| lombok                               | Reducción de código boilerplate (getters, setters, constructores)          |
| spring-boot-devtools                 | Herramientas de desarrollo (reinicio automático)                           |
| spring-boot-starter-test             | Testing con Spring Boot                                                    |
| reactor-test                         | Testing para Project Reactor                                               |

## 2. Configuración de Conexión (application.yml)

```yaml
spring:
  application:
    name: ms-alquileres
  r2dbc:
    url: r2dbc:postgresql://ep-proud-frost-at2hkg9m-pooler.c-9.us-east-1.aws.neon.tech/alquileres?sslmode=require&channel_binding=require
    username: neondb_owner
    password: npg_JVbPl1cSs4xA

cliente:
  service:
    url: http://localhost:8080/api/clientes

vehiculo:
  service:
    url: http://localhost:8081/api/vehiculos

server:
  port: 8082
```

### Microservicios Consumidos
- **ms-clientes**: Puerto 8080 → http://localhost:8080/api/clientes
- **ms-vehiculos**: Puerto 8081 → http://localhost:8081/api/vehiculos

## 3. Modelo de Base de Datos

```sql
CREATE TABLE IF NOT EXISTS alquileres (
    id SERIAL PRIMARY KEY,
    cliente_id INT NOT NULL,
    vehiculo_id INT NOT NULL,
    dias INT NOT NULL,
    fecha_inicio DATE NOT NULL,
    fecha_fin DATE NOT NULL,
    total NUMERIC(10, 2) NOT NULL,
    estado VARCHAR(20) NOT NULL
);
```

## 4. Endpoints REST

| Método | Ruta                  | Descripción                                  |
|--------|-----------------------|----------------------------------------------|
| POST   | /api/alquileres       | Crear un nuevo alquiler                      |
| GET    | /api/alquileres/{id}  | Obtener alquiler por ID                      |
| GET    | /api/alquileres       | Listar todos los alquileres                  |
| DELETE | /api/alquileres/{id}  | Eliminar alquiler por ID                     |

### Ejemplo de Request (POST /api/alquileres)

```json
{
  "clienteId": 1,
  "vehiculoId": 1,
  "dias": 5,
  "fechaInicio": "2026-07-03",
  "fechaFin": "2026-07-08"
}
```

### Ejemplo de Response

```json
{
  "id": 1,
  "clienteId": 1,
  "vehiculoId": 1,
  "dias": 5,
  "fechaInicio": "2026-07-03",
  "fechaFin": "2026-07-08",
  "total": 250.00,
  "estado": "ACTIVO"
}
```

## 5. Lógica de Negocio (AlquilerService)

1. **Validación**: Verifica que el cliente y el vehículo existan.
2. **Disponibilidad**: Valida que el vehículo esté disponible.
3. **Cálculo**: Calcula el total = `precioPorDia * días`.
4. **Estado**: Establece el estado inicial como "ACTIVO".

## 6. Ejecución del Proyecto

### Requisitos previos
- Java 26 instalado
- Maven instalado
- ms-clientes y ms-vehiculos en ejecución

### Comandos

```bash
# Compilar el proyecto
mvn clean install

# Ejecutar el microservicio
mvn spring-boot:run
```

El servicio estará disponible en: **http://localhost:8082**

## 7. Kubernetes (Manifest)

Archivos en la carpeta `manifest/`:
- `ms-alquileres-namespace.yaml`: Namespace para el microservicio
- `ms-alquileres-deployment.yaml`: Deployment con 1 réplica
- `ms-alquileres-service.yaml`: Service de tipo ClusterIP

Para aplicar los manifiestos:

```bash
kubectl apply -f manifest/
```
