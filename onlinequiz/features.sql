-- Run this ONCE
USE quizdb;

ALTER TABLE questions ADD topic VARCHAR(50) NOT NULL DEFAULT 'General Knowledge';
ALTER TABLE results ADD topic VARCHAR(50) NOT NULL DEFAULT 'General Knowledge';

INSERT INTO questions (question, option1, option2, option3, option4, topic, correct_option) VALUES
('Which keyword is used to inherit a class?', 'implements', 'extends', 'inherits', 'super', 'Java', 2),
('Which method is the entry point of a Java program?', 'start()', 'init()', 'main()', 'run()', 'Java', 3),
('Which of these is not a primitive type?', 'int', 'float', 'String', 'char', 'Java', 3),
('Which keyword creates an object?', 'new', 'this', 'class', 'object', 'Java', 1),
('What is the size of an int in Java?', '8 bits', '16 bits', '32 bits', '64 bits', 'Java', 3),
('Which package is imported automatically?', 'java.util', 'java.lang', 'java.io', 'java.sql', 'Java', 2),
('Which keyword stops a method being overridden?', 'static', 'const', 'final', 'private', 'Java', 3),
('Which collection does not allow duplicates?', 'List', 'Set', 'ArrayList', 'LinkedList', 'Java', 2),
('Which block runs after try and catch?', 'finally', 'final', 'finalize', 'throw', 'Java', 1),
('What does JVM stand for?', 'Java Variable Method', 'Java Virtual Machine', 'Java Verified Module', 'Java Visual Manager', 'Java', 2),
('What does SQL stand for?', 'Structured Query Language', 'Simple Query Logic', 'System Question Language', 'Sequential Query List', 'DBMS', 1),
('Which key uniquely identifies a row?', 'Foreign key', 'Primary key', 'Duplicate key', 'Sort key', 'DBMS', 2),
('Which command reads data?', 'INSERT', 'UPDATE', 'SELECT', 'DELETE', 'DBMS', 3),
('Which command removes a table completely?', 'DELETE', 'DROP', 'TRUNCATE', 'REMOVE', 'DBMS', 2),
('Which clause filters rows?', 'WHERE', 'ORDER BY', 'FROM', 'AS', 'DBMS', 1),
('A foreign key refers to a key in', 'another table or the same table', 'only an index', 'a view only', 'a trigger', 'DBMS', 1),
('Which function counts rows?', 'SUM', 'TOTAL', 'COUNT', 'NUMBER', 'DBMS', 3),
('Which normal form removes partial dependency?', '1NF', '2NF', '3NF', 'BCNF', 'DBMS', 2),
('Which clause groups rows?', 'GROUP BY', 'ORDER BY', 'SORT BY', 'HAVING ONLY', 'DBMS', 1),
('In ACID, what does A stand for?', 'Accuracy', 'Atomicity', 'Availability', 'Access', 'DBMS', 2);
