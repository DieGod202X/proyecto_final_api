# Proyecto Final - API REST Tienda de Videojuegos (Consolas y Juegos)

API RESTful construida con **Java 17 + Spring Boot 3 + Spring Security + PostgreSQL + OpenAPI/Swagger**, que implementa **persistencia Maestro-Detalle en cascada (`CascadeType.ALL`)** para **Consolas y Juegos**, autenticación **stateless con JWT**, encriptación **BCrypt**, control de roles (**`ADMIN`** y **`USER`**) y manejo global de errores anti-500 (**`GlobalExceptionHandler`**).

---

## 1. Arquitectura en 8 Capas (Paquetes)

```text
com.proyecto.proyecto_final_api
├── config/       # ApplicationConfig, DataInitializer
├── security/     # SecurityConfig, JwtService, JwtAuthenticationFilter
├── model/        # User, Role (USER, ADMIN), Consola (Maestro), Juego (Detalle)
├── repository/   # UserRepository, ConsolaRepository, JuegoRepository
├── dto/          # RegisterRequest, LoginRequest, AuthResponse, ConsolaRequest/Response, JuegoDetailRequest, JuegoRequest/Response
├── service/      # AuthService, ConsolaService, JuegoService
├── controller/   # AuthController, ConsolaController, JuegoController
└── exception/    # GlobalExceptionHandler
```

---

## 2. Ejecución y Documentación Oficial (Swagger UI)

1. Asegúrate de tener **PostgreSQL** corriendo en `localhost:5432` con la base de datos `api_segura_db`.
2. Ejecuta la aplicación:
   ```bash
   ./mvnw spring-boot:run
   ```
3. Abre Swagger UI en la ruta oficial:
   - **[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)**

---

## 3. Credenciales de Prueba

| Rol | Email | Contraseña | Permisos |
| :--- | :--- | :--- | :--- |
| **`ADMIN`** | `admin@tienda.com` | `Password123!` | Acceso total: crear, actualizar y eliminar Consolas (con juegos en cascada) y Juegos. |
| **`USER`** | `user@tienda.com` | `User123!` | Consultar consolas y juegos, registrar/actualizar juegos individuales. No puede crear/editar/eliminar consolas ni eliminar juegos (`403 Forbidden`). |

---

## 4. Endpoints Principales

| Método | Endpoint | Descripción | Rol Requerido |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/v1/auth/register` | Registrar usuario (ADMIN / USER) | Público |
| `POST` | `/api/v1/auth/login` | Iniciar sesión y obtener Bearer Token JWT | Público |
| `GET` | `/api/v1/consolas` | Listar todas las consolas con sus juegos | `USER`, `ADMIN` |
| `GET` | `/api/v1/consolas/{id}` | Obtener consola por ID y sus juegos | `USER`, `ADMIN` |
| `POST` | `/api/v1/consolas` | Crear consola con lista anidada de juegos (Cascade) | Solo `ADMIN` |
| `PUT` | `/api/v1/consolas/{id}` | Actualizar consola y sincronizar lista de juegos | Solo `ADMIN` |
| `DELETE` | `/api/v1/consolas/{id}` | Eliminar consola y sus juegos en cascada | Solo `ADMIN` |
| `GET` | `/api/v1/juegos` | Listar videojuegos (opcional `?consolaId=1`) | `USER`, `ADMIN` |
| `GET` | `/api/v1/juegos/{id}` | Obtener videojuego por ID | `USER`, `ADMIN` |
| `POST` | `/api/v1/juegos` | Registrar nuevo videojuego en una consola | `USER`, `ADMIN` |
| `PUT` | `/api/v1/juegos/{id}` | Actualizar videojuego existente | `USER`, `ADMIN` |
| `DELETE` | `/api/v1/juegos/{id}` | Eliminar videojuego por ID | Solo `ADMIN` |
