# QuizMaster – Full Stack Quiz Application

QuizMaster is a full-stack quiz application developed using Java, Spring Boot, MySQL, and HTML, CSS, and JavaScript. It allows students to register, log in, participate in quizzes, view scores, and track their quiz history. It also provides an admin dashboard for managing quiz questions.

## Features

- Student Registration and Login
- Quiz Questions and Quiz Submission
- Automatic Score Calculation
- Student Result History
- Admin Dashboard
- Add and Delete Quiz Questions
- REST API Integration
- MySQL Database Connectivity

## Technologies Used

**Backend**
- Java 21
- Spring Boot
- Spring Data JPA
- Maven
- REST APIs

**Frontend**
- HTML5
- CSS3
- JavaScript

**Database**
- MySQL

**Tools**
- Visual Studio Code
- IntelliJ IDEA
- Git and GitHub
- Postman

## Project Structure

```text
QuizMaster/
├── Backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/quizmaster/
│   │   │   │   ├── config/
│   │   │   │   ├── controller/
│   │   │   │   ├── dto/
│   │   │   │   ├── entity/
│   │   │   │   ├── repository/
│   │   │   │   ├── service/
│   │   │   │   └── QuizmasterBackendApplication.java
│   │   │   └── resources/
│   │   │       └── application.properties
│   └── pom.xml
│
├── Frontend/
│   ├── css/
│   │   └── style.css
│   ├── js/
│   ├── index.html
│   ├── login.html
│   ├── register.html
│   ├── quiz.html
│   ├── result.html
│   ├── history.html
│   └── admin-dashboard.html
│
└── README.md
```

## Prerequisites

Install the following before running the project:

- Java JDK 21
- MySQL Server
- Python 3
- Git

## Database Setup

1. Open MySQL Workbench or MySQL Command Line.
2. Create the database:

```sql
CREATE DATABASE quizmaster;
```

3. Configure your database credentials using environment variables.

## Backend Setup

Open PowerShell and navigate to the backend:

```powershell
cd Backend
```

Set your MySQL credentials in PowerShell:

```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="YOUR_MYSQL_PASSWORD"
```

Run the Spring Boot application:

```powershell
.\mvnw.cmd spring-boot:run
```

Backend runs at:

`http://localhost:8081`

## Frontend Setup
