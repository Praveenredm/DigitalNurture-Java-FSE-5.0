create database cognizant;
use cognizant;
CREATE TABLE Users (
                       user_id INT PRIMARY KEY AUTO_INCREMENT,
                       full_name VARCHAR(100) NOT NULL,
                       email VARCHAR(100) UNIQUE NOT NULL,
                       city VARCHAR(100) NOT NULL,
                       registration_date DATE NOT NULL
);
INSERT INTO Users (full_name, email, city, registration_date) VALUES
     ('Praveen Kumar', 'praveen@gmail.com', 'Bangalore', '2024-01-15'),
     ('Amit Sharma', 'amit@gmail.com', 'Delhi', '2024-02-10'),
     ('Sneha Reddy', 'sneha@gmail.com', 'Hyderabad', '2024-03-05'),
     ('Rahul Verma', 'rahul@gmail.com', 'Mumbai', '2024-04-12'),
     ('Neha Singh', 'neha@gmail.com', 'Chennai', '2024-05-20');

select* from Users;