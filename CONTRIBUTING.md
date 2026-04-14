# Contributing to Student Task Management System

Thank you for your interest in contributing! Follow the guidelines below to get your development environment running.

## Prerequisites

| Tool | Version |
|------|---------|
| Java JDK | 11+ |
| Maven | 3.6+ |
| MySQL | 8.x |
| Apache Tomcat | 9.x |
| Git | 2.x |

## Local Setup

### 1. Clone the repository
```bash
git clone https://github.com/tuyisengeaurele/student-task-management-system.git
cd student-task-management-system
```

### 2. Create the database
```bash
mysql -u root -p < src/main/resources/schema.sql
mysql -u root -p < src/main/resources/sample-data.sql   # optional seed data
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
Copy `target/student-task-management-system.war` to your Tomcat `webapps/` directory, then start Tomcat.

## Project Structure

```
src/
└── main/
    ├── java/com/studenttask/
    │   ├── dao/          # Data access interfaces & implementations
    │   ├── factory/      # RedirectStrategyFactory
    │   ├── filter/       # Servlet filters (auth, role-based access)
    │   ├── model/        # Domain models (User, Task, TaskSummary)
    │   ├── service/      # Business logic layer
    │   ├── servlet/      # HTTP request handlers
    │   ├── strategy/     # Post-login redirect strategies
    │   └── util/         # DBConnection, PasswordUtil, ValidationUtil
    ├── resources/
    │   ├── db.properties
    │   ├── schema.sql
    │   └── sample-data.sql
    └── webapp/
        ├── css/          # Stylesheets
        ├── js/           # Client-side scripts
        ├── views/        # JSP templates
        └── WEB-INF/
            └── web.xml
```

## Coding Standards

- Follow standard Java naming conventions
- Use `PreparedStatement` for all SQL — never string-concatenated queries
- Return `ServiceResult<T>` from every service method
- Validate all user input inside the service layer before touching the DAO
- Extend `BaseServlet` for all new servlets

## Branch Naming

| Type | Pattern | Example |
|------|---------|---------|
| Feature | `feat/<short-description>` | `feat/task-export` |
| Bug fix | `fix/<short-description>` | `fix/login-redirect` |
| Docs | `docs/<short-description>` | `docs/api-endpoints` |
| Refactor | `refactor/<short-description>` | `refactor/dao-cleanup` |

## Commit Messages

Follow the [Conventional Commits](https://www.conventionalcommits.org/) specification:

```
<type>: <short summary>

[optional body]
```

Types: `feat`, `fix`, `docs`, `chore`, `refactor`, `style`, `test`

## License

By contributing, you agree your contributions will be licensed under the [MIT License](LICENSE).
