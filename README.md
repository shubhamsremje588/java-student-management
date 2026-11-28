# Student Management System

A console-based Student Management System built with Java 21 and Maven. The application supports student registration, profile management, marks entry, grade calculation, and persistent record storage.

## Features

- Register students with input validation.
- View all registered students.
- Search students by ID.
- Update student profiles.
- Delete student records.
- Enter marks for five subjects.
- Calculate total marks, percentage, and grades.
- Save and load student records using file handling.
- Handle invalid inputs and application errors.

## Technologies

- Java 21
- Maven
- JUnit 5
- IntelliJ IDEA

## Project Architecture

The application follows a layered architecture:

- **Model:** Represents student data.
- **Repository:** Manages in-memory student storage.
- **Service:** Handles student management operations and business logic.
- **Util:** Provides grade calculation and file management.
- **Main:** Handles the console interface and user interaction.

## Running the Application

1. Clone this repository.
2. Open the project in IntelliJ IDEA.
3. Load the project as a Maven project.
4. Run `Main.java`.

Student records are stored locally in `data/students.dat`.

## Running Tests

Run the Maven `test` lifecycle from IntelliJ IDEA's Maven tool window.

## Learning Objectives

This project demonstrates Java fundamentals, object-oriented programming basics, arrays, methods, exception handling, file handling, and unit testing.
