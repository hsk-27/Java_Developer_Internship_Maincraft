# Task 3: Database Integration using JDBC

A MySQL-Based Student Management System.

## Objective
To replace file storage with a real industry-level database system using MySQL and JDBC.

## Features
- Store student data in a MySQL database
- Perform CRUD operations (Create, Read, Update, Delete)
- Fetch data dynamically from the database

## Prerequisites
- Java JDK 8+
- MySQL Database installed and running
- MySQL Connector/J (JDBC Driver) added to your project's classpath

## Setup Instructions
1. Run the `student_db.sql` script in your MySQL server to create the database and table.
2. Update the database credentials (`USER` and `PASSWORD`) in `DBConnection.java` to match your local MySQL setup.
3. Compile the java files, including the JDBC driver in the classpath.
   - Example (Windows): `javac *.java`
   - Example (Linux/Mac): `javac *.java`
4. Run the application:
   - Example (Windows): `java -cp ".;path\to\mysql-connector-java.jar" StudentApp`
   - Example (Linux/Mac): `java -cp ".:path/to/mysql-connector-java.jar" StudentApp`

## Deliverables Included
- Java source code (`Student.java`, `DBConnection.java`, `StudentDAO.java`, `StudentApp.java`)
- Database setup script (`student_db.sql`)
- This README explaining JDBC flow.
