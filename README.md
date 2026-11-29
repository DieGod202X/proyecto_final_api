# Proyecto Final - API REST Segura con Spring Boot 3, JWT y RBAC

API RESTful construida con **Java 17 + Spring Boot 3 + Spring Security 6 + PostgreSQL + OpenAPI/Swagger**, que implementa autenticación **stateless con JWT**, encriptación de contraseñas con **BCrypt**, **Control de Acceso Basado en Roles (RBAC: `USER` y `ADMIN`)** y manejo centralizado de excepciones (**`GlobalExceptionHandler`**).

---

## 1. Arquitectura en 8 Capas (Paquetes)

```text
com.proyecto.proyecto_final_api
├── config/       # SecurityConfig, ApplicationConfig, OpenAPIConfig, DataInitializer
├── security/     # JwtService, JwtAuthenticationFilter
├── model/        # User, Role (USER, ADMIN), Category, Resource
├── repository/   # UserRepository, CategoryRepository, ResourceRepository
├── dto/          # RegisterRequest, LoginRequest, AuthResponse, CategoryRequest/Response, ResourceRequest/Response
├── service/      # AuthService, CategoryService, ResourceService
├── controller/   # AuthController, CategoryController, ResourceController
└── exception/    # GlobalExceptionHandler, ErrorResponse, ResourceNotFoundException, DuplicateResourceException
```

---

## 2. Requisitos Previos y Configuración de Base de Datos

1. **Java 17+** y **Maven** (o usar el wrapper `./mvnw` incluido).
2. **PostgreSQL** corriendo en `localhost:5432`.
3. Crear la base de datos en pgAdmin o `psql`:
   ```sql
   CREATE DATABASE api_segura_db;
   ```
4. Verificar credenciales en `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/api_segura_db
   spring.datasource.username=postgres
   spring.datasource.password=123
   ```

---

## 3. Ejecución y Documentación Interactiva (Swagger UI)

Para levantar el servidor:
```bash
./mvnw spring-boot:run
```

Una vez iniciado, abre en tu navegador:
- **Swagger UI (`/docs`)**: [http://localhost:8080/docs](http://localhost:8080/docs)

---

## 4. Credenciales de Prueba Precargadas (`DataInitializer`)

Al arrancar la aplicación por primera vez, se crean automáticamente dos usuarios de prueba y datos semilla (categorías y recursos):

| Rol | Email | Contraseña | Permisos |
| :--- | :--- | :--- | :--- |
| **`ADMIN`** | `admin@proyecto.com` | `Admin123!` | Acceso total: lectura, creación, actualización (`PUT`) y eliminación (`DELETE`) de Categorías y Recursos. |
| **`USER`** | `user@proyecto.com` | `User123!` | Lectura (`GET`) de Categorías y Recursos, y creación (`POST`) de Recursos. No puede crear/editar/eliminar Categorías ni editar/eliminar Recursos (`403 Forbidden`). |

---

## 5. Cómo Probar el Botón `Authorize` en Swagger (`/docs`)

1. Entra a [http://localhost:8080/docs](http://localhost:8080/docs).
2. Ejecuta **`POST /api/v1/auth/login`** con las credenciales de `admin@proyecto.com` o `user@proyecto.com` (o registra un usuario nuevo en **`POST /api/v1/auth/register`**).
3. Copia el valor de `"token"` de la respuesta JSON.
4. Haz clic en el botón verde **`Authorize`** arriba a la derecha en Swagger, pega el token en el campo `Value` y presiona **Authorize**.
5. Ahora puedes probar todos los endpoints protegidos de `/api/v1/categories` y `/api/v1/resources`.

---

## 6. Resumen de Endpoints y Permisos (RBAC)

| Método | Endpoint | Descripción | Acceso / Rol |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/v1/auth/register` | Registro de usuario nuevo con BCrypt y retorno de JWT | Público |
| `POST` | `/api/v1/auth/login` | Inicio de sesión y retorno de Bearer JWT | Público |
| `GET` | `/api/v1/categories` | Listar todas las categorías | `USER`, `ADMIN` |
| `GET` | `/api/v1/categories/{id}` | Obtener categoría por ID | `USER`, `ADMIN` |
| `POST` | `/api/v1/categories` | Crear nueva categoría (`@Valid`) | Solo `ADMIN` |
| `PUT` | `/api/v1/categories/{id}` | Actualizar categoría existente (`@Valid`) | Solo `ADMIN` |
| `DELETE` | `/api/v1/categories/{id}` | Eliminar categoría por ID | Solo `ADMIN` |
| `GET` | `/api/v1/resources` | Listar recursos (opcional `?categoryId=1`) | `USER`, `ADMIN` |
| `GET` | `/api/v1/resources/{id}` | Obtener recurso por ID | `USER`, `ADMIN` |
| `POST` | `/api/v1/resources` | Crear nuevo recurso asociado a categoría (`@Valid`) | `USER`, `ADMIN` |
| `PUT` | `/api/v1/resources/{id}` | Actualizar recurso existente (`@Valid`) | Solo `ADMIN` |
| `DELETE` | `/api/v1/resources/{id}` | Eliminar recurso por ID | Solo `ADMIN` |

---

## 7. Respuestas Uniformes de Error (`GlobalExceptionHandler`)

Todos los errores devuelven una estructura JSON estandarizada:
- **`400 Bad Request`**: Fallo de validación `@Valid` (incluye mapa `validationErrors` campo por campo).
- **`401 Unauthorized`**: Token JWT ausente, inválido, expirado o credenciales incorrectas.
- **`403 Forbidden`**: Usuario autenticado con rol `USER` intentando ejecutar una acción exclusiva de `ADMIN`.
- **`404 Not Found`**: Categoría o Recurso no encontrado por ID.
- **`409 Conflict`**: Correo electrónico o nombre de categoría duplicado.
