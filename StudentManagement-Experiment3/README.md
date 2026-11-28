# Student Management System — Enterprise Java Lab Experiment 3

A Spring Boot REST API demonstrating CRUD operations (Create, Read, Update and Delete) for student records. Student data is stored temporarily in an in-memory `ArrayList`; no database is used.

## Requirements

- Java 21
- IntelliJ IDEA (or another Java IDE)
- Maven (the project includes a `pom.xml`; IntelliJ can import and run Maven projects)
- Internet connection on the first build to download Maven dependencies

## Project structure

```text
StudentManagement/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/com/example/ucs067/studentmanagement/
        │   ├── StudentManagementApplication.java
        │   ├── Student.java
        │   └── HelloController.java
        └── resources/
            └── application.properties
```

## How to open and run

1. Extract the ZIP file.
2. Open IntelliJ IDEA.
3. Choose **File → Open** and select the extracted `StudentManagement` folder (the folder containing `pom.xml`).
4. Allow IntelliJ to load/reload the Maven project and download dependencies.
5. Make sure the Project SDK is set to Java 21.
6. Open `StudentManagementApplication.java` and click the green Run icon beside `main`, or run `StudentManagementApplication`.
7. The server starts at `http://localhost:8081`.

You should see a Spring Boot started message in the Run console.

## API endpoints

| Operation | HTTP method | URL |
|---|---|---|
| Get all students | GET | `http://localhost:8081/students` |
| Get student by ID | GET | `http://localhost:8081/students/1` |
| Add a student | POST | `http://localhost:8081/students` |
| Update a student | PUT | `http://localhost:8081/students/2` |
| Delete a student | DELETE | `http://localhost:8081/students/3` |

### 1. Read all students

Open this URL in a browser:

```text
http://localhost:8081/students
```

Initial records:

```json
[
  {"id":1,"name":"Rahul","email":"rahul@example.com"},
  {"id":2,"name":"Priya","email":"priya@example.com"},
  {"id":3,"name":"Amit","email":"amit@example.com"}
]
```

### 2. Add a student (POST)

Run in macOS/Linux Terminal:

```bash
curl -X POST http://localhost:8081/students \
  -H "Content-Type: application/json" \
  -d '{"id":4,"name":"Neha","email":"neha@example.com"}'
```

Then open `http://localhost:8081/students` to verify the new record.

### 3. Get a student by ID (GET)

```bash
curl -i http://localhost:8081/students/1
```

A matching ID returns `200 OK`. An ID that does not exist returns `404 Not Found`.

### 4. Update a student (PUT)

```bash
curl -X PUT http://localhost:8081/students/2 \
  -H "Content-Type: application/json" \
  -d '{"id":2,"name":"Priya Sharma","email":"priya.sharma@example.com"}'
```

A matching ID returns the updated student. An ID that does not exist returns `404 Not Found`.

### 5. Delete a student (DELETE)

```bash
curl -i -X DELETE http://localhost:8081/students/3
```

A successful deletion returns `200 OK` and `Student deleted successfully`.

To test a missing student:

```bash
curl -i http://localhost:8081/students/3
```

The deleted student should no longer be found, so the response is `404 Not Found`.

## Implementation steps

1. Created a Spring Boot Maven project with the Spring Web dependency.
2. Created the `Student` model with `id`, `name` and `email` fields.
3. Added a default constructor so Spring can create a `Student` from JSON.
4. Added getters and setters to read and update object fields.
5. Created an in-memory `List<Student>` with three initial records.
6. Implemented GET endpoints to retrieve all students and a student by ID.
7. Implemented a POST endpoint using `@RequestBody` to add a student.
8. Implemented a PUT endpoint using `@PathVariable` and `@RequestBody` to update a student.
9. Implemented a DELETE endpoint to remove a student by ID.
10. Used `ResponseEntity` to return `200 OK` for successful lookups/updates/deletions and `404 Not Found` when an ID is absent.

## Key concepts and learning outcomes

- REST APIs and HTTP methods: GET, POST, PUT and DELETE.
- Spring Boot `@RestController`.
- Mapping requests with `@GetMapping`, `@PostMapping`, `@PutMapping` and `@DeleteMapping`.
- Receiving JSON using `@RequestBody`.
- Reading URL values using `@PathVariable`.
- Returning HTTP responses using `ResponseEntity`.
- Java model classes, constructors, getters and setters.
- Storing and manipulating objects using `List` and `ArrayList`.
- Basic handling of a missing student using HTTP 404.

## Important note

This experiment uses in-memory storage only. Student records are lost when the application stops or restarts. A database is not connected in this experiment.
