# Arquitectura del proyecto

Resumen corto
- Tipo: Arquitectura en capas (inspirada en Clean/Hexagonal). El proyecto sigue una separación clara entre capas: Controller → Service (casos de uso) → Repositorio/Client (adaptadores de persistencia y de APIs externas) → Model/DTO.

Mapeo de paquetes y responsabilidades
- `controller` — Adaptadores de entrada (HTTP). Reciben peticiones, validan formatos mínimos y delegan a los servicios. No contienen lógica de negocio.
- `service` — Casos de uso / lógica de aplicación (interfaces). Define las operaciones que la aplicación ofrece.
- `service.impl` — Implementaciones de los casos de uso. Aquí va la lógica que coordina repositorios y clientes externos.
- `repository` — Adaptadores de persistencia (Spring Data MongoDB). Interfaces que extienden `MongoRepository`.
- `client` — Adaptadores para APIs externas (ej. `TheCatApiClient`). Encapsulan llamadas HTTP y mapeo de respuestas.
- `dto` — Objetos de transferencia entre capas y con el exterior. No contienen lógica de negocio.
- `model` — Entidades del dominio persistidas en MongoDB (p. ej. `User`).
- `config` — Configuraciones infra (RestTemplate/WebClient, properties, etc.).

Por qué esta aproximación
- Separación de responsabilidades: cada capa tiene una responsabilidad concreta, lo que facilita testing y mantenimiento.
- Testabilidad: los `service` pueden testearse aislando `repository` y `client` mediante mocks.
- Desacoplamiento: los controladores no conocen implementaciones concretas de repositorios ni detalles de la API externa.

Buenas prácticas aplicadas en el proyecto
- No usar autenticación compleja ni JWT para este módulo (requerimiento explícito).
- DTOs para no exponer directamente los modelos o respuestas crudas de TheCatAPI.
- Manejo de errores en la capa de servicio y mapeo a respuestas HTTP desde los controladores.
- Inyección por constructor en beans Spring (@Service, @Component cuando aplica).

Puntos prácticos / comandos útiles
- Ejecutar tests unitarios:
  - Windows PowerShell: `.\gradlew.bat test`
- Ejecutar aplicación:
  - Windows PowerShell: `.\gradlew.bat bootRun`
- Archivo con la API Key de TheCatAPI: `application.properties` → propiedad `thecatapi.key`.

Endpoints principales (módulo gatos)
- `GET /api/breeds` — Listado de razas (consulta a TheCatAPI).
- `GET /api/breeds/{breed_id}` — Detalle de raza.
- `GET /api/breeds/search?name=` — Buscar razas por nombre.
- `GET /api/imagesbybreedid?breed_id=` — Imágenes por breed_id (consume `https://api.thecatapi.com/v1/images/search?breed_ids={breed_id}`).

Notas finales y recomendaciones
- Este proyecto sigue un estilo limpio y sencillo, inspirado en Clean Architecture (componentes como ports/adapters están presentes implícitamente).
- Evitar agregar documentación innecesaria salvo que sea solicitada (como acordamos).
- Si quieres puedo añadir un diagrama simple o un archivo README reducido que explique solo lo esencial — lo haré solo si lo pides.

--
Archivo generado automáticamente: `ARCHITECTURE.md`
