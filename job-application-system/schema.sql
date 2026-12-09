CREATE DATABASE IF NOT EXISTS jobapp_db;
USE jobapp_db;
CREATE TABLE IF NOT EXISTS job_applications (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  candidate_name VARCHAR(100) NOT NULL,
  email VARCHAR(150) NOT NULL,
  phone VARCHAR(20),
  position VARCHAR(100) NOT NULL,
  experience_years INT,
  resume_link VARCHAR(300),
  status VARCHAR(20) NOT NULL DEFAULT 'APPLIED',
  notes VARCHAR(1000),
  applied_date DATE
);
INSERT INTO job_applications (candidate_name,email,phone,position,experience_years,status,applied_date) VALUES
('Ananya Rao','ananya@example.com','9876543210','Java Developer',3,'INTERVIEW',CURDATE()),
('Rahul Mehta','rahul@example.com','9123456780','Frontend Developer',2,'APPLIED',CURDATE()),
('Sneha Iyer','sneha@example.com','9988776655','QA Engineer',4,'SHORTLISTED',CURDATE());
