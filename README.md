# Student Task Management System

A role-based web application that helps university students organise their academic tasks, with oversight from advisors and administration by admins. Built with Java Servlet/JSP and MySQL, deployed as a WAR on Apache Tomcat 9.

---

## Table of Contents

- [Features](#features)
- [Technology Stack](#technology-stack)
- [Architecture](#architecture)
- [Design Patterns](#design-patterns)
- [Roles & Access Control](#roles--access-control)
- [API Endpoints](#api-endpoints)
- [Database Schema](#database-schema)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Project Structure](#project-structure)
- [License](#license)

---

## Features

### Students
- Register and log in with a university email address
- Create, edit, and delete personal academic tasks
- Set task priority (Low / Medium / High) and due date
- Mark tasks as completed
- Filter tasks by status or priority

### Advisors
- View a summary of all assigned students' tasks
- See per-student pending and completed task counts

### Admins
- Create new advisor accounts
- Assign students to advisors

---

## Technology Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 11 |
| Web Framework | Java Servlet 4.0 / JSP 2.3 / JSTL 1.2 |
| Build Tool | Apache Maven 3 |
| Server | Apache Tomcat 9 |
| Database | MySQL 8.x |
| Password Hashing | jBCrypt 0.4 |
| Frontend | HTML5, CSS3, Vanilla JavaScript |

---

## Architecture

The application follows a classic **layered architecture**:

```
Browser
  └── Servlet (Controller)
        └── Service (Business Logic)
              └── DAO (Data Access)
                    └── MySQL Database
```

- **Servlets** handle HTTP requests, validate session state, and delegate to services.
- **Services** enforce business rules and coordinate DAO calls.
- **DAOs** execute SQL using `PreparedStatement` and map `ResultSet` rows to model objects.
- **Filters** intercept requests before servlets for cross-cutting concerns (authentication and authorisation).

---

## Design Patterns

| Pattern | Where Used |
|---------|-----------|
| **Singleton** | `DBConnection` — one shared JDBC connection manager |
| **Builder** | `Task` model — readable, safe object construction |
| **Factory** | `RedirectStrategyFactory` — selects a redirect strategy by role |
| **Strategy** | `LoginRedirectStrategy` + role implementations — post-login routing |
| **DAO** | `UserDAO`, `TaskDAO`, `AdvisorDAO` — persistence abstraction |
| **Filter Chain** | `AuthFilter`, `AdminFilter`, `AdvisorFilter` — AOP-style guards |

---

## Roles & Access Control

| Role | Accessible Routes |
|------|------------------|
| **STUDENT** | `/dashboard`, `/create-task`, `/edit-task`, `/delete-task`, `/complete-task`, `/filter-task` |
| **ADVISOR** | `/advisor-summary` |
| **ADMIN** | `/admin/create-advisor`, `/admin/assign-advisor` |

Unauthenticated requests to any protected route are redirected to `/login` by `AuthFilter`.

---

## API Endpoints

| Method | URL | Description | Access |
|--------|-----|-------------|--------|
| GET | `/login` | Show login form | Public |
| POST | `/login` | Authenticate user | Public |
| GET | `/register` | Show registration form | Public |
| POST | `/register` | Create student account | Public |
| GET | `/logout` | Invalidate session | Authenticated |
| GET | `/dashboard` | List student tasks | STUDENT |
| GET | `/create-task` | Show create-task form | STUDENT |
| POST | `/create-task` | Persist new task | STUDENT |
| GET | `/edit-task?taskId={id}` | Show edit-task form | STUDENT |
| POST | `/edit-task` | Update task | STUDENT |
| POST | `/delete-task` | Delete task | STUDENT |
| POST | `/complete-task` | Mark task completed | STUDENT |
| GET | `/filter-task` | Filter tasks by status/priority | STUDENT |
| GET | `/advisor-summary` | View assigned students' tasks | ADVISOR |
| GET | `/admin/create-advisor` | Show create-advisor form | ADMIN |
| POST | `/admin/create-advisor` | Provision advisor account | ADMIN |
| GET | `/admin/assign-advisor` | Show assign-advisor form | ADMIN |
| POST | `/admin/assign-advisor` | Assign student to advisor | ADMIN |

---

## Database Schema

### `users`
| Column | Type | Description |
|--------|------|-------------|
| `user_id` | INT PK | Auto-increment primary key |
| `full_name` | VARCHAR(120) | User's display name |
| `university_email` | VARCHAR(180) UNIQUE | Login identifier |
| `password_hash` | VARCHAR(255) | BCrypt hash |
| `role` | ENUM | `STUDENT` \| `ADVISOR` \| `ADMIN` |
| `is_active` | TINYINT | Soft-enable/disable flag |
| `created_at` | DATETIME | Record creation timestamp |
| `updated_at` | DATETIME | Last modification timestamp |

### `tasks`
| Column | Type | Description |
|--------|------|-------------|
| `task_id` | INT PK | Auto-increment primary key |
| `student_id` | INT FK | References `users.user_id` |
| `title` | VARCHAR(200) | Task title |
| `description` | TEXT | Optional details |
| `due_date` | DATETIME | Deadline |
| `priority` | ENUM | `LOW` \| `MEDIUM` \| `HIGH` |
| `status` | ENUM | `PENDING` \| `COMPLETED` |
| `completed_at` | DATETIME | Completion timestamp (nullable) |

### `advisor_students`
| Column | Type | Description |
|--------|------|-------------|
| `advisor_id` | INT FK | References `users.user_id` |
| `student_id` | INT FK | References `users.user_id` |
| `assigned_at` | DATETIME | Assignment timestamp |

---

## Prerequisites

- Java JDK 11+
- Apache Maven 3.6+
- MySQL 8.x
- Apache Tomcat 9.x

---

## Getting Started

### 1. Clone

```bash
git clone https://github.com/tuyisengeaurele/student-task-management-system.git
cd student-task-management-system
```

### 2. Create the database

```bash
mysql -u root -p < src/main/resources/schema.sql
# Optional: load sample data
mysql -u root -p < src/main/resources/sample-data.sql
```

### 3. Configure the connection

Edit `src/main/resources/db.properties`:

```properties
db.url=jdbc:mysql://localhost:3306/student_task_management_system?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
db.username=YOUR_MYSQL_USERNAME
db.password=YOUR_MYSQL_PASSWORD
db.driver=com.mysql.cj.jdbc.Driver
```

### 4. Build

```bash
mvn clean package
```

### 5. Deploy

Copy `target/student-task-management-system.war` to `$TOMCAT_HOME/webapps/`, then start Tomcat:

```bash
$TOMCAT_HOME/bin/startup.sh   # Linux / macOS
$TOMCAT_HOME\bin\startup.bat  # Windows
```

Open your browser at: `http://localhost:8080/student-task-management-system/`

---

## Project Structure

```
student-task-management-system/
├── src/
│   └── main/
│       ├── java/com/studenttask/
│       │   ├── dao/              # UserDAO, TaskDAO, AdvisorDAO + impls
│       │   ├── factory/          # RedirectStrategyFactory
│       │   ├── filter/           # AuthFilter, AdminFilter, AdvisorFilter
│       │   ├── model/            # User, Task, TaskSummary
│       │   ├── service/          # AuthService, TaskService, AdvisorService
│       │   ├── servlet/          # 13 HTTP Servlets + BaseServlet
│       │   ├── strategy/         # LoginRedirectStrategy + 3 implementations
│       │   └── util/             # DBConnection, PasswordUtil, ValidationUtil, ServiceResult
│       ├── resources/
│       │   ├── db.properties
│       │   ├── schema.sql
│       │   └── sample-data.sql
│       └── webapp/
│           ├── css/              # style.css, dashboard.css
│           ├── js/               # validation.js
│           ├── views/            # JSP templates + error pages
│           │   ├── error/        # 404.jsp, 500.jsp
│           │   └── *.jsp
│           ├── index.jsp
│           └── WEB-INF/
│               └── web.xml
├── .gitignore
├── CONTRIBUTING.md
├── LICENSE
├── pom.xml
└── README.md
```

---

## License

This project is licensed under the **MIT License** — see the [LICENSE](LICENSE) file for details.
