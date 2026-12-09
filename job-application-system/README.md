# Job Application Management System
Stack: HTML, CSS, JavaScript (frontend) + Spring Boot 3 (REST API) + MySQL (SQL).

## Run
1. Install Java 17+, Maven and MySQL.
2. Optional: run `schema.sql` in MySQL to create the table with sample data.
3. Set your MySQL username/password in `src/main/resources/application.properties`.
4. `mvn spring-boot:run`
5. Open http://localhost:8080

## API
GET /api/applications?q=&status= | GET /api/applications/{id} | POST /api/applications
PUT /api/applications/{id} | DELETE /api/applications/{id} | GET /api/applications/stats
