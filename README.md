# 🎓 Student Management System

A **Core Java console application** with a **MySQL** backend, built via **JDBC**
using a clean **MVC (Model-View-Controller)** architecture. This project
demonstrates the Java + SQL + JDBC stack end-to-end, along with OOP best
practices, parameterised queries, and production-quality exception handling.

![Java](https://img.shields.io/badge/Java-17-orange)
![MySQL](https://img.shields.io/badge/MySQL-8.x-blue)
![Maven](https://img.shields.io/badge/Build-Maven-red)
![Architecture](https://img.shields.io/badge/Architecture-MVC-green)

---

## 📌 Features

- Full **CRUD** operations — Create, Read, Update, Delete student records
- Search students by **ID** or by **course**
- **MVC architecture** with clean separation of layers:
  - `model` — `Student`, `Person` (data entities)
  - `dao` — JDBC data access layer (`StudentDAO` interface + implementation)
  - `controller` — business logic & validation (`StudentController`)
  - `view` — console-based UI (`ConsoleView`)
- **OOP principles** applied throughout:
  - **Encapsulation** — private fields with getters/setters
  - **Inheritance** — `Student extends Person`
  - **Abstraction** — `Person` abstract class, `StudentDAO` interface
  - **Polymorphism** — overridden `toString()` / `getRole()`
- **Parameterised `PreparedStatement`s** everywhere — no string-concatenated SQL, no SQL injection risk
- **Custom checked exception** (`StudentNotFoundException`) for clear, explicit error handling
- **Input validation** for names, emails, age, and marks before anything touches the database
- **Unit tests** (JUnit 5) for the validation layer
- Credentials kept out of version control via `db.properties` (gitignored)

---

## 🏗️ Architecture

```
                 ┌───────────────┐
   User Input →  │  ConsoleView  │  (View)
                 └───────┬───────┘
                         │ calls
                         ▼
                 ┌───────────────────┐
                 │ StudentController │  (Controller — validation + business logic)
                 └───────┬───────────┘
                         │ calls
                         ▼
                 ┌───────────────────┐
                 │   StudentDAO      │  (Abstraction / interface)
                 │  StudentDAOImpl   │  (JDBC implementation)
                 └───────┬───────────┘
                         │ PreparedStatement
                         ▼
                 ┌───────────────────┐
                 │   MySQL Database  │
                 └───────────────────┘

Model:  Student (extends Person)
```

---

## 🗂️ Project Structure

```
StudentManagementSystem/
├── pom.xml
├── README.md
├── .gitignore
├── sql/
│   └── schema.sql
└── src/
    ├── main/
    │   ├── java/com/sms/
    │   │   ├── Main.java
    │   │   ├── model/
    │   │   │   ├── Person.java
    │   │   │   └── Student.java
    │   │   ├── dao/
    │   │   │   ├── StudentDAO.java
    │   │   │   └── StudentDAOImpl.java
    │   │   ├── controller/
    │   │   │   └── StudentController.java
    │   │   ├── view/
    │   │   │   └── ConsoleView.java
    │   │   ├── util/
    │   │   │   ├── DBUtil.java
    │   │   │   └── ValidationUtil.java
    │   │   └── exception/
    │   │       └── StudentNotFoundException.java
    │   └── resources/
    │       └── db.properties.example
    └── test/
        └── java/com/sms/util/
            └── ValidationUtilTest.java
```

---

## ⚙️ Prerequisites

- **JDK 17+**
- **Maven 3.8+**
- **MySQL 8.x** (running locally or accessible remotely)

---

## 🚀 Setup & Run

### 1. Clone the repository
```bash
git clone https://github.com/<your-username>/student-management-system.git
cd student-management-system
```

### 2. Create the database
```bash
mysql -u root -p < sql/schema.sql
```
This creates the `student_management_db` database, the `students` table,
and inserts a few sample rows for quick testing.

### 3. Configure your database credentials
```bash
cp src/main/resources/db.properties.example src/main/resources/db.properties
```
Then edit `db.properties` with your own MySQL username/password:
```properties
db.url=jdbc:mysql://localhost:3306/student_management_db?useSSL=false&serverTimezone=UTC
db.username=root
db.password=your_password_here
```
> `db.properties` is listed in `.gitignore` so your real credentials are
> never committed or pushed to GitHub.

### 4. Build the project
```bash
mvn clean package
```

### 5. Run the application
```bash
java -jar target/student-management-system.jar
```

### 6. Run unit tests
```bash
mvn test
```

---

## 🖥️ Sample Console Output

```
=========================================
   STUDENT MANAGEMENT SYSTEM (Core Java)
=========================================

----------------- MENU -----------------
1. Add Student
2. View All Students
3. Search Student by ID
4. Search Students by Course
5. Update Student
6. Delete Student
0. Exit
Enter your choice: 2

ID   Name               Email                     Age  Course          Marks
---------------------------------------------------------------------
1    Aarav Sharma       aarav.sharma@example.com  20   Computer Science 88.50
2    Priya Nair         priya.nair@example.com    21   Information Tech 92.75
```

---

## 🛠️ Tech Stack

| Layer            | Technology                     |
|-------------------|--------------------------------|
| Language          | Core Java (JDK 17)              |
| Database          | MySQL 8.x                       |
| DB Connectivity   | JDBC (`mysql-connector-j`)      |
| Build Tool        | Maven                           |
| Testing           | JUnit 5                         |
| Architecture      | MVC                             |

---

## 📖 SDLC Approach

This project was built following standard SDLC phases:

1. **Requirements** — define CRUD operations needed for student records
2. **Design** — MVC layering, ER schema (`sql/schema.sql`), interface-based DAO
3. **Development** — incremental implementation layer by layer (Model → DAO → Controller → View)
4. **Testing** — unit tests for validation logic (`ValidationUtilTest`), manual CRUD testing against MySQL
5. **Documentation** — this README, in-code Javadoc comments throughout

---

## 🔮 Possible Enhancements

- Add pagination for large student lists
- Add a GUI (JavaFX/Swing) or REST API (Spring Boot) on top of the same DAO/Controller layers
- Add role-based authentication for admin vs. viewer access
- Extend `Person` with additional subclasses (e.g. `Faculty`) to further demonstrate polymorphism

---

## 📄 License

This project is open source and available for personal/educational use.
