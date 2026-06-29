CREATE DATABASE employee_db;
USE employee_db;
CREATE TABLE employees(
emp_id INT PRIMARY KEY AUTO_INCREMENT,
name VARCHAR(100),
department VARCHAR(100),
designation VARCHAR(100),
salary DECIMAL(10,2),
email VARCHAR(100),
phone VARCHAR(15)
);