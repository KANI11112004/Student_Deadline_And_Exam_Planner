# Student Deadline & Exam Planner

A full-stack enterprise-pattern application designed for academic management. This system allows multiple users to securely track deadlines and exams, ensuring strict data isolation through stateless authentication.

## 🚀 Technical Architecture

### **Backend**
* **Framework:** Spring Boot 3.2.5 (Java 17)
* **Security:** Spring Security with **JWT (JSON Web Tokens)** for stateless, secure authentication.
* **Persistence:** PostgreSQL with Hibernate JPA.
* **Date Handling:** Modern `java.time.LocalDate` for precision and timezone consistency.
* **Key Patterns:** DTO (Data Transfer Object) layering and Global Exception Handling.

### **Frontend (In Development)**
* **Framework:** React
* **Build Tool:** Vite
* **Environment:** Node.js

## 🛠️ Core Features

* **Multi-User Isolation:** Secure registration and login. Users can only access, create, or modify their own academic data.
* **Deadline Management:** Full CRUD operations for tracking assignments and projects with a focus on backend stability.
* **Exam Planning:** Dedicated schema and logic for managing assessment dates and preparations.
* **RESTful API:** Clean separation of concerns with standardized JSON responses.

## 📂 Project Structure

```text
.
├── backend/           # Spring Boot API (Java 17, Maven)
├── frontend/          # React + Vite application (Work in Progress)
└── README.md          # Project documentation
```

## 🏁 Getting Started

### **Prerequisites**
* JDK 17
* PostgreSQL
* Node.js & npm (for frontend development)

### **Installation & Setup**

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/KANI11112004/Student_Deadline_And_Exam_Planner.git](https://github.com/KANI11112004/Student_Deadline_And_Exam_Planner.git)
   ```

2. **Backend Configuration:**
   * Navigate to the backend directory: `cd backend`
   * Update `src/main/resources/application.properties` with your PostgreSQL database credentials.
   * Run the application:
     ```bash
     ./mvnw spring-boot:run
     ```

3. **Frontend Configuration:**
   * Navigate to the frontend directory: `cd frontend`
   * *Note: Initialize your React project here using Vite:*
     ```bash
     npm create vite@latest .
     ```

---
**Author:** Kanishka  
*Computer Science Engineering Student | Backend Engineering Focus*
```