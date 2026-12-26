# 🚀 Spring Boot API Base Template

Plantilla base (*Starter Template*) de una API REST construida con **Spring Boot**, pensada como punto de partida limpio, escalable y reutilizable para proyectos de **aplicaciones multiplataforma** (Android, escritorio, iOS o web).

El objetivo de este repositorio es evitar repetir la configuración inicial en cada nuevo proyecto y mantener una arquitectura consistente desde el primer commit.

---

## 🛠️ Stack Tecnológico

* **Java 27** / **Spring Boot 4.2.1**
* **Spring Web** (API RESTful)
* **Spring Data JPA / Hibernate** (Preparado para persistencia)
* **Springdoc OpenAPI / Swagger UI** (Documentación interactiva automática)
* **PostgreSQL Driver** (Listo para conexión a base de datos)
* **Lombok** (Reducción de código repetitivo)
* **Maven** (Gestión de dependencias)

---

## 📂 Estructura del Proyecto

La plantilla sigue una arquitectura organizada por capas y responsabilidades dentro de `com.api.base`:

```text
src/main/java/com/api/base/
├── config/
│   └── OpenApiConfig.java             # Configuración personalizada de Swagger / OpenAPI
├── controller/
│   └── HealthController.java          # Endpoint de verificación de estado (/api/health)
├── entidad/
│   └── EntidadBase.java               # Clase abstracta con auditoría automática para JPA
├── excepcion/
│   ├── ApiError.java                  # Formato JSON estándar para respuestas de error
│   ├── GestorGlobalExepcion.java      # Manejador global (@RestControllerAdvice)
│   └── RecursoNoEncontradoExcepcion.java
└── BaseApplication.java               # Clase principal de arranque
