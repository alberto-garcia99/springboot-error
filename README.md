# Spring Boot - Manejo de Errores

Proyecto de práctica para aprender a gestionar excepciones en una API REST con Spring Boot.

## Qué se practica

- Manejo global de excepciones con `@RestControllerAdvice` y `@ExceptionHandler`
- Respuestas de error personalizadas con código HTTP adecuado
- Captura de excepciones comunes: `ArithmeticException`, `NumberFormatException`, `NullPointerException`, `NoHandlerFoundException`
- Modelo de error propio (`Error.java`) para respuestas estructuradas

## Endpoints

| Método | URL | Descripción |
|--------|-----|-------------|
| GET | `/app` | Lanza `NumberFormatException` (ejemplo) |
| GET | `/app/show/{id}` | Devuelve un usuario por ID (1-4) |

## Tecnologías

- Java 17
- Spring Boot
- Maven

## Cómo ejecutar

```bash
./mvnw spring-boot:run
```

## Ejemplo de respuesta de error

```json
{
  "date": "2026-06-12",
  "error": "Número invalido o incorrecto, no tiene formato digital",
  "message": "For input string: \"19x\"",
  "status": 500
}
```
