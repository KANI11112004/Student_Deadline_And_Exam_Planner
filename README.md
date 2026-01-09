# 📚 Student Deadline & Exam Planner (Console-Based)

A **console-based Java application** to help students manage their **tasks (deadlines)** and **exams** efficiently.  
This project is designed with a **clear separation of concerns** and is planned to evolve into a **full-stack Java application** in later phases.

---

## 🚀 Features

### ✅ Task Management
- Add a new task with:
  - Task name
  - Subject
  - Due date
- View all tasks
- Update existing tasks
- Delete tasks
- Mark tasks as completed
- Automatic ID assignment (system-managed)
- Validation to prevent past due dates

### 📝 Exam Management
- Add exams with:
  - Subject
  - Exam type
  - Exam date
- View all exams
- Update exam details
- Delete exams
- Automatic ID assignment
- Validation to prevent past exam dates

---

## 🏗️ Project Structure
<br>
Student-Planner/<br>
│<br>
├── src/<br>
│ ├── model/<br>
│ │ ├── Task.java # Task entity<br>
│ │ └── Exam.java # Exam entity<br>
│ │<br>
│ ├── service/<br>
│ │ └── PlannerService.java # Business logic & CRUD operations<br>
│ │<br>
│ └── Main.java # Console UI & user interaction<br>
│<br>
├── README.md<br>
└── LICENSE<br>
<br>

---

## 🧠 Design Approach

**Model Layer (`model`)**
- Represents real-world entities (`Task`, `Exam`)
- Uses **encapsulation** (private fields + getters/setters)
- Custom `toString()` for clean display

**Service Layer (`service`)**
- Core logic of the application
- Handles CRUD operations
- Manages auto-increment IDs
- Contains validation rules (e.g., date validation)
- Uses `List` interface with `ArrayList` implementation

**Main Layer**
- Handles user input/output
- Displays menus
- Delegates logic to `PlannerService`
- Keeps UI separate from business logic

---

## 🛠️ Technologies Used

- **Java (Core Java)**
- `java.util` (List, ArrayList, Scanner)
- `java.time.LocalDate`
- Object-Oriented Programming concepts:
  - Encapsulation
  - Abstraction
  - Separation of concerns

---

## ⚠️ Limitations (Current Phase)

- Data is stored **in-memory only**
- All tasks and exams are lost when the program exits
- No database or file persistence (planned in next phase)

---

## 🔮 Future Roadmap

**Phase 2**
- Convert business logic into a **Spring Boot backend**
- REST APIs for task and exam management

**Phase 3**
- Add database support (MySQL/PostgreSQL)
- Implement persistence with JPA/Hibernate

**Phase 4**
- Build a frontend (React / Angular)
- Convert into a **full-stack student planner application**

---

## 🎯 Learning Outcome

This project was built with a strong focus on:
- Writing understandable and explainable code
- Avoiding copy-paste without comprehension
- Preparing for technical interviews with full clarity of design decisions

---

## 👩‍💻 Author

**Kanishka Joshi**  
B.Tech Student | Aspiring Java Developer
