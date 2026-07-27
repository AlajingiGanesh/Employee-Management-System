# Employee Management System

A Java Swing desktop application developed as a second-year mini project to manage employee records using Java, JDBC, and MySQL. The application provides a simple graphical interface for performing CRUD (Create, Read, Update, Delete) operations on employee data.

---

## Team

- Alajingi Ganesh
- Lambadi Naveen

---

## Objectives

- Learn Java Swing GUI development
- Understand JDBC connectivity
- Perform CRUD operations using MySQL
- Practice desktop application development

---

## Features

- Add Employee
- Update Employee
- Delete Employee
- Display Employee Records
- Employee ID Auto Generation
- Input Validation
- JTable for Record Display
- MySQL Database Integration

- ---

## Screenshots

### Home Screen
![Home](screenshots/Home.png)

### Employee Records
![Database](screenshots/AddEmployee.png)
.png)

---

## Technologies Used

- Java
- Java Swing
- JDBC
- MySQL
- Eclipse / VS Code

---

## Project Structure

```
src/
└── project/
    ├── CreateConnection.java
    ├── Employee.java
    ├── Operations.java
    ├── Query.java
    └── Window.java

Resources/
├── Script.sql
└── mysql-connector-java-8.0.30.jar
```

---

## Database

Database: MySQL

Tables

- employee

The SQL script is available in:

```
Resources/Script.sql
```

---

## How to Run

1. Clone this repository

```
git clone https://github.com/AlajingiGanesh/Employee-Management-System.git
```

2. Create the database using

```
Resources/Script.sql
```

3. Add MySQL Connector JAR

4. Update database credentials in

```
CreateConnection.java
```

5. Run

```
Window.java
```

---

## Future Enhancements

- Search Employee
- Export to Excel/CSV
- Login Authentication
- Dashboard
- Department Management
- Attendance Management

---

## Learning Outcomes

Through this project we learned

- Java Swing
- Event Handling
- JDBC
- SQL CRUD Operations
- JTable
- Object-Oriented Programming
- Database Connectivity

---

## License

This project is developed for educational purposes.
