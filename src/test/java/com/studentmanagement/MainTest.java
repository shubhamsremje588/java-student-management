
package com.studentmanagement;

import com.studentmanagement.model.Student;
import com.studentmanagement.repository.StudentRepository;
import com.studentmanagement.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private StudentRepository repository;
    private StudentService service;
    private ByteArrayOutputStream output;

    @BeforeEach
    void setUp() {
        repository = new StudentRepository();
        service = new StudentService(repository);
        output = new ByteArrayOutputStream();
    }

    private void runApp(String input) {
        Scanner scanner = new Scanner(input);
        PrintStream testOutput = new PrintStream(output);

        Main app = new Main(scanner, testOutput, service);
        app.run();
    }

    @Test
    void shouldRegisterStudent() {

        runApp("1\n101\nRahul\nSharma\nrahul@example.com\n21\n0\n");

        Student student = repository.findById(101L);

        assertNotNull(student);
        assertEquals("Rahul", student.getFirstName());
        assertEquals("Sharma", student.getLastName());
        assertTrue(output.toString().contains("Registration Successful"));
    }

    @Test
    void shouldViewAllStudents() {

        service.registerStudent(
                101L, "Rahul", "Sharma", "rahul@example.com", 21
        );

        runApp("2\n0\n");

        assertTrue(output.toString().contains("Rahul"));
        assertTrue(output.toString().contains("rahul@example.com"));
    }

    @Test
    void shouldSearchStudent() {

        service.registerStudent(
                101L, "Rahul", "Sharma", "rahul@example.com", 21
        );

        runApp("3\n101\n0\n");

        assertTrue(output.toString().contains("Rahul"));
        assertTrue(output.toString().contains("101"));
    }

    @Test
    void shouldHandleStudentNotFoundDuringSearch() {

        runApp("3\n999\n0\n");

        assertTrue(output.toString().contains("Student not found"));
    }

    @Test
    void shouldUpdateStudent() {

        service.registerStudent(
                101L, "Rahul", "Sharma", "rahul@example.com", 21
        );

        runApp("4\n101\nAman\nVerma\naman@example.com\n22\n0\n");

        Student student = repository.findById(101L);

        assertNotNull(student);
        assertEquals("Aman", student.getFirstName());
        assertEquals("Verma", student.getLastName());
        assertEquals("aman@example.com", student.getEmail());
        assertEquals(22, student.getAge());
        assertTrue(output.toString().contains("Student Profile updated successfully"));
    }

    @Test
    void shouldDeleteStudent() {

        service.registerStudent(
                101L, "Rahul", "Sharma", "rahul@example.com", 21
        );

        runApp("5\n101\n0\n");

        assertNull(repository.findById(101L));
        assertTrue(output.toString().contains("Student deleted successfully"));
    }

    @Test
    void shouldAddMarks() {

        service.registerStudent(101L, "Rahul", "Sharma",
                "rahul@example.com", 21);

        runApp("6\n101\n85\n90\n75\n80\n70\n0\n");

        Student student = repository.findById(101L);

        assertNotNull(student);
        assertEquals(5, student.getMarkCount());

        assertArrayEquals(
                new int[]{85, 90, 75, 80, 70},
                student.getMarks()
        );

        assertTrue(output.toString().contains("All marks added successfully!"));
    }

    @Test
    void shouldGenerateStudentReport() {

        service.registerStudent(
                101L, "Rahul", "Sharma", "rahul@example.com", 21
        );

        service.addMark(101L, 90);
        service.addMark(101L, 80);
        service.addMark(101L, 70);
        service.addMark(101L, 60);
        service.addMark(101L, 50);

        runApp("7\n101\n0\n");

        String result = output.toString();

        assertTrue(result.contains("Rahul"));
        assertTrue(result.contains("350 / 500"));
        assertTrue(result.contains("70.00%"));
        assertTrue(result.contains("B"));
    }

    @Test
    void shouldHandleIncompleteMarksInReport() {

        service.registerStudent(
                101L, "Rahul", "Sharma", "rahul@example.com", 21
        );

        service.addMark(101L, 90);

        runApp("7\n101\n0\n");

        assertTrue(output.toString().contains("All five subject marks must be entered"));
    }

    @Test
    void shouldHandleInvalidMenuInput() {

        runApp("abc\n0\n");

        assertTrue(output.toString().contains("Please enter a valid number!"));
    }

    @Test
    void shouldHandleInvalidStudentIdInput() {

        runApp("3\nabc\n0\n");

        assertTrue(output.toString().contains("Invalid Student ID"));
    }
}
