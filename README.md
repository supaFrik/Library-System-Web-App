# Simple Library Management System (Spring Boot)

A simple RESTful Library Management System built with **Spring Boot 3**, **Spring Web**, and **Spring Data JPA**.

It supports:
- Managing **Books** (CRUD)
- Managing **Users** (create, list, get by id, delete)
- Issuing and returning **Loans** (borrow/return workflow)

## Tech stack

- Java 17
- Spring Boot 3.2.4
- Spring Web (REST)
- Spring Data JPA (Hibernate)
- MySQL
- Lombok

## Project structure (high level)

- `org.library.Main` – Spring Boot application entrypoint
- `org.library.controller` – REST controllers (`BookController`, `UserController`, `LoanController`)
- `org.library.service` – business logic
- `org.library.repository` – Spring Data JPA repositories
- `org.library.entity` – JPA entities (`Book`, `User`, `Loan`)

## Requirements

- Java 17
- Maven
- MySQL running locally

## Database setup

This project is configured to use MySQL via `src/main/resources/application.properties`:

- Database: `library_system`
- URL: `jdbc:mysql://localhost:3306/library_system`
- Username: `root`
- Password: *(empty by default)*

Create the database:

```sql
CREATE DATABASE library_system;
```

Notes:
- `spring.jpa.hibernate.ddl-auto=update` is enabled, so tables will be created/updated automatically based on the entities.
- If your MySQL password is not empty, update `spring.datasource.password`.

## Run the application

From the project root:

```bat
mvn spring-boot:run
```

The app will start on (default):
- `http://localhost:8080`

## REST API

Base URL:
- `http://localhost:8080`

### Books API (`/api/books`)

- `POST /api/books` – create a book
- `GET /api/books` – list all books
- `GET /api/books/{id}` – get book by id
- `PUT /api/books/{id}` – update a book
- `DELETE /api/books/{id}` – delete a book

Example body:

```json
{
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "status": false
}
```

Implementation note:
- `PUT /api/books/{id}` currently ignores the `{id}` path variable and just saves the request body. For consistency, include the `id` in the JSON body when updating.

### Users API (`/api/users`)

- `POST /api/users` – create a user
- `GET /api/users` – list all users
- `GET /api/users/{id}` – get user by id
- `DELETE /api/users/{id}` – delete user

Example body:

```json
{
  "firstName": "Ada",
  "lastName": "Lovelace",
  "email": "ada@example.com"
}
```

### Loans API (`/api/loans`)

- `POST /api/loans/{userId}/issue/{bookId}` – issue (borrow) a book to a user
  - Returns `200 OK` + `Loan` JSON on success
  - Returns `400 Bad Request` if the service returns `null` (current controller behavior)
  - The service may throw runtime errors like `Book not found`, `User not found`, `Book is borrowed`

- `PUT /api/loans/return/{id}` – return a book by loan id
  - Returns `200 OK` + `Loan` JSON on success
  - May throw runtime errors like `Loan not found`, `This book is already returned`

## Quick test with curl (Windows cmd.exe)

Create a user:

```bat
curl -X POST http://localhost:8080/api/users -H "Content-Type: application/json" -d "{\"firstName\":\"Ada\",\"lastName\":\"Lovelace\",\"email\":\"ada@example.com\"}"
```

Create a book:

```bat
curl -X POST http://localhost:8080/api/books -H "Content-Type: application/json" -d "{\"title\":\"Clean Code\",\"author\":\"Robert C. Martin\",\"status\":false}"
```

Issue book (replace ids):

```bat
curl -X POST http://localhost:8080/api/loans/1/issue/1
```

Return book (replace loan id):

```bat
curl -X PUT http://localhost:8080/api/loans/return/1
```


