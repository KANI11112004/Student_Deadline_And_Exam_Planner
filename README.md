# 🎓 Student Deadline & Exam Planner API

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2.5-green?style=for-the-badge&logo=springboot)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Data_Persistence-blue?style=for-the-badge&logo=postgresql)
![Spring Security](https://img.shields.io/badge/Spring_Security-JWT-red?style=for-the-badge&logo=springsecurity)
![Swagger](https://img.shields.io/badge/Swagger-API_Docs-brightgreen?style=for-the-badge&logo=swagger)
![Spring Data JPA](https://img.shields.io/badge/Spring_Data_JPA-Hibernate-59666C?style=for-the-badge&logo=hibernate)
![JUnit 5](https://img.shields.io/badge/JUnit_5-Mockito-25A162?style=for-the-badge&logo=junit5)

A stateless RESTful backend built with **Java 17**, **Spring Boot 3.2.5**, and **PostgreSQL**, designed to help students manage daily standalone tasks alongside exam-linked preparation workflows with strict user-scoped security.

---

## 💡 Problem & Solution
Standard to-do apps treat every task in isolation, which does not reflect how students prepare for exams. While students have daily standalone tasks, exam preparation requires breaking down a major exam into smaller, trackable tasks.

This API combines **standalone task tracking** with **relational exam-linked tasks**, priorities, overdue filtering, and pagination in a single secure backend.

---

## 📸 API Documentation & Testing Proof

### 1. Interactive Swagger UI (OpenAPI 3)
![Swagger UI Screenshot](docs/swagger-ui.png)

### 2. Automated Unit Tests (JUnit 5 + Mockito)
![JUnit Test Results](docs/junit-tests.png)

---

## ✨ Key Engineering Highlights
* **Stateless JWT Authentication:** User registration and login secured with **Spring Security**, **BCrypt** password hashing, and signed **HS256 JWT tokens** validated per request via `OncePerRequestFilter`.
* **User-Scoped Data Isolation:** Every task and exam operation resolves the authenticated user from `SecurityContextHolder` (`findByUser`, `findByUserAndId`), and user-scoped repository queries to prevent unauthorized cross-user data access.
* **Layered Architecture & DTO Pattern:** Strict separation across `Controller → Service → Repository → Model`, decoupling PostgreSQL entities from API contracts using Request/Response DTOs and Jakarta Bean Validation.
* **Pagination, Filtering & Partial Updates:** Supports Spring Data JPA `Pageable`, dynamic filtering by completion status and priority (`LOW`, `MEDIUM`, `HIGH`), overdue task queries, and `PATCH` endpoints.
* **Global Exception Handling:** Centralized `@RestControllerAdvice` returning uniform JSON error payloads (`timestamp`, `status`, `message`) with accurate HTTP status codes (`400`, `401`, `404`, `500`).
* **Automated Unit Testing & OpenAPI Docs:** Service-layer logic verified with **JUnit 5 & Mockito** and documented via **Swagger UI** with JWT Bearer authorization.

---

## 🛠️ Tech Stack
* **Language & Framework:** Java 17, Spring Boot 3.2.5, Spring Web, Spring Data JPA (Hibernate)
* **Security:** Spring Security, JJWT (JSON Web Tokens), BCrypt
* **Database:** PostgreSQL
* **Validation & Boilerplate:** Jakarta Bean Validation, Lombok
* **Testing & Documentation:** JUnit 5, Mockito, Springdoc OpenAPI (Swagger UI)

---

## 🚀 Quick Start (Run Locally)

1. **Clone the repository**
   ```bash
   git clone https://github.com/KANI11112004/Student_Deadline_And_Exam_Planner.git
   cd Student_Deadline_And_Exam_Planner
   ```

2. **Configure PostgreSQL & JWT**
   Copy `src/main/resources/application.properties.example` to `application.properties` and set your PostgreSQL URL, credentials, and Base64-encoded `jwt.secret`.

3. **Run unit tests & start the server**
   ```bash
   .\mvnw.cmd test
   .\mvnw.cmd spring-boot:run
   ```

4. **Explore APIs via Swagger UI**
   Open `http://localhost:8080/swagger-ui/index.html` in your browser, register via `/auth/signup`, copy the token from `/auth/login`, and click **Authorize**.