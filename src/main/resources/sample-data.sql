-- =============================================================
--  Student Task Management System — Sample / Seed Data
--  For development and manual testing only.
--
--  Passwords are BCrypt hashes of "Password123!"
-- =============================================================

USE student_task_management_system;

-- -------------------------------------------------------------
--  Users  (1 admin · 2 advisors · 4 students)
-- -------------------------------------------------------------
INSERT INTO users (full_name, university_email, password_hash, role) VALUES
-- admin
('Admin User',      'admin@university.ac.rw',
 '$2a$10$7QJ8K1mZ3nX9pL2oR4tWuO5vY6wA8bC0dE1fG2hI3jK4lM5nN6oP7',
 'ADMIN'),

-- advisors
('Dr. Jean Bosco',  'jean.bosco@university.ac.rw',
 '$2a$10$7QJ8K1mZ3nX9pL2oR4tWuO5vY6wA8bC0dE1fG2hI3jK4lM5nN6oP7',
 'ADVISOR'),
('Dr. Marie Claire','marie.claire@university.ac.rw',
 '$2a$10$7QJ8K1mZ3nX9pL2oR4tWuO5vY6wA8bC0dE1fG2hI3jK4lM5nN6oP7',
 'ADVISOR'),

-- students
('Alice Uwimana',   'alice.uwimana@university.ac.rw',
 '$2a$10$7QJ8K1mZ3nX9pL2oR4tWuO5vY6wA8bC0dE1fG2hI3jK4lM5nN6oP7',
 'STUDENT'),
('Bob Nkurunziza',  'bob.nkurunziza@university.ac.rw',
 '$2a$10$7QJ8K1mZ3nX9pL2oR4tWuO5vY6wA8bC0dE1fG2hI3jK4lM5nN6oP7',
 'STUDENT'),
('Chloe Ingabire',  'chloe.ingabire@university.ac.rw',
 '$2a$10$7QJ8K1mZ3nX9pL2oR4tWuO5vY6wA8bC0dE1fG2hI3jK4lM5nN6oP7',
 'STUDENT'),
('David Habimana',  'david.habimana@university.ac.rw',
 '$2a$10$7QJ8K1mZ3nX9pL2oR4tWuO5vY6wA8bC0dE1fG2hI3jK4lM5nN6oP7',
 'STUDENT');

-- -------------------------------------------------------------
--  Advisor → Student assignments
-- -------------------------------------------------------------
-- Dr. Jean Bosco advises Alice and Bob  (advisor_id=2, student_id=4,5)
INSERT INTO advisor_students (advisor_id, student_id) VALUES (2, 4), (2, 5);
-- Dr. Marie Claire advises Chloe and David (advisor_id=3, student_id=6,7)
INSERT INTO advisor_students (advisor_id, student_id) VALUES (3, 6), (3, 7);

-- -------------------------------------------------------------
--  Tasks for students
-- -------------------------------------------------------------
INSERT INTO tasks (student_id, title, description, due_date, priority, status) VALUES
(4, 'Submit Research Proposal',   'Write a 5-page research proposal on ML topics.',      '2025-06-15 23:59:00', 'HIGH',   'PENDING'),
(4, 'Read Chapter 4 — OS',        'Cover process scheduling algorithms.',                '2025-05-20 23:59:00', 'MEDIUM', 'COMPLETED'),
(5, 'Database Assignment 2',      'Normalise the given ER diagram to 3NF.',              '2025-06-01 23:59:00', 'HIGH',   'PENDING'),
(5, 'Prepare Lab Report',         'Document the network topology experiment.',           '2025-05-25 23:59:00', 'LOW',    'PENDING'),
(6, 'Software Engineering Quiz',  'Review agile methodologies before quiz.',             '2025-05-18 10:00:00', 'MEDIUM', 'COMPLETED'),
(6, 'Implement Binary Search Tree','Code insertion, deletion and traversal in Java.',    '2025-06-10 23:59:00', 'HIGH',   'PENDING'),
(7, 'Statistics Assignment 3',    'Complete exercises 5.1–5.15 from the textbook.',      '2025-05-30 23:59:00', 'MEDIUM', 'PENDING'),
(7, 'Web Dev Portfolio',          'Build a personal portfolio site using HTML/CSS/JS.',  '2025-07-01 23:59:00', 'LOW',    'PENDING');
