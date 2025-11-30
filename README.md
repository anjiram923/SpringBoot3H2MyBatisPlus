# SpringBoot3 H2 MyBatisPlus Demo

This project is a demonstration of a Spring Boot 3 application using H2 as an in-memory database and MyBatis-Plus for data persistence.

## Technologies Used

*   **Spring Boot:** 3.5.8
*   **Java:** 17
*   **Database:** H2 (In-memory file-based)
*   **ORM:** MyBatis-Plus 3.5.7
*   **API Documentation:** Springdoc OpenAPI (Swagger)
*   **Build Tool:** Maven

## Project Structure

The project follows a standard Maven project structure. The main application code is located in `src/main/java/com/example/SpringBootMyBatis`.

*   `controller`: Contains the RESTful controllers for handling API requests.
*   `service`: Contains the business logic.
*   `mapper`: Contains the MyBatis-Plus mappers for database operations.
*   `model`: Contains the entity classes.
*   `config`: Contains application configuration.
*   `resources`:
    *   `application.properties`: Contains the application configuration, including database connection details.
    *   `db/schema.sql`: Contains the database schema.
    *   `db/data.sql`: Contains the initial data for the database.

## API Endpoints

The application exposes the following RESTful endpoints:

### Employee

*   **GET /employees/**: Get all employees.
*   **GET /employees/id?id={id}**: Get an employee by ID.
*   **POST /employees/**: Create a new employee.
*   **PUT /employees/**: Update an existing employee.
*   **DELETE /employees/id?id={id}**: Delete an employee by ID.

### Department

*   **GET /departments/**: Get all departments.
*   **GET /departments/id?id={id}**: Get a department by ID.
*   **POST /departments/**: Create a new department.
*   **PUT /departments/**: Update an existing department.
*   **DELETE /departments/id?id={id}**: Delete a department by ID.

## Database

The application uses an H2 in-memory database. The database is initialized on startup with the schema from `src/main/resources/db/schema.sql` and data from `src/main/resources/db/data.sql`.

*   **H2 Console:** http://localhost:8080/h2-console
*   **JDBC URL:** jdbc:h2:file:./testdb
*   **Username:** sa
*   **Password:** (empty)

## API Documentation

The API documentation is generated using Springdoc OpenAPI and is available at:

*   **Swagger UI:** http://localhost:8080/swagger-ui/index.html

## How to Run

1.  Clone the repository.
2.  Build the project using Maven: `mvn clean install`
3.  Run the application: `java -jar target/SpringBoot3H2MyBatisPlus-0.0.1-SNAPSHOT.jar`
4.  The application will be available at `http://localhost:8080`.
