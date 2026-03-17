# 🎯 Online Quiz System - Spring Boot REST API

A beginner-friendly **Online Quiz System** built with Java, Spring Boot, MySQL, and JWT Authentication.
Perfect for a **fresher portfolio project**.

---

## 📁 Project Structure

```
online-quiz-system/
├── src/main/java/com/quizsystem/
│   ├── OnlineQuizSystemApplication.java   ← Main entry point
│   │
│   ├── model/                             ← Database entity classes
│   │   ├── User.java
│   │   ├── Question.java
│   │   ├── QuizAttempt.java
│   │   └── Result.java
│   │
│   ├── dto/                               ← Data Transfer Objects
│   │   ├── RegisterRequest.java
│   │   ├── LoginRequest.java
│   │   ├── AuthResponse.java
│   │   ├── QuestionRequest.java
│   │   ├── QuestionResponse.java
│   │   ├── QuizAnswerRequest.java
│   │   ├── QuizSubmitRequest.java
│   │   └── ResultResponse.java
│   │
│   ├── repository/                        ← Database access layer
│   │   ├── UserRepository.java
│   │   ├── QuestionRepository.java
│   │   ├── QuizAttemptRepository.java
│   │   └── ResultRepository.java
│   │
│   ├── service/                           ← Business logic
│   │   ├── AuthService.java
│   │   ├── QuestionService.java
│   │   └── QuizService.java
│   │
│   ├── controller/                        ← REST API endpoints
│   │   ├── AuthController.java
│   │   ├── AdminController.java
│   │   └── QuizController.java
│   │
│   ├── security/                          ← JWT security setup
│   │   ├── JwtUtil.java
│   │   ├── JwtAuthenticationFilter.java
│   │   └── CustomUserDetailsService.java
│   │
│   ├── config/
│   │   └── SecurityConfig.java            ← Spring Security config
│   │
│   └── exception/                         ← Error handling
│       ├── GlobalExceptionHandler.java
│       ├── ResourceNotFoundException.java
│       └── BadRequestException.java
│
├── src/main/resources/
│   └── application.properties             ← App configuration
│
├── database-schema.sql                    ← MySQL database schema
└── pom.xml                                ← Maven dependencies
```

---

## 🛠️ Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 17 | Programming Language |
| Spring Boot | 3.2.0 | Framework |
| Spring Security | Included | Authentication |
| Spring Data JPA | Included | Database ORM |
| MySQL | 8.x | Database |
| JWT (jjwt) | 0.11.5 | Token-based Auth |
| Lombok | Latest | Reduce boilerplate |
| Maven | 3.x | Build Tool |

---

## ⚙️ Setup Instructions

### Step 1: Prerequisites
- Install **Java 17** (or higher)
- Install **MySQL 8.x**
- Install **Maven**
- Install **Postman** (for testing)

### Step 2: Database Setup
```sql
-- Option 1: Run the schema file
mysql -u root -p < database-schema.sql

-- Option 2: Let Spring Boot auto-create tables
-- Just create the database:
CREATE DATABASE quiz_system;
```

### Step 3: Configure application.properties
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/quiz_system
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

### Step 4: Run the Application
```bash
# Using Maven
mvn spring-boot:run

# OR build and run JAR
mvn clean package
java -jar target/online-quiz-system-0.0.1-SNAPSHOT.jar
```

The server starts at: **http://localhost:8080**

---

## 🔐 How JWT Authentication Works

```
1. User registers or logs in
2. Server validates credentials
3. Server generates a JWT token
4. Client stores the token
5. Client sends token in every request:
   Header: Authorization: Bearer <token>
6. Server validates token on each request
```

---

## 📋 API Endpoints

### Authentication (Public - No token needed)

| Method | URL | Description |
|--------|-----|-------------|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Login and get JWT token |

### Quiz (Requires JWT token)

| Method | URL | Description |
|--------|-----|-------------|
| GET | `/api/quiz/start` | Get a new session ID |
| GET | `/api/quiz/questions` | Get all questions |
| GET | `/api/quiz/questions/category/{name}` | Get questions by category |
| POST | `/api/quiz/submit` | Submit answers and get score |
| GET | `/api/quiz/result/{sessionId}` | Get result by session |
| GET | `/api/quiz/my-results` | Get all my results |

### Admin (Requires JWT token + ADMIN role)

| Method | URL | Description |
|--------|-----|-------------|
| POST | `/api/admin/questions` | Add a new question |
| GET | `/api/admin/questions` | Get all questions with answers |
| PUT | `/api/admin/questions/{id}` | Update a question |
| DELETE | `/api/admin/questions/{id}` | Delete a question |

---

## 🧪 Postman API Examples

### 1. Register a New User

**POST** `http://localhost:8080/api/auth/register`

Headers:
```
Content-Type: application/json
```

Body:
```json
{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@example.com",
    "password": "password123"
}
```

Response (201 Created):
```json
{
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "email": "john@example.com",
    "firstName": "John",
    "role": "USER"
}
```

---

### 2. Login

**POST** `http://localhost:8080/api/auth/login`

Body:
```json
{
    "email": "john@example.com",
    "password": "password123"
}
```

Response (200 OK):
```json
{
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "email": "john@example.com",
    "firstName": "John",
    "role": "USER"
}
```

