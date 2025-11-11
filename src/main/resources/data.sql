-- Inserting students
INSERT INTO students (name, email, password, enrollment_date) VALUES
('Alice Smith', 'alice.smith@example.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', '2023-09-01'),
('Bob Johnson', 'bob.johnson@example.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', '2023-09-01');

-- Inserting courses
INSERT INTO courses (course_code, title, description) VALUES
('CS101', 'Introduction to Computer Science', 'Basics of computer science'),
('MATH101', 'Calculus I', 'Introduction to calculus');

-- Inserting enrollments
INSERT INTO enrollments (student_id, course_id, enrollment_date, grade) VALUES
(1, 1, '2023-09-02', 'A'),
(2, 2, '2023-09-02', 'B');


