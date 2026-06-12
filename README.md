# Book Management Microservice

A simple RESTful microservice for managing books, built with Java Spring Boot and PostgreSQL.

## Tech Stack Used

- Java (openjdk version "25.0.3")
- Spring Boot 4.1.0
- PostgreSQL
- Maven
- Lombok

## Environment Variables

This project uses environment variables to protect sensitive data.
Set the following environment variable before running the project:

 `DB_PASSWORD` = PostgreSQL database password = `yourpassword`

## Database Setup

1. Open pgAdmin or psql terminal
2. Create a new database:
```sql
CREATE DATABASE bookdb;
```

## How to Run

1. Clone this repository:
```bash
git clone https://github.com/CecilCherish/springboot-microservice-task-Cecillia-Cherish-M.git
cd springboot-microservice-task-Cecillia-Cherish-M
```

2. Set environment variable:
```bash
# Windows (Command Prompt)
set DB_PASSWORD=yourpassword

# Windows (PowerShell)
$env:DB_PASSWORD="yourpassword"

# Mac/Linux
export DB_PASSWORD=yourpassword
```

3. Run the application:
```bash
mvn spring-boot:run
```

4. The application will start on:
   http://localhost:8081

## API Endpoints

Base URL: `http://localhost:8081`

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/books` | Add a new book |
| GET | `/api/books` | Get all books |
| GET | `/api/books/{id}` | Get a book by ID |
| PUT | `/api/books/{id}` | Full update a book |
| PATCH | `/api/books/{id}` | Partial update a book |
| DELETE | `/api/books/{id}` | Delete a book |

## Sample Postman Requests

### POST - Add a New Book
POST http://localhost:8081/api/books

Content-Type: application/json
{
"title": "Ayam Sakit",
"author": "Ichsan R.",
"isbn": "978-602-208-121-0",
"publishedDate": "2013-10-01"
}

### GET - Get All Books
GET http://localhost:8081/api/books

### GET - Get Book by ID
GET http://localhost:8081/api/books/1

### PUT - Full Update
PUT http://localhost:8081/api/books/1

Content-Type: application/json
{
"title": "Ayam Sakit",
"author": "Ichsan R.",
"isbn": "978-602-208-121-0",
"publishedDate": "2013-10-01"
}

### PATCH - Partial Update
PATCH http://localhost:8081/api/books/1

Content-Type: application/json
{
"title": "Ayam Goreng"
}

### DELETE - Delete a Book
DELETE http://localhost:8081/api/books/1

## Sample Response Format

### Success Response
```json
{
    "success": true,
    "message": "Book created successfully",
    "data": {
        "id": 1,
        "title": "Ayam Sakit",
        "author": "Ichsan R.",
        "isbn": "978-602-208-121-0",
        "publishedDate": "2013-10-01"
    }
}
```

### Error Response
```json
{
    "success": false,
    "message": "Book not found with id: 99",
    "data": null
}
```