-- ============================================================
-- ONLINE QUIZ SYSTEM - MySQL Database Schema
-- ============================================================
-- Run this file to manually create the database and tables
-- OR let Spring Boot auto-create them (spring.jpa.hibernate.ddl-auto=update)
-- ============================================================

-- Create the database
CREATE DATABASE IF NOT EXISTS quiz_system;
USE quiz_system;

-- ============================================================
-- TABLE 1: users
-- Stores all registered users
-- ============================================================
CREATE TABLE IF NOT EXISTS users (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name  VARCHAR(50)  NOT NULL,
    last_name   VARCHAR(50)  NOT NULL,
    email       VARCHAR(100) NOT NULL UNIQUE,
    password    VARCHAR(255) NOT NULL,           -- Stored as BCrypt hash
    role        ENUM('USER', 'ADMIN') NOT NULL DEFAULT 'USER',
    created_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    INDEX idx_users_email (email)
);

-- ============================================================
-- TABLE 2: questions
-- Stores all quiz questions with options and correct answer
-- ============================================================
CREATE TABLE IF NOT EXISTS questions (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    question_text   VARCHAR(500) NOT NULL,
    option_a        VARCHAR(200) NOT NULL,
    option_b        VARCHAR(200) NOT NULL,
    option_c        VARCHAR(200) NOT NULL,
    option_d        VARCHAR(200) NOT NULL,
    correct_answer  CHAR(1) NOT NULL,            -- A, B, C, or D
    category        VARCHAR(100),
    difficulty      ENUM('EASY', 'MEDIUM', 'HARD') NOT NULL DEFAULT 'MEDIUM',
    created_at      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    INDEX idx_questions_category (category),
    INDEX idx_questions_difficulty (difficulty)
);

-- ============================================================
-- TABLE 3: quiz_attempts
-- Stores each individual answer a user gives
-- ============================================================
CREATE TABLE IF NOT EXISTS quiz_attempts (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id         BIGINT NOT NULL,
    question_id     BIGINT NOT NULL,
    selected_answer CHAR(1) NOT NULL,            -- A, B, C, or D
    is_correct      BOOLEAN NOT NULL DEFAULT FALSE,
    session_id      VARCHAR(50) NOT NULL,        -- Groups answers from same quiz
    attempted_at    DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (question_id) REFERENCES questions(id) ON DELETE CASCADE,

    INDEX idx_attempts_session (session_id),
    INDEX idx_attempts_user (user_id)
);

-- ============================================================
-- TABLE 4: results
-- Stores the final score for each completed quiz session
-- ============================================================
CREATE TABLE IF NOT EXISTS results (
    id                  BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id             BIGINT NOT NULL,
    session_id          VARCHAR(50) NOT NULL UNIQUE,
    total_questions     INT NOT NULL,
    correct_answers     INT NOT NULL,
    wrong_answers       INT NOT NULL,
    score_percentage    DOUBLE NOT NULL,
    passed              BOOLEAN NOT NULL DEFAULT FALSE,
    completed_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,

    INDEX idx_results_user (user_id),
    INDEX idx_results_session (session_id)
);

-- ============================================================
-- SAMPLE DATA: Insert an admin user
-- Password is: admin123 (BCrypt hash)
-- ============================================================
INSERT INTO users (first_name, last_name, email, password, role) VALUES (
    'Admin',
    'User',
    'admin@quiz.com',
    '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi',  -- admin123
    'ADMIN'
);

-- ============================================================
-- SAMPLE DATA: Insert some sample questions
-- ============================================================
INSERT INTO questions (question_text, option_a, option_b, option_c, option_d, correct_answer, category, difficulty) VALUES

-- Java Questions
('What is the default value of an int in Java?',
 '0', 'null', '-1', '1', 'A', 'Java', 'EASY'),

('Which of these is NOT a Java primitive type?',
 'int', 'boolean', 'String', 'char', 'C', 'Java', 'EASY'),

('What does JVM stand for?',
 'Java Virtual Memory', 'Java Variable Method', 'Java Virtual Machine', 'Just Virtual Machine', 'C', 'Java', 'EASY'),

('Which keyword is used to inherit a class in Java?',
 'implement', 'extends', 'inherits', 'super', 'B', 'Java', 'EASY'),

-- Spring Boot Questions
('What annotation is used to mark a class as a Spring component?',
 '@Bean', '@Service', '@Component', '@Controller', 'C', 'Spring', 'MEDIUM'),

('Which annotation turns a class into a REST controller in Spring?',
 '@Controller', '@RestController', '@RequestController', '@ApiController', 'B', 'Spring', 'EASY'),

('What does @Autowired do in Spring?',
 'Creates a new object', 'Injects a dependency automatically', 'Maps a URL', 'Validates input', 'B', 'Spring', 'EASY'),

-- Database Questions
('What does SQL stand for?',
 'Structured Query Language', 'Simple Query Language', 'Standard Query Logic', 'System Query Language', 'A', 'Database', 'EASY'),

('Which SQL command is used to retrieve data?',
 'GET', 'FETCH', 'SELECT', 'RETRIEVE', 'C', 'Database', 'EASY'),

('What is a PRIMARY KEY in a database?',
 'A key that opens the database', 'A unique identifier for each row', 'The first column in a table', 'An encrypted password', 'B', 'Database', 'EASY');
