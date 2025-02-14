# API de Gestión de Usuarios

## Descripción

### Este proyecto es una demo API desarrollada en Spring Boot 3.2.x que permite la autenticación y autorización de usuarios, mediante una autenticacion basica, luego mediante un token 

## Tecnologías Utilizadas

- Spring Boot 3.2.x
- Spring Data JPA
- MySQL como base de datos

## Endpoints del API


## Seguridad

### El proyecto utiliza autenticación basada control de acceso con Spring Security.
#### https://www.youtube.com/watch?v=bgKmkgVuek8&t=19s
#### https://www.youtube.com/watch?v=AImMo4QFiqE
#### https://www.youtube.com/watch?v=OQxFBqhKsPo
#### https://www.youtube.com/watch?v=IPWBQDMIYkc&list=PLr23_YfwEbPRCK4IbemQGwYdgSwfd2aZu&index=3
### Con jwt.
#### https://www.youtube.com/watch?v=aeCotM2DORo&t=4010s
#### https://www.youtube.com/watch?v=wzGCBZCknUs&list=PLr23_YfwEbPRCK4IbemQGwYdgSwfd2aZu&index=5

```
    //Endpoint level authorization

    // ---- Matcher
    // 1. AnyRequest
    // 2. RequestMatchers
    // 3. RequestMatchers with HttpMethod


    // ---- Authorization rule
    // 1. PermitAll
    // 2. DenyAll
    // 3. Authenticated
    // 4. HasRole
    // 5. HasAuthority
    // 6. Access (SpEL) - Spring Expression Language
```