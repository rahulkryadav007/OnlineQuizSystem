# 🎯 Online Quiz System

A **Spring Boot REST API** for conducting online quizzes with JWT authentication, role-based authorization, question management, quiz sessions, automatic scoring, and result history.

Built as a **Java Backend / Spring Boot portfolio project** demonstrating secure REST API development and layered backend architecture.

## ✨ Features

- User registration and login
- JWT-based authentication
- Role-based access control (`USER` / `ADMIN`)
- Admin CRUD for quiz questions
- Quiz session tracking
- Category-based question retrieval
- Automatic score calculation and pass/fail evaluation
- Personal quiz result history
- DTO-based API contracts
- Input validation and global exception handling
- Correct answers protected from normal quiz responses
- Duplicate answer prevention

## 🏗️ Architecture

```text
Client / Postman
       ↓
REST Controllers
       ↓
Service Layer
       ↓
Repository Layer
       ↓
MySQL

Security:
Request → JWT Filter → Spring Security → Controller
```

## 🧰 Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Backend development |
| Spring Boot 3.2.0 | REST API framework |
| Spring Security | Authentication & authorization |
| JWT (jjwt 0.11.5) | Token-based authentication |
| Spring Data JPA | Persistence / ORM |
| Hibernate | Object-relational mapping |
| MySQL 8.x | Relational database |
| Maven | Build & dependency management |
| Lombok | Boilerplate reduction |
| Postman | API testing |

## 📂 Project Structure

```text
src/main/java/com/quizsystem/
├── controller/      # REST endpoints
├── service/         # Business logic
├── repository/      # Database access
├── model/           # Entity classes
├── dto/             # Request/response objects
├── security/        # JWT authentication
├── config/          # Security configuration
└── exception/       # Global error handling
```

## 🔐 Authentication Flow

1. Register or log in.
2. Server validates credentials and returns a JWT.
3. Send the token with protected requests:

```text
Authorization: Bearer <JWT_TOKEN>
```

4. Spring Security validates the token.
5. Admin endpoints additionally require the `ADMIN` role.

## 🔌 API Reference

### Authentication

| Method | Endpoint | Access |
|---|---|---|
| `POST` | `/api/auth/register` | Public |
| `POST` | `/api/auth/login` | Public |

### Quiz

| Method | Endpoint | Access |
|---|---|---|
| `GET` | `/api/quiz/start` | Authenticated |
| `GET` | `/api/quiz/questions` | Authenticated |
| `GET` | `/api/quiz/questions/category/{name}` | Authenticated |
| `POST` | `/api/quiz/submit` | Authenticated |
| `GET` | `/api/quiz/result/{sessionId}` | Authenticated |
| `GET` | `/api/quiz/my-results` | Authenticated |

### Administration

| Method | Endpoint | Access |
|---|---|---|
| `POST` | `/api/admin/questions` | ADMIN |
| `GET` | `/api/admin/questions` | ADMIN |
| `PUT` | `/api/admin/questions/{id}` | ADMIN |
| `DELETE` | `/api/admin/questions/{id}` | ADMIN |

## 📊 Scoring

```text
score = (correctAnswers / totalQuestions) × 100
```

A score of **60% or higher** is considered a pass according to the current application behavior.

## 🚀 Run Locally

### Prerequisites

- Java 17+
- Maven 3+
- MySQL 8+
- Postman (recommended)

### Setup

```bash
git clone https://github.com/rahulkryadav007/OnlineQuizSystem.git
cd OnlineQuizSystem
```

Create the database:

```sql
CREATE DATABASE quiz_system;
```

Configure `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/quiz_system
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

Start the application:

```bash
mvn spring-boot:run
```

The API runs at `http://localhost:8080`.

> Never commit real database passwords, JWT secrets, or other credentials.

## 🧪 Suggested API Test Flow

```text
Register → Login → Copy JWT → Start Quiz → Get Questions
→ Submit Answers → View Result
```

Admin flow:

```text
Admin Login → Copy JWT → Create / Update / Delete Questions
```

## 🎓 What This Project Demonstrates

- RESTful API design with Spring Boot
- JWT authentication and Spring Security
- Role-based authorization
- Layered backend architecture
- DTO pattern and clean API contracts
- Spring Data JPA / Hibernate
- MySQL integration
- Validation and global exception handling
- Quiz-session and result management

## 👨‍💻 Author

**Rahul Kumar Yadav**  
Java Backend Developer | Spring Boot | Python | IT Trainer

[GitHub](https://github.com/rahulkryadav007)
