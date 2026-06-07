-- ============================================
--  Student Info Transfer System - Database
--  Course : SE-409 Advanced Enterprise Java
--  Student: Fahim Reza | ID: 1032
-- ============================================

-- Step 1: Create and use the database
CREATE DATABASE IF NOT EXISTS student_info_db;
USE student_info_db;

-- ============================================
-- Step 2: Create Tables
-- ============================================

-- Students table (stores ID and Name)
CREATE TABLE IF NOT EXISTS students (
    student_id   INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    created_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Marks table (stores each subject mark per student)
CREATE TABLE IF NOT EXISTS marks (
    mark_id    INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    subject_no INT NOT NULL,
    mark_value INT NOT NULL CHECK (mark_value BETWEEN 0 AND 100),
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE
);

-- Summary view (shows student + average marks together)
CREATE OR REPLACE VIEW student_summary AS
    SELECT
        s.student_id,
        s.student_name,
        COUNT(m.mark_id)        AS total_subjects,
        SUM(m.mark_value)       AS total_marks,
        ROUND(AVG(m.mark_value), 2) AS average_marks,
        s.created_at
    FROM students s
    LEFT JOIN marks m ON s.student_id = m.student_id
    GROUP BY s.student_id, s.student_name, s.created_at;

-- ============================================
-- Step 3: Sample Data (Fahim Reza - ID: 1032)
-- ============================================

INSERT INTO students (student_id, student_name) VALUES
    (1032, 'Fahim Reza'),
    (1033, 'Rahim Uddin'),
    (1034, 'Nusrat Jahan');

INSERT INTO marks (student_id, subject_no, mark_value) VALUES
    -- Fahim Reza
    (1032, 1, 88),
    (1032, 2, 92),
    (1032, 3, 79),
    -- Rahim Uddin
    (1033, 1, 75),
    (1033, 2, 68),
    (1033, 3, 82),
    -- Nusrat Jahan
    (1034, 1, 95),
    (1034, 2, 91),
    (1034, 3, 87);

-- ============================================
-- Step 4: Useful Queries
-- ============================================

-- View all students
SELECT * FROM students;

-- View all marks
SELECT * FROM marks;

-- View full summary (via the VIEW)
SELECT * FROM student_summary;

-- View marks of a specific student (e.g., ID 1032)
SELECT s.student_name, m.subject_no, m.mark_value
FROM students s
JOIN marks m ON s.student_id = m.student_id
WHERE s.student_id = 1032;

-- ============================================
-- Step 5: Stored Procedure — Insert Student
-- ============================================

DELIMITER $$

CREATE PROCEDURE InsertStudent(
    IN p_id   INT,
    IN p_name VARCHAR(100)
)
BEGIN
    INSERT INTO students (student_id, student_name)
    VALUES (p_id, p_name);
END$$

-- Stored Procedure — Insert a Mark
CREATE PROCEDURE InsertMark(
    IN p_student_id INT,
    IN p_subject_no INT,
    IN p_mark       INT
)
BEGIN
    INSERT INTO marks (student_id, subject_no, mark_value)
    VALUES (p_student_id, p_subject_no, p_mark);
END$$

DELIMITER ;

-- ============================================
-- Step 6: Call the procedures (example)
-- ============================================

-- CALL InsertStudent(1035, 'New Student');
-- CALL InsertMark(1035, 1, 85);
-- CALL InsertMark(1035, 2, 90);
