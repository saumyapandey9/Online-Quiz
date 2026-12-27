CREATE DATABASE IF NOT EXISTS quizdb;
USE quizdb;

DROP TABLE IF EXISTS questions;
DROP TABLE IF EXISTS results;

CREATE TABLE questions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    question VARCHAR(255) NOT NULL,
    option1 VARCHAR(100) NOT NULL,
    option2 VARCHAR(100) NOT NULL,
    option3 VARCHAR(100) NOT NULL,
    option4 VARCHAR(100) NOT NULL,
    correct_option INT NOT NULL
);

CREATE TABLE results (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_name VARCHAR(50) NOT NULL,
    score INT NOT NULL,
    total INT NOT NULL,
    taken_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO questions (question, option1, option2, option3, option4, correct_option) VALUES
('What is the capital of India?', 'Mumbai', 'New Delhi', 'Kolkata', 'Chennai', 2),
('Which planet is known as the Red Planet?', 'Venus', 'Jupiter', 'Mars', 'Saturn', 3),
('Who wrote the Indian national anthem?', 'Rabindranath Tagore', 'Bankim Chandra Chatterjee', 'Sarojini Naidu', 'Premchand', 1),
('Which is the largest ocean?', 'Indian', 'Atlantic', 'Arctic', 'Pacific', 4),
('How many days are there in a leap year?', '364', '365', '366', '367', 3),
('Which gas do plants absorb from the air?', 'Oxygen', 'Carbon dioxide', 'Nitrogen', 'Hydrogen', 2),
('In which year did India become independent?', '1947', '1950', '1942', '1935', 1),
('What is the national animal of India?', 'Lion', 'Elephant', 'Peacock', 'Tiger', 4),
('Who is known as the Missile Man of India?', 'C. V. Raman', 'A. P. J. Abdul Kalam', 'Homi Bhabha', 'Vikram Sarabhai', 2),
('How many continents are there?', '5', '6', '7', '8', 3);
