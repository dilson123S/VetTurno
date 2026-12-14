# Pruebas de VetTurno

Ejecución del 14 de diciembre de 2026 con Java 17 y MySQL 8.0.46. Las peticiones se ejecutaron con PowerShell y la consulta final con Swagger UI. Los registros omiten las contraseñas y muestran solo el inicio de cada token.

## Matriz de resultados

| Caso | Acción | Resultado observado | Evidencia |
|---|---|---|---|
| 1 | Arrancar con MySQL | Puerto 8080 activo, cinco tablas y tres llaves foráneas | [Inicio y paquetes](evidencias/inicio.png) · [SQL](evidencias/mysql.png) |
| 2 | Registrar a Paula | 200, token y rol USER. Hash BCrypt de 60 caracteres | [Registro](evidencias/registro.txt) · [Hash parcial](evidencias/roles.png) |
| 3 | Enviar correo inválido y clave corta | 400, errores para email y password | [Validaciones](evidencias/registro.txt) |
| 4 | Iniciar sesión como Paula | 200, JWT aceptado en consultas protegidas | [Login](evidencias/registro.txt) |
| 5 | Consultar citas sin token | 401, se requiere un token válido | [Acceso](evidencias/registro.txt) |
| 6 | Registrar a Andrés con USER | 403, operación denegada | [Permisos](evidencias/roles.png) |
| 7 | Registrar a Andrés con ADMIN | 201, veterinario con id 1 | [Permisos](evidencias/roles.png) |
| 8 | Registrar a Ana Ríos | 201, responsable con id 1 y datos de contacto | [Propietario](evidencias/agenda.txt) |
| 9 | Registrar a Luna | 201, la respuesta identifica a Ana como propietaria | [Mascota](evidencias/agenda.txt) |
| 10 | Usar propietario 999999 | 400, se conserva una sola mascota | [Referencia inválida](evidencias/agenda.txt) |
| 11 | Agendar a Luna con Andrés | 201, control del 13 de enero de 2027 a las 10:00 | [Cita](evidencias/agenda.txt) |
| 12 | Agendar el 3 de marzo de 2020 | 400, la fecha debe ser futura | [Fecha](evidencias/agenda.txt) |
| 13 | Repetir el turno de Andrés | 400, queda una sola cita en ese horario | [Cruce](evidencias/agenda.txt) |
| 14 | Agregar una cita con Laura y filtrar por Andrés | 200, la agenda general contiene dos citas y el filtro devuelve una | [Filtro](evidencias/agenda.txt) |
| 15 | Reiniciar, entrar con Authorize y ejecutar GET /api/citas | 200, se conservan las dos citas en orden de hora | [Reinicio](evidencias/reinicio.txt) · [Respuesta de Swagger](evidencias/agenda-swagger.png) |

## Documentación interactiva

![Swagger UI con el botón Authorize y las once operaciones de VetTurno](evidencias/swagger.png)

Los archivos de inicio, SQL y roles muestran extractos de los registros de Maven, Spring Boot, MySQL y las peticiones HTTP. El diagrama de [MySQL Workbench](evidencias/esquema.png) se generó a partir de las tablas creadas por Hibernate.
