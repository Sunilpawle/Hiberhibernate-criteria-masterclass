# 🧑‍💼 Employee Management System — Hibernate ORM

A console-based **Employee Management System** built using **Core Java and Hibernate ORM (Criteria API)**, following a clean MVC architecture. This project demonstrates ORM-based database operations without writing raw SQL queries.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java (Core) | Business logic & application flow |
| Hibernate ORM 5.6 | Object-Relational Mapping |
| Criteria API | Type-safe, programmatic queries |
| MySQL | Relational database |
| Maven | Dependency management |
| JPA Annotations | Entity mapping (`@Entity`, `@Id`, `@Table`) |

---

## 📁 Project Structure

```
EmployeeHibernateProject/
│
├── src/main/java/Package/
│   ├── Employee.java             # Entity class with JPA annotations
│   ├── EmployeeDAO.java          # Data Access Layer (Hibernate Criteria API)
│   ├── EmployeeService.java      # Business Logic / Validation Layer
│   ├── EmployeeController.java   # Controller Layer
│   └── Main.java                 # Entry point
│
├── src/main/resources/
│   └── hibernate.cfg.xml         # Hibernate configuration
│
└── pom.xml                       # Maven dependencies
```

---

## ✅ Features

- ➕ Add new employee with input validation
- 📋 View all employees
- 🔍 Search employee by ID
- 👔 Filter employees by role
- 🔎 Search by name pattern (LIKE query)
- 💰 Filter by salary range
- 📈 Sort by salary (Ascending & Descending)
- 🔤 Custom sort by name length
- 📊 Projections — fetch only Name & Role
- 🔢 Aggregations — total count & max salary
- ✏️ Update employee salary
- ❌ Delete employee by ID

---

## 🧠 Key Concepts Demonstrated

- **Hibernate ORM** — entity mapping using `@Entity`, `@Table`, `@Id`, `@GeneratedValue`
- **Criteria API** — programmatic queries using `Restrictions`, `Order`, `Projections`
- **SessionFactory** — single instance for managing Hibernate sessions
- **MVC Architecture** — clean separation of Controller, Service, DAO, Model
- **Input Validation** — business logic checks in Service layer
- **Aggregation** — `rowCount()`, `max()` using Projections
- **Custom Sorting** — Java Stream-based name-length sorting in Service layer
- **Maven** — dependency management for Hibernate + MySQL connector

---

## 🗄️ Database Setup

Database and table are auto-created by Hibernate (`hbm2ddl.auto=update`).

Just make sure MySQL is running and `employee_db` database exists:

```sql
CREATE DATABASE IF NOT EXISTS employee_db;
```

---

## ⚙️ How to Run

### Prerequisites
- Java JDK 8 or above
- MySQL Server running
- Maven installed (or use Eclipse with Maven support)

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/Sunilpawle/EmployeeHibernateProject.git
   ```

2. **Open in Eclipse**
   - File → Import → Existing Maven Project

3. **Configure DB credentials**
   - Open `hibernate.cfg.xml`
   - Set your MySQL `username` and `password`

4. **Run the project**
   - Right-click `Main.java` → Run As → Java Application

---

## 📸 Sample Output

```
====== Welcome to Employee System ======

--- Add Employee ---
 Employee saved: Raj

--- All Employees ---
Employee [id=1, name=Raj, role=Dev, salary=62000.0]
Employee [id=2, name=Nisha, role=HR, salary=45000.0]

--- Sorted by Salary (Low → High) ---
Omkar → ₹38000.0
Nisha → ₹45000.0
Raj   → ₹62000.0

--- Total Employee Count ---
Count: 6

--- Highest Salary ---
Max Salary: ₹80000.0

====== Thanks ======
```

---

## 👨‍💻 Author

**Sunil Pawle**
🔗 [LinkedIn](https://linkedin.com/in/your-profile)
🔗 [GitHub](https://github.com/Sunilpawle)

---

## 📌 Note

> This project was built as a portfolio project to demonstrate Hibernate ORM, Criteria API, and MVC architecture skills for backend Java developer roles.
