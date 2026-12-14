# VetTurno

API REST para la agenda de Veterinaria Huellitas. Registra propietarios, mascotas y veterinarios, y evita citas duplicadas para el mismo veterinario y horario.

[Swagger local](http://localhost:8080/swagger-ui.html) · [Modelo de datos](docs/evidencias/esquema.png) · [15 pruebas y evidencias](docs/pruebas.md) · [Primer commit](https://github.com/dilson123S/VetTurno/commit/c31959fa9f0b4ba55776aedb9dee940c51ff66ac)

## Ejecución local

Se requieren JDK 17 y MySQL 8. El proyecto incluye Maven Wrapper.

```bash
git clone https://github.com/dilson123S/VetTurno.git
cd VetTurno
```

### MySQL

```sql
CREATE DATABASE IF NOT EXISTS vetturno CHARACTER SET utf8mb4;
```

`DB_URL` usa `jdbc:mysql://localhost:3306/vetturno` por defecto. El usuario necesita permisos para crear y modificar tablas.

### PowerShell

```powershell
$env:DB_USER = Read-Host "Usuario de MySQL"
$clave = Read-Host "Contraseña de MySQL" -AsSecureString
$env:DB_PASSWORD = [Net.NetworkCredential]::new("", $clave).Password
$env:JWT_SECRET = [guid]::NewGuid().ToString("N") + [guid]::NewGuid().ToString("N")
.\mvnw.cmd clean package
java -jar target/vetturno-1.0.0.jar
```

En Linux y macOS, con las mismas variables de entorno, usa `./mvnw clean package` para compilar.

## Rutas y permisos

| Ruta | Método | Acceso |
|---|---|---|
| `/api/auth/register` | POST | Público |
| `/api/auth/login` | POST | Público |
| `/api/propietarios` | GET, POST | USER y ADMIN |
| `/api/mascotas` | GET, POST | USER y ADMIN |
| `/api/veterinarios` | GET | USER y ADMIN |
| `/api/veterinarios` | POST | ADMIN |
| `/api/citas` | GET, POST | USER y ADMIN |
| `/api/citas/veterinario/{id}` | GET | USER y ADMIN |

## Reserva en Swagger

1. Registra a `marta@example.com` en `POST /api/auth/register` con los campos `email` y `password` (mínimo 8 caracteres). El rol inicial es `USER`.
2. Asigna el rol de administración en MySQL.

   ```sql
   UPDATE vetturno.usuarios SET rol = 'ADMIN' WHERE email = 'marta@example.com';
   ```

3. Ejecuta `POST /api/auth/login` y pega el valor de `token` en **Authorize**. El JWT dura dos horas.
4. Registra un veterinario y un propietario. Al crear la mascota, usa el `id` del propietario como `propietarioId`.
5. Envía la cita a `POST /api/citas` con los identificadores obtenidos y una fecha futura en hora local del servidor.

```json
{
  "fechaHora": "2030-04-10T10:00:00",
  "motivo": "Control",
  "mascotaId": 1,
  "veterinarioId": 1
}
```

| HTTP | Resultado |
|---|---|
| 200 | Registro de cuenta, login o consulta |
| 201 | Propietario, mascota, veterinario o cita creada |
| 400 | Datos inválidos, referencia inexistente o turno ocupado |
| 401 | Credenciales incorrectas o token ausente o inválido |
| 403 | Permisos insuficientes |
| 500 | Error interno |

## Arquitectura

Con Spring Boot 4.1.0, los controladores validan los DTO y los servicios aplican las reglas de agenda. Spring Security verifica el JWT y BCrypt protege las contraseñas.

JPA define las relaciones, Hibernate genera el SQL y `JpaRepository` permite consultar y guardar registros. Cada mascota referencia a su propietario. Cada cita referencia a la mascota y al veterinario.

Se consultó a la IA para implementar la API y definir los permisos por rol. La misma petición a `POST /api/veterinarios` devolvió 403 con `USER` y 201 con `ADMIN`.
