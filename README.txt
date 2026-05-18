Tienda Comic - Arquitectura de Microservicios
Proyecto desarrollado con Spring Boot bajo arquitectura de microservicios para la gestión de una tienda de comics.

El sistema implementa persistencia real con MySQL, comunicación entre microservicios mediante OpenFeign, validaciones con Bean Validation y estructura por capas CSR (Controller, Service, Repository).
Integrantes
- Sebastiana Olivares
- Wladimir Fernandez
- Milan Quintana
Tecnologías utilizadas
- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- OpenFeign
- Maven
- Postman
- GitHub
Arquitectura del proyecto
carrito-service
Responsabilidad: Gestión del carrito de compras.
Puerto: 8081
Base de datos: carrito_db
pedidos-service
Responsabilidad: Gestión de pedidos y flujo principal del negocio.
Puerto: 8082
Base de datos: pedidos_db
envios-service
Responsabilidad: Gestión de envíos.
Puerto: 8083
Base de datos: envios_db
Comunicación entre microservicios
El sistema utiliza OpenFeign para la comunicación REST entre servicios.

Flujo principal:
pedidos-service → carrito-service → envios-service

Cada microservicio mantiene su propia base de datos siguiendo el patrón "Database per Service".
Estructura del proyecto
controller/
service/
repository/
model/
dto/
client/
exception/
Características implementadas
- CRUD completo
- Persistencia con JPA + Hibernate
- Validaciones con Bean Validation
- Manejo de errores global
- Respuestas REST en JSON
- Comunicación entre microservicios
- DTOs
- Logs con SLF4J
- Feign Client
- Arquitectura desacoplada
Configuración de MySQL
CREATE DATABASE carrito_db;
CREATE DATABASE pedidos_db;
CREATE DATABASE envios_db;
Ejecución del proyecto
- Clonar repositorio desde GitHub.
- Abrir el proyecto en Visual Studio Code o IntelliJ.
- Ejecutar mvn clean install.
- Levantar los tres microservicios.
Endpoints principales
Carrito:
GET /api/carrito
POST /api/carrito
DELETE /api/carrito/{id}

Pedidos:
GET /api/pedidos
POST /api/pedidos
DELETE /api/pedidos/{id}

Envíos:
GET /api/envios
POST /api/envios
DELETE /api/envios/{id}
Validaciones implementadas
- @NotBlank
- @NotNull
- @Min
- @Valid
Manejo de excepciones
El proyecto implementa manejo global de excepciones mediante @ControllerAdvice, permitiendo respuestas controladas ante errores de validación o recursos inexistentes.
Logs
Se implementan logs mediante SLF4J para registrar creación de recursos, consultas, errores y validaciones fallidas.
Herramientas de prueba
- Postman
- MySQL Workbench
Objetivo:
Este proyecto fue desarrollado como parte de la asignatura Fullstack, aplicando conceptos como Spring Boot, JPA/Hibernate, APIs REST, arquitectura de microservicios, comunicación entre servicios y persistencia relacional.
