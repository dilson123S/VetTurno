# VetTurno

En Veterinaria Huellitas, Paula anotaba las citas en un cuaderno y en WhatsApp. A veces reservaba la misma hora dos veces. Con VetTurno puede registrar al responsable de una mascota, agendar una consulta y ver los turnos de cada veterinario en orden.

[Repositorio](https://github.com/dilson123S/VetTurno) · [Primer commit](https://github.com/dilson123S/VetTurno/commit/c31959fa9f0b4ba55776aedb9dee940c51ff66ac) · [Swagger local](http://localhost:8080/swagger-ui.html) · [15 pruebas](docs/pruebas.md)

## Cómo ejecutar

Se necesita un JDK 17 y MySQL 8. El proyecto incluye Maven Wrapper.

```bash
git clone https://github.com/dilson123S/VetTurno.git
cd VetTurno
```

En MySQL, crea la base con una cuenta que tenga permisos para crear y modificar tablas.

```sql
CREATE DATABASE IF NOT EXISTS vetturno CHARACTER SET utf8mb4;
```

En PowerShell, dentro del proyecto, ejecuta estos comandos. La contraseña se solicita en la terminal y la clave para firmar los JWT se genera en memoria.

```powershell
$env:DB_USER = Read-Host "Usuario de MySQL"
$clave = Read-Host "Contraseña de MySQL" -AsSecureString
$env:DB_PASSWORD = [Net.NetworkCredential]::new("", $clave).Password
$env:JWT_SECRET = [guid]::NewGuid().ToString("N") + [guid]::NewGuid().ToString("N")
.\mvnw.cmd clean package
java -jar target/vetturno-1.0.0.jar
```

La conexión predeterminada es `jdbc:mysql://localhost:3306/vetturno`. Para usar otro servidor o puerto, define `DB_URL` antes de arrancar. En Linux y macOS, con las mismas variables de entorno, usa `./mvnw clean package` y el mismo comando de Java.

## Probar una cita en Swagger

1. Abre [Swagger UI](http://localhost:8080/swagger-ui.html). En `POST /api/auth/register`, pulsa **Try it out** y registra a `paula@example.com` y a `marta@example.com` por separado. Cada cuenta requiere un correo único y una contraseña de al menos 8 caracteres. Ambas empiezan como `USER`.
2. En **Authorize**, pega solo el valor de `token` de Paula. Al intentar registrar un veterinario, Paula recibe 403.
3. Habilita a Marta como administradora en MySQL.

```sql
UPDATE vetturno.usuarios SET rol = 'ADMIN' WHERE email = 'marta@example.com';
```

4. Inicia sesión con Marta en `POST /api/auth/login`. En **Authorize**, cierra la sesión anterior con **Logout** e introduce el nuevo token. Registra al veterinario.
5. Con cualquiera de las dos cuentas, crea un propietario y usa su `id` para registrar la mascota. Agenda la cita con los identificadores que devolvió la API y una fecha futura en hora local del servidor.

### Ejemplo de registro y reserva

| Operación | Cuerpo JSON |
|---|---|
| POST /api/veterinarios | `{"nombre":"Andrés Pérez","especialidad":"Medicina general"}` |
| POST /api/propietarios | `{"nombre":"Ana Ríos","telefono":"3000000000","email":"ana@example.com"}` |
| POST /api/mascotas | `{"nombre":"Luna","especie":"Perro","raza":"Criolla","propietarioId":1}` |
| POST /api/citas | `{"fechaHora":"2030-04-10T10:00:00","motivo":"Control","mascotaId":1,"veterinarioId":1}` |

En `GET /api/citas/veterinario/1` aparece el turno de Luna con el nombre de Ana y el del veterinario. Al repetir la reserva, la API responde 400 y conserva una sola cita.

## Rutas y permisos

| Método y ruta | Acceso | Resultado |
|---|---|---|
| POST /api/auth/register | Público | 200, cuenta USER y token |
| POST /api/auth/login | Público | 200, token válido por dos horas |
| GET y POST /api/propietarios | USER y ADMIN | 200 al listar, 201 al crear |
| GET y POST /api/mascotas | USER y ADMIN | 200 al listar, 201 al crear |
| GET /api/veterinarios | USER y ADMIN | 200, profesionales registrados |
| POST /api/veterinarios | ADMIN | 201, veterinario creado |
| GET y POST /api/citas | USER y ADMIN | 200 al consultar la agenda, 201 al reservar |
| GET /api/citas/veterinario/{id} | USER y ADMIN | 200, agenda filtrada |

## Cómo se guarda una cita

![Tablas de VetTurno y sus tres llaves foráneas, exportadas de MySQL Workbench](docs/evidencias/esquema.png)

Cada mascota guarda el identificador de su propietario. Cada cita guarda los de su mascota y su veterinario. Para mostrar el responsable basta con recorrer la relación desde la mascota. El DTO devuelve los nombres y evita repetir colecciones en el JSON.

`CitaController` recibe la petición y valida el DTO. `CitaService` busca las referencias y comprueba la fecha y la disponibilidad. `CitaRepository` consulta y guarda en MySQL. La combinación de veterinario y fecha es única en la base para cubrir peticiones simultáneas.

JPA define cómo relacionar las clases con las tablas. Hibernate implementa ese mapeo y genera el SQL. Los repositorios heredan de `JpaRepository` operaciones como `findById` y `save`.

`pom.xml` define las dependencias y la compilación. `VetTurnoApplication` inicia Spring Boot. La conexión está en `application.properties`. El proyecto usa Spring Boot 4.1.0, Spring Security, BCrypt, JJWT 0.13.0, Bean Validation y springdoc 3.1.0.

## Errores frecuentes

| Estado | Motivo |
|---|---|
| 400 | Campo inválido, referencia inexistente, fecha pasada o turno ocupado. El campo `errores` identifica los datos inválidos. |
| 401 | Credenciales incorrectas, token ausente, vencido o con un rol desactualizado. |
| 403 | La cuenta está autenticada y carece del permiso requerido. |
| 500 | Fallo interno. La respuesta omite los detalles del servidor. |

Spring Security revisa el JWT en cada petición antes de llegar al controlador. El manejador global procesa las validaciones y las reglas de negocio que se ejecutan después.

## Uso de IA

Codex ayudó a implementar las capas, configurar JWT y preparar las pruebas. Se verificaron los permisos con dos cuentas, las relaciones en MySQL y la persistencia de la agenda desde Swagger después de reiniciar.
