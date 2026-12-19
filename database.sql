CREATE DATABASE IF NOT EXISTS StudentProject;

USE StudentProject;

CREATE TABLE IF NOT EXISTS students (
                                        id INT PRIMARY KEY AUTO_INCREMENT,
                                        name VARCHAR(100),
    email VARCHAR(150),
    phone VARCHAR(10)
    );=