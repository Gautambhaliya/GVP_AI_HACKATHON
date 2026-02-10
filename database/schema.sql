-- Student Management System Database Schema

CREATE DATABASE IF NOT EXISTS attendance_db;
USE attendance_db;

-- Users table
CREATE TABLE IF NOT EXISTS users (
  user_id INT AUTO_INCREMENT PRIMARY KEY,
  email VARCHAR(100) UNIQUE NOT NULL,
  password VARCHAR(255) NOT NULL,
  name VARCHAR(100) NOT NULL,
  role ENUM('admin', 'teacher', 'student') NOT NULL,
  status VARCHAR(20) DEFAULT 'active',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Batches table
CREATE TABLE IF NOT EXISTS batches (
  batch_id INT AUTO_INCREMENT PRIMARY KEY,
  batch_name VARCHAR(100) NOT NULL,
  semester INT NOT NULL,
  created_by INT,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (created_by) REFERENCES users(user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Students table
CREATE TABLE IF NOT EXISTS students (
  student_id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT UNIQUE,
  roll_no VARCHAR(50) UNIQUE NOT NULL,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(100),
  batch_id INT NOT NULL,
  phone VARCHAR(20),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(user_id),
  FOREIGN KEY (batch_id) REFERENCES batches(batch_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Courses table
CREATE TABLE IF NOT EXISTS courses (
  course_id INT AUTO_INCREMENT PRIMARY KEY,
  course_code VARCHAR(50) UNIQUE NOT NULL,
  course_name VARCHAR(100) NOT NULL,
  semester INT NOT NULL,
  max_marks INT DEFAULT 100,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Attendance table
CREATE TABLE IF NOT EXISTS attendance (
  attendance_id INT AUTO_INCREMENT PRIMARY KEY,
  student_id INT NOT NULL,
  course_id INT NOT NULL,
  attendance_date DATE NOT NULL,
  status ENUM('present', 'absent', 'leave') DEFAULT 'absent',
  marked_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (student_id) REFERENCES students(student_id),
  FOREIGN KEY (course_id) REFERENCES courses(course_id),
  UNIQUE KEY unique_attendance (student_id, course_id, attendance_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Marks table
CREATE TABLE IF NOT EXISTS marks (
  marks_id INT AUTO_INCREMENT PRIMARY KEY,
  student_id INT NOT NULL,
  course_id INT NOT NULL,
  marks_obtained DECIMAL(5,2),
  exam_type VARCHAR(50),
  created_by INT,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (student_id) REFERENCES students(student_id),
  FOREIGN KEY (course_id) REFERENCES courses(course_id),
  FOREIGN KEY (created_by) REFERENCES users(user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Performance Summary table
CREATE TABLE IF NOT EXISTS performance_summary (
  summary_id INT AUTO_INCREMENT PRIMARY KEY,
  student_id INT UNIQUE NOT NULL,
  gpa DECIMAL(4,2),
  attendance_percentage DECIMAL(5,2),
  academic_status VARCHAR(50),
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (student_id) REFERENCES students(student_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Insert sample admin user
INSERT INTO users (email, password, name, role, status) VALUES 
('admin@studentmgmt.com', 'admin123', 'Admin User', 'admin', 'active');

-- Create indexes for better query performance
CREATE INDEX idx_users_role ON users(role);
CREATE INDEX idx_students_batch ON students(batch_id);
CREATE INDEX idx_attendance_student ON attendance(student_id);
CREATE INDEX idx_attendance_course ON attendance(course_id);
CREATE INDEX idx_marks_student ON marks(student_id);
CREATE INDEX idx_marks_course ON marks(course_id);


INSERT INTO batches (batch_name, semester, created_by)
VALUES ('BCA-SEM-3-A', 3, 1);


INSERT INTO users (email, password, name, role, status) VALUES
('rahul@student.com', '123', 'Rahul Patel', 'student', 'active'),
('amit@student.com', '123', 'Amit Shah', 'student', 'active'),
('rohit@student.com', '123', 'Rohit Mehta', 'student', 'active'),
('sachin@student.com', '123', 'Sachin Verma', 'student', 'active'),
('kevin@student.com', '123', 'Kevin Desai', 'student', 'active'),
('neha@student.com', '123', 'Neha Joshi', 'student', 'active'),
('pooja@student.com', '123', 'Pooja Trivedi', 'student', 'active'),
('ankit@student.com', '123', 'Ankit Rathod', 'student', 'active'),
('jay@student.com', '123', 'Jay Pandya', 'student', 'active'),
('milan@student.com', '123', 'Milan Chauhan', 'student', 'active');

INSERT INTO students
(user_id, roll_no, name, email, batch_id, phone)
VALUES
(2, 'R001', 'Rahul Patel', 'rahul@student.com', 1, '9990000001'),
(3, 'R002', 'Amit Shah', 'amit@student.com', 1, '9990000002'),
(4, 'R003', 'Rohit Mehta', 'rohit@student.com', 1, '9990000003'),
(5, 'R004', 'Sachin Verma', 'sachin@student.com', 1, '9990000004'),
(6, 'R005', 'Kevin Desai', 'kevin@student.com', 1, '9990000005'),
(7, 'R006', 'Neha Joshi', 'neha@student.com', 1, '9990000006'),
(8, 'R007', 'Pooja Trivedi', 'pooja@student.com', 1, '9990000007'),
(9, 'R008', 'Ankit Rathod', 'ankit@student.com', 1, '9990000008'),
(10,'R009', 'Jay Pandya', 'jay@student.com', 1, '9990000009'),
(11,'R010', 'Milan Chauhan', 'milan@student.com', 1, '9990000010');


INSERT INTO users (email, password, name, role, status) VALUES
('teacher1@college.com', '123', 'Ramesh Patel', 'teacher', 'active'),
('teacher2@college.com', '123', 'Suresh Shah', 'teacher', 'active'),
('teacher3@college.com', '123', 'Mahesh Mehta', 'teacher', 'active');
