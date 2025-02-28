# Security Service (Servidor de Autorización)

## Descripción

### Este servicio de seguridad proporciona autenticación y autorización para las aplicaciones mediante OAuth2. Inicialmente, la implementación utilizaba JWT, pero se ha migrado a OAuth2 para mejorar la seguridad y facilitar la integración con proveedores de identidad.
### Características:
- Implementación de OAuth2 Authorization Server.
- Generación y validación de tokens JWT.
- Soporte para flujos de autenticación OAuth2 (Client Credentials, Authorization Code, etc.).
- Base de datos para la gestión de usuarios y roles (para la autenticacion), y cliente (para la autorizacion).

## Tecnologías Utilizadas

- Java 17
- Spring Boot 3.4.2 (Spring Web, Spring Data JPA, Spring Security)
- JWT
- OAuth2 Authorization Server
- MySQL
- Docker
- Maven

## Pasos para Autenticación y Obtención de Token :

#### 1.- Levantar el servicio:
```
Si usas Maven: mvn spring-boot:run
```
```
Si usas Docker: 
- mvn clean install 
- docker-compose up --build -d 
```
#### Con JWT, utilizar la rama study/GAGE_0006_dockerizar_api
```
POST /auth/log-in: Inicia sesión y devuelve un token JWT.
```
#### Con Oauth2,

#### 2.- Iniciar el proceso de autenticación:
- Acceder a la URL de autorización:
```
http://127.0.0.1:8080/oauth2/authorization/gage-client
```
- Serás redirigido a /login donde deberás ingresar tus credenciales.
```
http://127.0.0.1:9000/login
```
#### 3.- Obtener el código de autorización:
- Luego de autenticarse, el sistema redirigirá con un code de acceso en la URL de retorno.
- Obs: Este code esta implementado en el microservicio oauth-client


#### 4.- Intercambiar el código de autorización por un Token de Acceso:
```
curl --location 'http://127.0.0.1:9000/oauth2/token' \
--header 'Content-Type: application/x-www-form-urlencoded' \
--header 'Authorization: Basic Z2FnZS1jbGllbnQ6Z2FnZTI1MDU=' \
--data-urlencode 'grant_type=authorization_code' \
--data-urlencode 'code=<TU CODE GENERADO>' \
--data-urlencode 'redirect_uri=http://127.0.0.1:8080/authorized'
```
#### 5.- Utilizar el Token para acceder a los recursos protegidos:
- Incluir el token en la cabecera Authorization: Bearer <access_token> en cada solicitud.


