
package com.studentmanagement.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    private Student createStudent() {
        return new Student(
                101,
                "Alex",
                "Smith",
                "alex@gmail.com",
                22
        );
    }

    @Test
    void shouldCreateStudentSuccessfully() {
        Student student = createStudent();

        assertEquals(101, student.getStudentId());
        assertEquals("Alex", student.getFirstName());
        assertEquals("Smith", student.getLastName());
        assertEquals("alex@gmail.com", student.getEmail());
        assertEquals(22, student.getAge());
    }

    @Test
    void shouldRejectInvalidStudentId() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student(0, "Alex", "Smith", "alex@gmail.com", 22));
    }

    @Test
    void shouldRejectEmptyName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student(101, "", "Smith", "alex@gmail.com", 22));
    }

    @Test
    void shouldRejectInvalidEmail() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student(101, "Alex", "Smith", "invalid-email", 22));
    }

    @Test
    void shouldRejectInvalidAge() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student(101, "Alex", "Smith", "alex@gmail.com", 15));
    }

    @Test
    void shouldUpdateProfileSuccessfully() {
        Student student = createStudent();

        student.updateProfile("John", "Doe", "john@gmail.com", 25);

        assertEquals("John", student.getFirstName());
        assertEquals("Doe", student.getLastName());
        assertEquals("john@gmail.com", student.getEmail());
        assertEquals(25, student.getAge());
    }

    @Test
    void shouldNotPartiallyUpdateProfileWhenInvalid() {
        Student student = createStudent();

        assertThrows(IllegalArgumentException.class,
                () -> student.updateProfile("John", "Doe", "invalid-email", 25));

        assertEquals("Alex", student.getFirstName());
        assertEquals("Smith", student.getLastName());
        assertEquals("alex@gmail.com", student.getEmail());
        assertEquals(22, student.getAge());
    }

    @Test
    void shouldAddMarksSuccessfully() {
        Student student = createStudent();

        student.addMark(85);
        student.addMark(90);

        assertArrayEquals(new int[]{85, 90, 0, 0, 0}, student.getMarks());
        assertEquals(2, student.getMarkCount());
        assertFalse(student.hasAllMarks());
    }

    @Test
    void shouldRejectMarksOutsideRange() {
        Student student = createStudent();

        assertThrows(IllegalArgumentException.class,
                () -> student.addMark(101));

        assertThrows(IllegalArgumentException.class,
                () -> student.addMark(-1));
    }

    @Test
    void shouldRejectMoreThanFiveMarks() {
        Student student = createStudent();

        for (int i = 0; i < 5; i++) {
            student.addMark(80);
        }

        assertThrows(IllegalStateException.class,
                () -> student.addMark(90));
    }

    @Test
    void shouldRecognizeWhenAllMarksAreEntered() {
        Student student = createStudent();

        for (int i = 0; i < 5; i++) {
            student.addMark(80);
        }

        assertTrue(student.hasAllMarks());
    }

    @Test
    void shouldReturnDefensiveCopyOfMarks() {
        Student student = createStudent();
        student.addMark(85);

        int[] marks = student.getMarks();
        marks[0] = 10;

        assertEquals(85, student.getMarks()[0]);
    }
}
