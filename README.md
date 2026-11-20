# Atelier Eureka Server – Architecture Web Distribuée (2026-2027)

## Membres de l'équipe

- _Nom Prénom_
- _Nom Prénom_
- _Nom Prénom_

## Services

| Microservice | Technologie        | Port(s)     | Nom dans Eureka | Dossier         |
|--------------|--------------------|-------------|-----------------|-----------------|
| Eureka       | Spring Boot 3.5.16 | 8761        | –               | `eureka/`       |
| Candidat     | Spring Boot + H2   | 8081        | CANDIDAT        | `candidat/`     |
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

## Vérification

```bash
curl http://localhost:8081/api/candidats/hello
curl http://localhost:8082/api/jobs/hello
curl http://localhost:8083/api/meetings/hello
curl http://localhost:8084/api/notifications/hello
```

## Capture du dashboard Eureka

![Dashboard Eureka](docs/eureka-dashboard.jpg)
# eya
# eya
# eya