> **⚠️ Copy the token!** You'll need it for all other requests.

---

### 3. Login as Admin (Sample Data)

**POST** `http://localhost:8080/api/auth/login`

Body:
```json
{
    "email": "admin@quiz.com",
    "password": "admin123"
}
```

---

### 4. Add a Question (Admin Only)

**POST** `http://localhost:8080/api/admin/questions`

Headers:
```
Content-Type: application/json
Authorization: Bearer <YOUR_ADMIN_TOKEN>
```

Body:
```json
{
    "questionText": "What does OOP stand for?",
    "optionA": "Object Oriented Programming",
    "optionB": "Object Ordered Processing",
    "optionC": "Open Oriented Protocol",
    "optionD": "Outer Object Processing",
    "correctAnswer": "A",
    "category": "Java",
    "difficulty": "EASY"
}
```

Response (201 Created):
```json
{
    "id": 11,
    "questionText": "What does OOP stand for?",
    "optionA": "Object Oriented Programming",
    "optionB": "Object Ordered Processing",
    "optionC": "Open Oriented Protocol",
    "optionD": "Outer Object Processing",
    "category": "Java",
    "difficulty": "EASY"
}
```

---

### 5. Get All Questions (User)

**GET** `http://localhost:8080/api/quiz/questions`

Headers:
```
Authorization: Bearer <YOUR_TOKEN>
```

Response (200 OK):
```json
[
    {
        "id": 1,
        "questionText": "What is the default value of an int in Java?",
        "optionA": "0",
        "optionB": "null",
        "optionC": "-1",
        "optionD": "1",
        "category": "Java",
        "difficulty": "EASY"
    }
]
```

> Notice: `correctAnswer` is **NOT** included in this response!

---

### 6. Start a Quiz

**GET** `http://localhost:8080/api/quiz/start`

Headers:
```
Authorization: Bearer <YOUR_TOKEN>
```

Response:
```json
{
    "sessionId": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
    "message": "Quiz started! Use this sessionId when submitting your answers."
}
```

---

### 7. Submit Quiz Answers

**POST** `http://localhost:8080/api/quiz/submit`

Headers:
```
Content-Type: application/json
Authorization: Bearer <YOUR_TOKEN>
```

Body:
```json
{
    "sessionId": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
    "answers": [
        {
            "questionId": 1,
            "selectedAnswer": "A",
            "sessionId": "a1b2c3d4-e5f6-7890-abcd-ef1234567890"
        },
        {
            "questionId": 2,
            "selectedAnswer": "C",
            "sessionId": "a1b2c3d4-e5f6-7890-abcd-ef1234567890"
        },
        {
            "questionId": 3,
            "selectedAnswer": "C",
            "sessionId": "a1b2c3d4-e5f6-7890-abcd-ef1234567890"
        }
    ]
}
```

Response (200 OK):
```json
{
    "id": 1,
    "sessionId": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
    "totalQuestions": 3,
    "correctAnswers": 3,
    "wrongAnswers": 0,
    "scorePercentage": 100.0,
    "passed": true,
    "message": "🎉 Congratulations! You passed with 100.0%",
    "completedAt": "2024-01-15T10:30:00"
}
```

---

### 8. View My Results

**GET** `http://localhost:8080/api/quiz/my-results`

Headers:
```
Authorization: Bearer <YOUR_TOKEN>
```

Response:
```json
[
    {
        "id": 1,
        "sessionId": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
        "totalQuestions": 3,
        "correctAnswers": 3,
        "wrongAnswers": 0,
        "scorePercentage": 100.0,
        "passed": true,
        "message": "🎉 Congratulations! You passed with 100.0%",
        "completedAt": "2024-01-15T10:30:00"
    }
]
```

---

## ❌ Error Response Format

All errors return this consistent format:
```json
{
    "status": 404,
    "message": "Question not found with id: 99",
    "timestamp": "2024-01-15T10:30:00"
}
```

Validation errors:
```json
{
    "email": "Please enter a valid email address",
    "password": "Password must be at least 6 characters long"
}
```

---

## 🔑 Default Admin Account

```
Email:    admin@quiz.com
Password: admin123
Role:     ADMIN
```

> Change this password in production!

---

## 💡 How the Scoring Works

```
score = (correctAnswers / totalQuestions) * 100
pass  = score >= 60%
```

Example:
- 8 correct out of 10 = **80% score → PASSED** ✅
- 5 correct out of 10 = **50% score → FAILED** ❌

---

## 🚀 Features Summary

✅ User Registration & Login  
✅ JWT Token Authentication  
✅ Role-based Access Control (USER / ADMIN)  
✅ Admin: Add, Update, Delete Questions  
✅ User: Take Quiz with Session Tracking  
✅ Auto Score Calculation  
✅ View Personal Quiz History  
✅ Input Validation & Error Handling  
✅ Correct Answers Hidden from Users  
✅ Duplicate Answer Prevention  

---

## 📝 Notes for Resume

This project demonstrates:
- **Spring Boot** REST API development
- **JWT Authentication** and authorization
- **Spring Security** configuration
- **Spring Data JPA** for database operations
- **MySQL** database design
- **RESTful API** design principles
- **DTO pattern** for clean API contracts
- **Global Exception Handling**
- **Role-based Access Control**
