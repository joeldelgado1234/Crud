#API CRUD Estudiantes

Este proyecto es una API REST desarrollada con Spring Boot que permite gestionar estudiantes mediante operaciones CRUD (Crear, Listar, Buscar, Actualizar y Eliminar).
La aplicación sigue una arquitectura en capas (Controller, Service, Repository, DTO, Model), implementa validaciones, manejo global de excepciones y se conecta a una base de datos MySQL usando JPA/Hibernate.


#Tecnologías utilizadas

* Java 17+
* Spring Boot
* Spring Web
* Spring Data JPA
* MySQL
* Hibernate
* Bean Validation 
* Lombok
* Gradle

---

#Arquitectura del proyecto

El proyecto sigue una arquitectura en capas, separando responsabilidades:

* Controller: expone los endpoints REST y maneja las peticiones HTTP.
* Service: contiene la lógica de negocio.
* Repository: acceso a datos mediante JPA.
* Model (Entity): representa las tablas de la base de datos.
* DTO: transferencia de datos para operaciones parciales (PATCH).
* Exceptions: manejo global y personalizado de errores.

---

#Endpoints disponibles

| Método | Endpoint                         | Descripción                                |
| ------ | -------------------------------- | ------------------------------------------ |
| GET    | /api/estudiantes                 | Listar todos los estudiantes               |
| GET    | /api/estudiantes/cedula/{cedula} | Obtener estudiante por cédula              |
| POST   | /api/estudiantes                 | Crear nuevo estudiante                     |
| PATCH  | /api/estudiantes/cedula/{cedula} | Actualizar estudiante por cédula           |
| DELETE | /api/estudiantes/cedula/{cedula} | Eliminar estudiante por cédula             |
| PUT    | /api/estudiantes/{id}            | Actualizar estudiante por ID (alternativo) |

---

# Validaciones implementadas

* @NotBlank → campos obligatorios
* @Size → longitud de textos
* @NotNull → valores requeridos
* @Min / @Max → rango numérico (edad)
* @Email → formato de correo válido
* Restricciones únicas en cédula y email

---

#Validaciones implementadas

Campos obligatorios no nulos.
Validación de formato de correo electrónico.
Longitud de la cédula (10 caracteres).
Rango válido para la edad.
Restricciones de unicidad para cédula y correo electrónico.
Manejo de excepciones
La aplicación utiliza un manejo global de excepciones mediante @ControllerAdvice, devolviendo respuestas claras al cliente con:
Código de estado HTTP.
Mensaje descriptivo del error.
Ruta del endpoint donde ocurrió el error.


#CORS
Configuración de CORS mediante CorsConfig para permitir el consumo desde frontend (HTML / JavaScript / React).

---
#Base de datos

* Motor: MySQL
* ORM: Hibernate (JPA)
* Estrategia DDL: update

Configuración en application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/dbestudiantes
spring.datasource.username=root
spring.datasource.password=****
spring.jpa.hibernate.ddl-auto=update

---
#Pruebas

La API puede probarse con:
* Apidog
