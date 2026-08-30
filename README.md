Legacy Banking Modernization Lab
===============================

Propósito
---------
Laboratorio de modernización de aplicaciones monolíticas a Spring Boot.
Demuestra migración incremental usando patrón Strangler Fig, manteniendo
compatibilidad con sistemas legacy durante la transición.

Stack principal
---------------
- Java EE (legacy) → Spring Boot (moderno).
- JSF, PrimeFaces, JSP → REST APIs.
- Tomcat / WebLogic / WildFly → Docker/Kubernetes.
- PostgreSQL, Spring Data JPA.

Funcionalidades
---------------
1. Consulta de clientes y productos.
2. Registro de solicitudes.
3. Módulo administrativo legacy.
4. API REST moderna.
5. Migración incremental Strangler Fig.

Patrón Strangler Fig
--------------------
El sistema reemplaza funcionalidad por funcionalidad del legacy,
redirigiendo tráfico poco a poco sin una "big bang" migration.

Endpoints REST
--------------
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | /api/clientes | Listar clientes con paginación |
| GET | /api/productos | Listar productos financieros |
| POST | /api/solicitudes | Crear nueva solicitud |

Configuración de despliegue
----------------------------
Perfiles Spring Boot:
- local: Puerto 8080, PostgreSQL local
- legacy: Modo compatibilidad con JSF
- tomcat: Despliegue en Apache Tomcat
- wildfly: Despliegue en WildFly Server
- weblogic: Despliegue en WebLogic Server

Variables de entorno (.env.example)
-----------------------------------
- SERVER_PORT=8080
- SPRING_PROFILES_ACTIVE=local
- DATABASE_TYPE=postgresql
- POSTGRES_URL=jdbc:postgresql://localhost:5432/banking_db

Instrucciones de ejecución
--------------------------
```bash
git clone https://github.com/username/legacy-banking-modernization.git
cd legacy-banking-modernization
docker-compose up -d postgres
./mvnw spring-boot:run -Dspring.profiles.active=local
```

Licencia
--------
MIT License - Datos ficticios para portafolio de empleo.
