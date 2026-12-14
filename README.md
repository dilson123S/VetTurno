# VetTurno

Veterinaria Huellitas llevaba las citas en un cuaderno y en WhatsApp. VetTurno reúne la agenda en MySQL para que recepción pueda consultar los turnos de cada veterinario y evitar reservas repetidas.

La API usa Java 17, Maven, Spring Boot, Spring Data JPA, MySQL, Spring Security, JWT y Swagger UI.

## Cómo ejecutar

Crea la base `vetturno` en MySQL. Configura `DB_USER`, `DB_PASSWORD` y `JWT_SECRET` como variables de entorno. Ejecuta `.\mvnw.cmd spring-boot:run` en Windows o `./mvnw spring-boot:run` en Linux y macOS.
