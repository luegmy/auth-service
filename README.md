# 🛡️ Auth Service - Spring Boot 3 & JWT

Servicio de autenticación centralizado para arquitectura de microservicios.  
Implementa autenticación **stateless** con **Spring Security 6**, **JWT**, y conexión a **MySQL** en Docker.

---

## 🚀 Tecnologías principales
- **Java 17**
- **Spring Boot 3.5.6**
- **Spring Security 6 (Stateless + JWT)**
- **Spring Data JPA**
- **MySQL 8**
- **Docker / Docker Compose**
- **Lombok**

---

## ⚙️ Características técnicas

✅ Autenticación basada en `UserDetailsService` y `AuthenticationManager`.  
✅ Generación de tokens JWT firmados con clave HMAC.  
✅ Validación de usuarios activos, bloqueados, y expirados.  
✅ Manejo centralizado de excepciones (`@RestControllerAdvice`).  
✅ Configuración de base de datos y secretos a través de `.env` y variables de entorno.  
✅ Arquitectura modular lista para integrarse con otros microservicios (`API Gateway`, `Customer Service`, etc).

---

## 🧱 Arquitectura general

```text
Client → Auth Service → JWT → [ API Gateway / Other Services ]
