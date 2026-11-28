
package com.studentmanagement.service;

import com.studentmanagement.model.Student;
import com.studentmanagement.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {

    private StudentService service;

    @BeforeEach
    void setUp() {
        StudentRepository repository = new StudentRepository();
        service = new StudentService(repository);
    }

    @Test
    void shouldRegisterStudent() {
        Student student = service.registerStudent(
                1L, "John", "Doe", "john@example.com", 20
        );

        assertNotNull(student);
        assertEquals(1L, student.getStudentId());
        assertEquals(1, service.getStudentCount());
    }

    @Test
    void shouldRejectNullRepository() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new StudentService(null)
        );
    }

    @Test
    void shouldGetStudentById() {
        service.registerStudent(
                1L, "John", "Doe", "john@example.com", 20
        );

        Student student = service.getStudentById(1L);

        assertEquals("John", student.getFirstName());
    }

    @Test
    void shouldThrowWhenStudentDoesNotExist() {
        assertThrows(
                IllegalArgumentException.class,
                () -> service.getStudentById(99L)
        );
    }

    @Test
    void shouldGetAllStudents() {
        service.registerStudent(
                1L, "John", "Doe", "john@example.com", 20
        );
        service.registerStudent(
                2L, "Jane", "Smith", "jane@example.com", 21
        );

        Student[] students = service.getAllStudents();

        assertEquals(2, students.length);
    }

    @Test
    void shouldUpdateStudent() {
        service.registerStudent(
                1L, "John", "Doe", "john@example.com", 20
        );

        service.updateStudent(
                1L, "Johnny", "Doe", "johnny@example.com", 22
        );

        Student updated = service.getStudentById(1L);

        assertEquals("Johnny", updated.getFirstName());
        assertEquals("johnny@example.com", updated.getEmail());
        assertEquals(22, updated.getAge());
    }

    @Test
    void shouldNotUpdateWhenStudentDoesNotExist() {
        assertThrows(
                IllegalArgumentException.class,
                () -> service.updateStudent(
                        99L, "John", "Doe", "john@example.com", 20
                )
        );
    }

    @Test
    void shouldDeleteStudent() {
        service.registerStudent(
                1L, "John", "Doe", "john@example.com", 20
        );

        service.deleteStudent(1L);

        assertEquals(0, service.getStudentCount());
    }

    @Test
    void shouldThrowWhenDeletingNonExistingStudent() {
        assertThrows(
                IllegalArgumentException.class,
                () -> service.deleteStudent(99L)
        );
    }

    @Test
    void shouldAddMarkToStudent() {
        service.registerStudent(
                1L, "John", "Doe", "john@example.com", 20
        );

        service.addMark(1L, 85);

        Student student = service.getStudentById(1L);

        assertEquals(1, student.getMarkCount());
        assertEquals(85, student.getMarks()[0]);
    }

    @Test
    void shouldNotAddMarkToNonExistingStudent() {
        assertThrows(
                IllegalArgumentException.class,
                () -> service.addMark(99L, 85)
        );
    }

    @Test
    void shouldReturnStudentCount() {
        service.registerStudent(
                1L, "John", "Doe", "john@example.com", 20
        );
        service.registerStudent(
                2L, "Jane", "Smith", "jane@example.com", 21
        );

        assertEquals(2, service.getStudentCount());
    }
}
