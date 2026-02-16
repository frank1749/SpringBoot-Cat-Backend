# SpringBootBackend – Frank Murillo

Este proyecto corresponde al backend de una prueba técnica FullStack. Está desarrollado con Spring Boot y expone servicios REST para el registro e inicio de sesión de usuarios, así como endpoints para consultar razas de gatos e imágenes consumiendo una API externa.

## Tecnologías utilizadas
- Java 25  
- Spring Boot 3.5 
- Gradle (Groovy)  
- Spring Web  
- Spring Data MongoDB  
- Validation  
- Lombok  
- JUnit 5 y Mockito  

## Descripción general
El backend permite:
- Registro y login básico de usuarios.
- Consumo de la API externa **TheCatAPI** para obtener información de razas de gatos e imágenes.
- Persistencia de usuarios en una base de datos **MongoDB Atlas (Free Tier)**.

La información de razas e imágenes no se almacena en la base de datos, ya que se obtiene directamente desde la API externa.

## Configuración
La configuración principal se encuentra en el archivo `application.properties`, donde se define:
- El nombre de la aplicación.
- La cadena de conexión a MongoDB Atlas.
- La API Key de TheCatAPI.

Ejemplo:
```properties
spring.application.name=SpringBootBackend
spring.data.mongodb.uri=mongodb+srv://<USER>:<PASSWORD>@<CLUSTER>/<DATABASE>
thecatapi.key=<THE_CAT_API_KEY>
```

## Ejecución del proyecto
Ejecutar test:
 ./gradlew test 
 
Ejecutar proyecto:
 ./gradlew bootRun

 ## Consideraciones
 El backend no utiliza JWT ni Spring Security. El control de acceso se maneja desde el frontend (Angular) mediante guards, de acuerdo con los requerimientos de la prueba técnica.