# Student Management System
### PES University - UE23CS352B: Object Oriented Analysis and Design

---

## Project Structure

```
student-management/
├── pom.xml                                          ← Maven dependencies
└── src/main/
    ├── java/com/example/demo/
    │   ├── DemoApplication.java                     ← Main entry point
    │   ├── model/
    │   │   └── Student.java                         ← STEP 3: Entity/Model
    │   ├── repository/
    │   │   └── StudentRepository.java               ← STEP 4: Repository
    │   ├── service/
    │   │   └── StudentService.java                  ← STEP 5: Service Layer
    │   └── controller/
    │       └── StudentController.java               ← STEP 6: Controller
    └── resources/
        ├── application.properties                   ← STEP 2: DB Config
        └── templates/
            └── index.html                           ← STEP 7: Thymeleaf View
```

---

## How to Run

### Option A: Using H2 (No MySQL needed - works out of the box!)
1. Open the project in **IntelliJ IDEA** or **Eclipse**
2. Run `DemoApplication.java`
3. Open browser → `http://localhost:8080`
4. (Optional) View H2 database → `http://localhost:8080/mvc_lab`
   - JDBC URL: `jdbc:h2:mem:studentdb`
   - Username: `sa`, Password: *(leave blank)*

### Option B: Using MySQL
1. Create the database:
   ```sql
   CREATE DATABASE mvc_lab;
   ```
2. In `application.properties`:
   - **Comment out** the H2 lines
   - **Uncomment** the MySQL lines
   - Set your MySQL username & password
3. Run `DemoApplication.java`
4. Open browser → `http://localhost:8080`

---

## Features
- ✅ Add new students (Name, Email, Course)
- ✅ View all students in a table
- ✅ Delete students
- ✅ Duplicate email prevention
- ✅ Form validation (required fields, valid email)
- ✅ REST API endpoints (`GET /api/students`, `POST /api/students`)
- ✅ MVC Architecture properly followed

---

## MVC Architecture Summary
| Layer | File | Responsibility |
|-------|------|----------------|
| **Model** | `Student.java` | Data + DB mapping |
| **Repository** | `StudentRepository.java` | Database access (auto by JPA) |
| **Service** | `StudentService.java` | Business logic |
| **Controller** | `StudentController.java` | Handle HTTP requests |
| **View** | `index.html` | UI (Thymeleaf templates) |
