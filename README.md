# QuizForge — Online Examination Platform

A one-week MVP built with Java 17, Spring Boot, Spring Security (session authentication), Spring Data JPA, MySQL, and vanilla HTML/CSS/JavaScript.

## Features
- Student registration and login; passwords are BCrypt-hashed.
- Admin account bootstrap through environment variables (no hard-coded default admin password).
- Admin can create quizzes, add MCQ questions, and publish/unpublish quizzes.
- Students can view published quizzes and start a single attempt per quiz.
- Timed quiz UI with question navigation and answer autosave.
- Server-side deadline checks and score calculation, including optional negative marking.
- Results summary and student result history.
- Correct answers are not returned to the browser.

## Requirements
- JDK 17 or newer
- Maven 3.9+
- MySQL 8+

## 1. Create the database

```sql
CREATE DATABASE quizforge;
```

The app uses `jdbc:mysql://localhost:3306/quizforge` by default. Update `src/main/resources/application.properties` or set environment variables if your MySQL username/password differ.

## 2. Configure database and admin account

Linux/macOS:
```bash
export DB_USERNAME=root
export DB_PASSWORD=your_mysql_password
export ADMIN_EMAIL=admin@example.com
export ADMIN_PASSWORD='ChangeThisPassword123'
```

Windows PowerShell:
```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
$env:ADMIN_EMAIL="admin@example.com"
$env:ADMIN_PASSWORD="ChangeThisPassword123"
```

The admin is created on startup only if both admin variables are supplied, the password is at least 8 characters, and that email does not already exist. Do not use a real or shared password in source code.

## 3. Run

From the project root:
```bash
mvn spring-boot:run
```

Open **http://localhost:8080**. Register a student account, or sign in using the admin credentials configured above.

## 4. Basic workflow

1. Sign in as admin.
2. Create a quiz and choose its duration, marks per correct answer, and negative marks.
3. Use **Add question** to add MCQs. For each question, provide four options and the correct option (A/B/C/D).
4. Publish the quiz.
5. Register/sign in as a student in another browser/incognito session and start the quiz.
6. Select answers, navigate between questions, and submit before the timer expires.

## API overview

| Method | Endpoint | Access | Purpose |
|---|---|---|---|
| POST | `/api/auth/register` | Public | Register student |
| POST | `/api/auth/login` | Public | Login |
| POST | `/api/auth/logout` | Authenticated | Logout |
| GET | `/api/auth/me` | Authenticated | Current user |
| GET | `/api/quizzes` | Authenticated | List published quizzes |
| GET | `/api/quizzes/{id}/questions` | Authenticated | Fetch public question data |
| GET | `/api/admin/quizzes` | Admin | List all quizzes |
| POST | `/api/admin/quizzes` | Admin | Create quiz |
| POST | `/api/admin/quizzes/{id}/questions` | Admin | Add MCQ |
| PATCH | `/api/admin/quizzes/{id}/publish` | Admin | Toggle publish status |
| POST | `/api/attempts/{quizId}/start` | Student | Start attempt |
| PUT | `/api/attempts/{attemptId}/answer` | Student | Save answer |
| POST | `/api/attempts/{attemptId}/submit` | Student | Submit and score |
| GET | `/api/attempts/mine` | Student | Own results |

## Important limitations (MVP)
- One attempt per student per quiz. There is no retake/reset UI.
- An attempt cannot currently be resumed after closing the browser. The attempt remains recorded; the user cannot start another attempt.
- Admin adds questions through a sequence of browser prompts. This is intentionally basic and should be replaced with a proper question editor for a polished release.
- No email verification, password reset, image questions, CSV import, leaderboard, proctoring, or detailed analytics.
- CSRF protection is disabled to keep this small same-origin demo straightforward. Before production, enable CSRF protection and send the CSRF token with state-changing requests, add rate limiting, HTTPS, stronger validation, audit logging, and operational backups.
- The client timer is for user feedback; the server calculates the deadline from the persisted attempt start time. This is not a proctoring or anti-cheating system.
- `spring.jpa.hibernate.ddl-auto=update` is convenient for a student project. Use Flyway/Liquibase migrations for production.

## Suggested next improvements
1. Add an admin question editor with edit/delete and bulk question import.
2. Add attempt resume and explicit expiry handling.
3. Add quiz-level result analytics and CSV export.
4. Add automated tests for authentication, permissions, scoring, and time limits.
5. Add CSRF protection and deployment configuration before public hosting.
