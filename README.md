# VC Spring Boot Application

This repository has been migrated to a Spring Boot application per your requested stack:

- Spring Boot: 4.0.3
- Java: 25
- Maven: 3.9.9
- Database: MySQL 8.0.43

## Project Structure

```
VC/
├─ pom.xml
├─ README.md
└─ src/
   ├─ main/
   │  ├─ java/
   │  │  └─ com/example/vc/
   │  │     ├─ VcApplication.java
   │  │     └─ web/HelloController.java
   │  └─ resources/
   │     └─ application.yml
   └─ test/
```

## Endpoints

- `GET http://localhost:8080/api/hello` → returns a simple confirmation message that the app is running.

## Configuration

The default datasource points to a local MySQL instance at `jdbc:mysql://localhost:3306/vcdb`.

You can override credentials via environment variables:

- `DB_USERNAME` (default: `root`)
- `DB_PASSWORD` (default: `password`)

Update `src/main/resources/application.yml` to change:
- Database host/port/name
- JPA settings (`ddl-auto`, etc.)
- Server port

## Prerequisites

- Java 25 installed and set as default `JAVA_HOME`/on your PATH.
- Maven 3.9.9 installed (`mvn -v` should show Maven 3.9.9 and Java 25).
- MySQL 8.0.43 running (or adjust for your environment).

## Build and Run

1. Build:
   ```bash
   mvn clean package
   ```

2. Run with Maven:
   ```bash
   mvn spring-boot:run
   ```

   Or run the packaged jar:
   ```bash
   java -jar target/vc-0.0.1-SNAPSHOT.jar
   ```

The app will start on `http://localhost:8080` by default.

## Database Notes

- Ensure the database `vcdb` exists or update the JDBC URL accordingly.
- Default `spring.jpa.hibernate.ddl-auto` is set to `none`. Adjust to `validate`, `update`, or manage schema with migrations (Flyway/Liquibase) as needed.

## Next Steps (optional)

- Provide actual database credentials/URL and I can set up environment-specific profiles (e.g., `application-dev.yml`, `application-prod.yml`).
- Add entities/repositories/services and migrate any existing code into the `com.example.vc` package structure.
- Add testing (unit/integration) and CI workflow.
