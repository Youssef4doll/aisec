# Atelier Eureka Server – Architecture Web Distribuée (2026-2027)

## Membres de l'équipe

- _Nom Prénom_
- _Nom Prénom_
- _Nom Prénom_

## Services

| Microservice | Technologie        | Port(s)     | Nom dans Eureka | Dossier         |
|--------------|--------------------|-------------|-----------------|-----------------|
| Eureka       | Spring Boot 3.5.16 | 8761        | –               | `eureka/`       |
| API Gateway  | Spring Cloud Gateway | 8085      | GATEWAY         | `gateway/`      |
| Candidat     | Spring Boot + H2   | 8081, 8091  | CANDIDAT        | `candidat/`     |
| Job          | Spring Boot + H2*  | 8082        | JOB             | `job/`          |
| Meeting      | Node.js / Express  | 8083, 8093  | MEETING         | `meeting/`      |
| Notification | Python / FastAPI   | 8084, 8094  | NOTIFICATION    | `notification/` |

\* Job utilise H2 par défaut ; la configuration MySQL est prête (commentée) dans `job/src/main/resources/application.properties`.

## Lancement

### 1. Eureka Server (Java 17)

```bash
cd eureka
./mvnw spring-boot:run
```

Dashboard : http://localhost:8761

### 2. Candidat et Job (Java 17)

```bash
cd candidat && ./mvnw spring-boot:run
cd job && ./mvnw spring-boot:run        # dans un autre terminal
```

Deuxième instance de Candidat :

```bash
cd candidat && ./mvnw spring-boot:run -Dspring-boot.run.arguments=--server.port=8091
```

### 3. Meeting (Node.js)

```bash
cd meeting
npm install
PORT=8083 npm start
PORT=8093 npm start   # deuxième instance, dans un autre terminal
```

### 4. Notification (Python)

```bash
cd notification
python3 -m venv .venv
.venv/bin/pip install -r requirements.txt
PORT=8084 .venv/bin/python main.py
PORT=8094 .venv/bin/python main.py   # deuxième instance, dans un autre terminal
```

### 5. API Gateway (Java 17)

```bash
cd gateway
./mvnw spring-boot:run
```

Dans IntelliJ, la configuration « All services » lance aussi la Gateway.

## Vérification

```bash
curl http://localhost:8081/candidat/hello
curl http://localhost:8082/jobs/hello
curl http://localhost:8083/api/meetings/hello
curl http://localhost:8084/api/notifications/hello
```

## Capture du dashboard Eureka

![Dashboard Eureka](docs/eureka-dashboard.jpg)

## Atelier n°6 – API Gateway

La Gateway (port 8085) est le point d'entrée unique : toutes les requêtes passent par elle.

| Route        | Chemin                 | Destination          |
|--------------|------------------------|----------------------|
| CANDIDAT     | `/candidat/**`         | `lb://candidat`      |
| JOB          | `/jobs/**`             | `lb://job`           |
| MEETING      | `/api/meetings/**`     | `lb://meeting`       |
| NOTIFICATION | `/api/notifications/**`| `lb://notification`  |

```bash
curl http://localhost:8085/candidat/1
curl http://localhost:8085/jobs/1
```

### Les quatre configurations de routes

| Configuration | Méthode | Où | Lancement |
|---|---|---|---|
| Dynamique (Eureka) | 2 – properties | `application.properties` | par défaut |
| Dynamique (Eureka) | 1 – classe Java | `RouteConfig.dynamicRoutes` | `--spring.profiles.active=java-dynamic` |
| Statique | 2 – properties | `application-static.properties` | `--spring.profiles.active=static` |
| Statique | 1 – classe Java | `RouteConfig.staticRoutes` | `--spring.profiles.active=java-static` |

Stratégie Random pour Candidat (Question 3) : `--spring.profiles.active=random`.

### Rendus

- Réponses aux questions 2.b et 3 : [docs/atelier6-reponses.md](docs/atelier6-reponses.md)
- Portail Swagger unifié : http://localhost:8085/swagger-ui.html

![Swagger via la Gateway – Candidat](docs/swagger-gateway-candidat.jpg)
![Swagger via la Gateway – Job](docs/swagger-gateway-job.jpg)

- Collection Postman : [docs/Atelier-API-Gateway.postman_collection.json](docs/Atelier-API-Gateway.postman_collection.json)
- Bonus Circuit Breaker : [docs/logs-circuit-breaker.txt](docs/logs-circuit-breaker.txt)
