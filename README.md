# First-Java-CRUD-REST

**Student:** Ndayishimiye Birezi Prince  
**Student ID:** `73704`  
**Course:** Team Project – IT (Vistula University)  
**Partner:** Lwandile Nonhle Sibanda (`73206`)

## Overview
A Spring Boot 3 REST API extension of **The Cozy Corner Community Library** CRUD application. Both the web UI (`/`) and the JSON REST API (`/api/books`) operate on the same in-memory `BookRepository` data layer.

## Prerequisites
- Java 21 (JDK 21)
- Maven 3.9+ (or IntelliJ IDEA bundled Maven)

## Running the Application
```bash
mvn spring-boot:run
```
Once started:
- **Web UI:** `http://localhost:8080/`
- **REST API:** `http://localhost:8080/api/books`
- **App Info:** `http://localhost:8080/api/info`

## Available API Endpoints

| HTTP Method | Endpoint | Description | Status Codes |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/books` | Return all books | `200 OK` |
| `GET` | `/api/books/{id}` | Return a book by ID | `200 OK`, `404 Not Found`, `400 Bad Request` |
| `POST` | `/api/books` | Create (donate) a new book | `201 Created`, `400 Bad Request` |
| `PUT` | `/api/books/{id}` | Update an existing book | `200 OK`, `400 Bad Request`, `404 Not Found` |
| `DELETE` | `/api/books/{id}` | Delete a book by ID | `204 No Content`, `404 Not Found`, `409 Conflict` |
| `GET` | `/api/books?name=Clean` | Filter books by title/author/genre/vibe (also supports `?q=...` and `&available=true`) | `200 OK` |
| `POST` | `/api/books/{id}/borrow` | Borrow a copy of a book | `200 OK`, `400 Bad Request`, `404 Not Found`, `409 Conflict` |
| `POST` | `/api/books/{id}/return` | Return a borrowed copy | `200 OK`, `400 Bad Request`, `404 Not Found`, `409 Conflict` |
| `GET` | `/api/info` | Application & student metadata | `200 OK` |
| `GET` | `/api/books/statistics` | Dynamic book count & contributor student ID (added via Partner PR) | `200 OK` |

## Example API Requests (`curl`)

### 1. Get all books
```bash
curl -i http://localhost:8080/api/books
```

### 2. Get a book by ID
```bash
curl -i http://localhost:8080/api/books/1
```

### 3. Filter books by name
```bash
curl -i "http://localhost:8080/api/books?name=Dune"
```

### 4. Create a new book
```bash
curl -i -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{"title":"Effective Java","author":"Joshua Bloch","genre":"Programming","vibeTag":"Deep Focus","totalCopies":3}'
```

### 5. Update a book
```bash
curl -i -X PUT http://localhost:8080/api/books/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"Clean Code (2nd Ed)","author":"Robert C. Martin","genre":"Software Engineering","vibeTag":"Late-Night Coding","totalCopies":4}'
```

### 6. Delete a book
```bash
curl -i -X DELETE http://localhost:8080/api/books/4
```

### 7. Trigger 404 Not Found
```bash
curl -i http://localhost:8080/api/books/999
```

### 8. Application Info
```bash
curl -i http://localhost:8080/api/info
```

### 9. Statistics (Partner PR)
```bash
curl -i http://localhost:8080/api/books/statistics
```

## Merged Pull Requests
- **Partner's PR in this repository (`GET /api/books/statistics`):** `[ADD_LINK_AFTER_MERGE]`
- **My PR in partner's repository (`73206-LwandileNonhleSibanda`):** `[ADD_LINK_AFTER_MERGE]`

## Screenshots
See the `doc/` directory for screenshots of the running application, CRUD operations, filtering, error handling, and the statistics endpoint.
