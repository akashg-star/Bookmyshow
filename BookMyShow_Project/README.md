# BookMyShow - Backend (Spring Boot)

## Requirements
- Java 17+
- Maven
- MySQL

## Setup
1. Create DB:
   `CREATE DATABASE bookmyshow;`
2. Update `src/main/resources/application.properties` if your MySQL user/password are different.
3. Open the project in IntelliJ (Import Maven project).
4. Run `BookMyShowApplication` or `mvn spring-boot:run`.

## APIs
- POST /api/movies
- GET /api/movies
- POST /api/shows/movie/{movieId}
- GET /api/shows/{showId}/seats
- POST /api/bookings/book

