CREATE DATABASE payroll_system;

USE payroll_system;

CREATE TABLE employees(
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    designation VARCHAR(100),
    basic_salary DOUBLE,
    allowance DOUBLE,
    deduction DOUBLE
);

CREATE TABLE attendance(
    id INT PRIMARY KEY AUTO_INCREMENT,
    emp_id INT,
    days_present INT,
    month VARCHAR(20),
    FOREIGN KEY(emp_id) REFERENCES employees(id)
);

CREATE TABLE payroll(
    id INT PRIMARY KEY AUTO_INCREMENT,
    emp_id INT,
    month VARCHAR(20),
    net_salary DOUBLE,
    FOREIGN KEY(emp_id) REFERENCES employees(id)
);