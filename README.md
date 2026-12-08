# OUSL Student Service (EEI6369 Cloud Computing Lab)

Spring Boot 3 REST API that stores Student records in PostgreSQL. Built for the
EEI6369 practical lab (Lab 02) and the Lab 03 CI/CD pipeline.

## Endpoints

| Method | Path                | Purpose                  |
| ------ | ------------------- | ------------------------ |
| GET    | `/api/students`     | List all students        |
| GET    | `/api/students/{id}`| Get one student          |
| POST   | `/api/students`     | Create a student         |
| PUT    | `/api/students/{id}`| Update a student         |
| DELETE | `/api/students/{id}`| Delete a student         |
| GET    | `/actuator/health`  | Health probe (shows DB)  |

## Build

```bash
mvn clean package
```

## Run locally without AWS (in-memory H2, port 8090)

Port 8080 is used by OpenBot on this laptop, so use 8090 locally.

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=local -Dspring-boot.run.arguments=--server.port=8090
```

Then:

```bash
curl http://localhost:8090/actuator/health
curl -X POST http://localhost:8090/api/students -H "Content-Type: application/json" -d "{\"name\":\"M.N.M Naashik\",\"course\":\"EEI6369 Cloud Computing\"}"
curl http://localhost:8090/api/students
```

## Build the Docker image

Run from this folder (where the `Dockerfile` is):

```bash
docker build -t osl-student-api:v1 .
```

## Run against Amazon RDS

```bash
docker run -d --name student-api-container -p 8080:8080 \
  -e DB_HOST="<YOUR-RDS-ENDPOINT>" \
  -e DB_NAME="ousl_db" \
  -e DB_USER="postgres" \
  -e DB_PASS="<YOUR-DB-PASSWORD>" \
  osl-student-api:v1
```

## Configuration

All database settings come from environment variables:

| Variable    | Default      |
| ----------- | ------------ |
| `DB_HOST`   | `localhost`  |
| `DB_PORT`   | `5432`       |
| `DB_NAME`   | `ousl_db`    |
| `DB_USER`   | `postgres`   |
| `DB_PASS`   | `Postgres123!` |
| `DB_SSLMODE`| `require`    |
