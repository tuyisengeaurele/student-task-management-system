-- =============================================================
--  Student Task Management System — Database Schema
--  MySQL 8.x
-- =============================================================

CREATE DATABASE IF NOT EXISTS student_task_management_system
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE student_task_management_system;

-- -------------------------------------------------------------
--  users
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS users (
    user_id        INT            NOT NULL AUTO_INCREMENT,
    full_name      VARCHAR(120)   NOT NULL,
    university_email VARCHAR(180) NOT NULL,
    password_hash  VARCHAR(255)   NOT NULL,
    role           ENUM('STUDENT','ADVISOR','ADMIN') NOT NULL DEFAULT 'STUDENT',
    is_active      TINYINT(1)     NOT NULL DEFAULT 1,
    created_at     DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at     DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP
                                  ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (user_id),
    UNIQUE KEY uq_university_email (university_email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- -------------------------------------------------------------
--  tasks
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS tasks (
    task_id      INT            NOT NULL AUTO_INCREMENT,
    student_id   INT            NOT NULL,
    title        VARCHAR(200)   NOT NULL,
    description  TEXT,
    due_date     DATETIME,
    priority     ENUM('LOW','MEDIUM','HIGH') NOT NULL DEFAULT 'MEDIUM',
    status       ENUM('PENDING','COMPLETED')  NOT NULL DEFAULT 'PENDING',
    completed_at DATETIME,
    created_at   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
                          ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (task_id),
    CONSTRAINT fk_tasks_student
        FOREIGN KEY (student_id) REFERENCES users(user_id)
        ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- -------------------------------------------------------------
--  advisor_students  (many-to-many: one advisor → many students)
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS advisor_students (
    advisor_id  INT NOT NULL,
    student_id  INT NOT NULL,
    assigned_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (advisor_id, student_id),
    CONSTRAINT fk_as_advisor
        FOREIGN KEY (advisor_id) REFERENCES users(user_id)
        ON DELETE CASCADE,
    CONSTRAINT fk_as_student
        FOREIGN KEY (student_id) REFERENCES users(user_id)
        ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
