# Student Management System

A console-based Student Management System built in Java. This project was developed to practice Object-Oriented Programming (OOP), ArrayList operations, file handling, exception handling, input validation, and menu-driven application development.

The application allows users to manage student records through a command-line interface while storing data permanently in a CSV file.

---

## Features

* Automatically loads existing student records from a CSV file on startup
* Add a new student
* View all students
* Search student by ID
* Update student details
* Delete a student record
* Display total number of students
* Find the student with the highest marks (Topper)
* Find the student with the lowest marks
* Calculate average marks of all students
* Search students by name
* Display students scoring above a specified mark
* Automatically saves student records to a CSV file on exit

---

## Validation Implemented

* Student ID must be a positive integer
* Duplicate student IDs are not allowed
* Student name cannot be empty
* Student name accepts alphabetic characters and spaces only
* Age must be within a valid range
* Gender accepts only Male, Female, or Other
* Marks must be between 0 and 100
* Email format is validated using Regular Expressions (Regex)

---

## Exception Handling

The application handles invalid user input and prevents program crashes by using exception handling for:

* Invalid numeric inputs
* Invalid age values
* Invalid marks values
* Incorrect menu choices
* Other input format errors

---

## Data Storage

Student records are stored in a CSV file.

Example:

```text
1,Ravi,20,Male,BCA,85.5,ravi@gmail.com
2,Rahul,19,Male,BTech,90.0,rahul@gmail.com
```

The application automatically loads records when it starts and saves all records when the user exits the program.

---

## Markdown

The repository includes an empty CSV file for first-time use.


## Concepts Used

* Java Classes and Objects
* Constructors
* ArrayList
* Methods
* Encapsulation
* File Handling
  * FileReader
  * BufferedReader
  * FileWriter
* Exception Handling
* Regular Expressions (Regex)
* Loops and Conditional Statements
* User Input using Scanner
* Data Validation
* Menu-Driven Programming

---

## How to Run

1. Clone the repository

```bash
git clone <repository-url>
```

2. Navigate to the project directory

```bash
cd StudentManagementSystem
```

3. Compile the program

```bash
javac StudentManagementSystem.java
```

4. Run the program

```bash
java StudentManagementSystem
```

---

## Future Improvements

* Sorting students by marks, name, or ID
* Better email validation
* Database integration using MySQL
* Additional student statistics and reports

---

## About This Project

This project was built as part of Java learning and project-building practice. The goal was to combine multiple Java concepts into a complete working application rather than solving individual coding problems.

Through this project, concepts such as OOP, ArrayList operations, file handling, exception handling, regular expressions, validation, and CRUD operations were applied in a practical scenario.

---

## Author

Developed by Ayush Jha