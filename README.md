# 🎓 Student Deadline & Exam Planner (Backend)
![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-green?style=for-the-badge&logo=springboot)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Data_Persistence-blue?style=for-the-badge&logo=postgresql)
![Spring Security](https://img.shields.io/badge/Spring_Security-BCrypt-red?style=for-the-badge&logo=springsecurity)
![Swagger](https://img.shields.io/badge/Swagger-API_Docs-brightgreen?style=for-the-badge&logo=swagger)

> **Strategic Academic Management.** A specialized backend engine designed to model the complex relationship between academic milestones and daily preparation tasks.

---

## 🌟 Technical Highlights
* **🛡️ Security First:** Integrated **Spring Security** with **BCrypt password hashing**. No plain-text passwords ever touch the database, ensuring industry-standard user privacy and security.
* **🔗 Contextual Task Logic:** Implements a relational workflow where tasks can be standalone or strictly linked to specific exams, ensuring preparation is never "out of context."
* **🍃 Optimized Fetching:** Strategic use of `FetchType.LAZY` and the **DTO Pattern** to prevent N+1 query problems and infinite JSON recursion during API calls.
* **💾 Enterprise-Grade Storage:** Powered by **PostgreSQL**, utilizing robust relational features and ensuring data integrity through `Cascade.ALL` lifecycle management.

---

## 🏗️ Architecture & Design
This project follows a clean **N-Tier Architecture**, strictly decoupling the database layer from the client-facing REST API.

### 🗃️ Entity Relationship Deep Dive
- **User Hub:** The root entity for all data, serving as the parent for both Exams and Tasks.
- **Relational Integrity:** A specialized One-to-Many relationship between Exams and Tasks, allowing for an "Exam-Linked" preparation workflow.
- **Atomic Operations:** The Service layer is designed to ensure that multi-table updates (like deleting an exam and its linked tasks) are completed as a single transactional unit.

---

## 🛠️ Tech Stack
- **Language:** Java 17
- **Framework:** Spring Boot 3 + Spring Security
- **Persistence:** Spring Data JPA + Hibernate
- **Database:** PostgreSQL
- **Documentation:** Swagger UI / OpenAPI 3

---

## 🗺️ Roadmap (Future Enhancements) 🚀
- [ ] **Priority Engine:** An algorithm to automatically flag tasks as "High Priority" based on the proximity of their linked exam date.
- [ ] **Progress Analytics:** API endpoints to calculate the percentage of preparation completed per exam.
- [ ] **Email Automation:** Integration with JavaMailSender for automated 24-hour deadline reminders.

---

## 🚦 Getting Started
1. **Clone the Repo:** `git clone https://github.com/KANI11112004/Student_Deadline_And_Exam_Planner .git`
2. **Configure Database:** Update `src/main/resources/application.properties` with your PostgreSQL connection string and credentials.
3. **Build & Run:** ```bash
   mvn spring-boot:run
4. **Interactive Docs:** Explore the API endpoints at: http://localhost:8080/swagger-ui/index.html   