
package com.studentmanagement;

import com.studentmanagement.model.Student;
import com.studentmanagement.repository.StudentRepository;
import com.studentmanagement.service.StudentService;
import com.studentmanagement.util.GradeCalculator;

import java.io.PrintStream;
import java.util.Scanner;

public class Main {

    private final Scanner scanner;
    private final PrintStream output;
    private final StudentService service;

    public Main(Scanner scanner, PrintStream output, StudentService service) {
        if (scanner == null || output == null || service == null) {
            throw new IllegalArgumentException("Dependencies cannot be null");
        }

        this.scanner = scanner;
        this.output = output;
        this.service = service;
    }

    private void showMenu() {
        output.println("\n========== STUDENT MANAGEMENT SYSTEM ==========");
        output.println("1. Register Student");
        output.println("2. View All Students");
        output.println("3. Search Student");
        output.println("4. Update Student");
        output.println("5. Delete Student");
        output.println("6. Add Marks");
        output.println("7. View Student Report");
        output.println("0. Exit");
        output.print("Enter your choice: ");
    }

    private void registerStudent() {

        output.print("Enter student ID: ");
        long studentId;

        try {
            studentId = Long.parseLong(scanner.nextLine());
        } catch (NumberFormatException e) {
            output.println("Invalid Student ID");
            return;
        }

        output.print("Enter first name: ");
        String firstName = scanner.nextLine();

        output.print("Enter last name: ");
        String lastName = scanner.nextLine();

        output.print("Enter email: ");
        String email = scanner.nextLine();

        output.print("Enter age: ");
        int age;

        try {
            age = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            output.println("Invalid age");
            return;
        }

        try {
            service.registerStudent(studentId, firstName, lastName, email, age);
            output.println("Registration Successful");
        } catch (IllegalArgumentException e) {
            output.println("Registration Failed: " + e.getMessage());
        }
    }

    private void viewAllStudents() {
        Student[] students = service.getAllStudents();

        if (students.length == 0) {
            output.println("No students registered.");
            return;
        }

        for (Student student : students) {
            output.printf(
                    "ID: %d\nFull Name: %s %s\nEmail: %s\nAge: %d\n\n",
                    student.getStudentId(),
                    student.getFirstName(),
                    student.getLastName(),
                    student.getEmail(),
                    student.getAge()
            );
        }
    }

    private void searchStudent() {

        output.print("Enter student ID: ");
        long studentId;

        try {
            studentId = Long.parseLong(scanner.nextLine());
        } catch (NumberFormatException e) {
            output.println("Invalid Student ID");
            return;
        }

        try {
            Student student = service.getStudentById(studentId);

            output.printf(
                    "ID: %d\nFull Name: %s %s\nEmail: %s\nAge: %d\n\n",
                    student.getStudentId(),
                    student.getFirstName(),
                    student.getLastName(),
                    student.getEmail(),
                    student.getAge()
            );
        } catch (IllegalArgumentException e) {
            output.println(e.getMessage());
        }
    }

    private void updateStudent() {

        output.print("Enter student ID: ");
        long studentId;

        try {
            studentId = Long.parseLong(scanner.nextLine());
        } catch (NumberFormatException e) {
            output.println("Invalid Student ID");
            return;
        }

        output.print("Enter first name: ");
        String firstName = scanner.nextLine();

        output.print("Enter last name: ");
        String lastName = scanner.nextLine();

        output.print("Enter email: ");
        String email = scanner.nextLine();

        output.print("Enter age: ");
        int age;

        try {
            age = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            output.println("Invalid age");
            return;
        }

        try {
            service.updateStudent(studentId, firstName, lastName, email, age);
            output.println("Student Profile updated successfully");
        } catch (IllegalArgumentException e) {
            output.println("Update failed: " + e.getMessage());
        }
    }

    private void deleteStudent() {

        output.print("Enter student ID: ");
        long studentId;

        try {
            studentId = Long.parseLong(scanner.nextLine());
        } catch (NumberFormatException e) {
            output.println("Invalid Student ID");
            return;
        }

        try {
            service.deleteStudent(studentId);
            output.println("Student deleted successfully");
        } catch (IllegalArgumentException e) {
            output.println(e.getMessage());
        }
    }

    private void addMarks() {

        output.print("Enter student ID: ");
        long studentId;

        try {
            studentId = Long.parseLong(scanner.nextLine());
        } catch (NumberFormatException e) {
            output.println("Invalid Student ID");
            return;
        }

        output.print("Enter student mark (0 - 100): ");
        int mark;

        try {
            mark = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            output.println("Invalid mark");
            return;
        }

        try {
            service.addMark(studentId, mark);
            output.println("Marks added successfully");
        } catch (IllegalArgumentException e) {
            output.println(e.getMessage());
        }
    }

    private void viewStudentReport() {

        output.print("Enter student ID: ");
        long studentId;

        try {
            studentId = Long.parseLong(scanner.nextLine());
        } catch (NumberFormatException e) {
            output.println("Invalid Student ID");
            return;
        }

        try {
            Student student = service.getStudentById(studentId);

            int total = GradeCalculator.calculateTotal(student);
            double percentage = GradeCalculator.calculatePercentage(student);
            String grade = GradeCalculator.calculateGrade(student);

            output.printf(
                    """
                            
                            ========== STUDENT REPORT ==========
                            Student ID : %d
                            Full Name  : %s %s
                            Total      : %d / 500
                            Percentage : %.2f%%
                            Grade      : %s
                            ====================================
                            """,
                    student.getStudentId(),
                    student.getFirstName(),
                    student.getLastName(),
                    total,
                    percentage,
                    grade
            );

        } catch (IllegalArgumentException e) {
            output.println(e.getMessage());
        }
    }

    public void run() {

        while (true) {

            showMenu();

            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                output.println("Please enter a valid number!");
                continue;
            }

            switch (choice) {
                case 1 -> registerStudent();
                case 2 -> viewAllStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> addMarks();
                case 7 -> viewStudentReport();

                case 0 -> {
                    output.println("Exiting application...");
                    return;
                }

                default -> output.println("Invalid Choice");
            }
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        StudentRepository repository = new StudentRepository();
        StudentService service = new StudentService(repository);

        Main app = new Main(scanner, System.out, service);

        app.run();

        scanner.close();
    }
}
