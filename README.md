# Student Management System

A menu-driven Java console application for managing student records. This project demonstrates Object-Oriented Programming (OOP), exception handling, input validation, and clean coding practices in Java.

---

## 📖 Project Overview

The Student Management System allows users to manage student records through an interactive console interface. Users can add, search, view, update, and delete student information while ensuring that all inputs are validated before being stored.

This project was developed as part of my Java learning journey and serves as a portfolio project demonstrating core Java programming concepts and software development best practices.

---

## ✨ Features

- Add new students
- Search students by Student ID
- View all registered students
- Update existing student records
- Delete student records with confirmation
- Automatic Student ID generation
- Comprehensive input validation
- Custom exception handling
- JavaDoc documentation
- Clean and consistent console interface

---

## 🛠 Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Collections (`ArrayList`)
- Exception Handling
- JavaDoc
- Git
- GitHub

---

## 📂 Project Structure

```
src/
├── school/
│   └── management/
│       ├── Main.java
│       ├── Student.java
│       └── StudentManager.java
│
└── student/
    └── management/
        └── exceptions/
            ├── InvalidAgeException.java
            ├── InvalidDepartmentException.java
            ├── InvalidGenderException.java
            ├── InvalidGPAException.java
            └── InvalidNameException.java
```

---

## ▶️ How to Run

1. Clone this repository.
2. Open the project in your preferred Java IDE.
3. Compile the Java source files.
4. Run `Main.java`.
5. Follow the on-screen menu.

---

## 💻 Sample Output

```text
========== STUDENT MANAGEMENT SYSTEM ==========

1. Add Student
2. Search Student
3. View All Students
4. Update Student
5. Delete Student
6. Exit

Select an option: 1

Enter Student's Full Name: John Doe
Enter Student's Age: 21
Enter Student's Gender: Male
Enter Student's Department: Computer Science
Assign GPA: 3.75

Student added successfully!

----------------------------------------
Student ID : ST001
Name       : John Doe
Age        : 21
Gender     : Male
Department : Computer Science
GPA        : 3.75
----------------------------------------
```

---

## ✅ Validation Rules

The application validates user input to ensure data integrity.

- Full Name cannot be empty or contain numbers.
- Age must be between **16** and **70**.
- Gender accepts only **Male** or **Female**.
- Department cannot be empty.
- GPA must be between **0.00** and **4.00**.
- Invalid input is handled using custom exceptions and user-friendly error messages.

---

## 🚀 Future Improvements

Possible future enhancements include:

- File-based data persistence
- Database integration (MySQL)
- JavaFX graphical user interface
- Advanced search and filtering
- Sorting students
- Persistent Student IDs
- Unit testing with JUnit

---

## 👨‍💻 Author

**Muhammad Mukhtar Jibril**

- Computer Science Student
- Aspiring Software Developer
- Passionate about Java, Software Engineering, and Continuous Learning

GitHub: **[@MukhtarCodes](https://github.com/MukhtarCodes)**
---

## 📄 License

This project is licensed under the MIT License. See the **LICENSE** file for details.
