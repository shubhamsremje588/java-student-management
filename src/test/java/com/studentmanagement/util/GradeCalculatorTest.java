
package com.studentmanagement.util;

import com.studentmanagement.model.Student;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {

    private Student createStudent(int... marks) {
        Student student = new Student(
                1L, "John", "Doe", "john@example.com", 20
        );

        for (int mark : marks) {
            student.addMark(mark);
        }

        return student;
    }

    @Test
    void shouldCalculateTotalMarks() {
        Student student = createStudent(85, 90, 75, 80, 70);

        assertEquals(400, GradeCalculator.calculateTotal(student));
    }

    @Test
    void shouldCalculatePercentage() {
        Student student = createStudent(85, 90, 75, 80, 70);

        assertEquals(80.0, GradeCalculator.calculatePercentage(student));
    }

    @Test
    void shouldCalculateGradeAPlus() {
        Student student = createStudent(95, 92, 94, 96, 93);

        assertEquals("A+", GradeCalculator.calculateGrade(student));
    }

    @Test
    void shouldCalculateGradeA() {
        Student student = createStudent(85, 82, 84, 86, 83);

        assertEquals("A", GradeCalculator.calculateGrade(student));
    }

    @Test
    void shouldCalculateGradeB() {
        Student student = createStudent(75, 72, 74, 76, 73);

        assertEquals("B", GradeCalculator.calculateGrade(student));
    }

    @Test
    void shouldCalculateGradeC() {
        Student student = createStudent(65, 62, 64, 66, 63);

        assertEquals("C", GradeCalculator.calculateGrade(student));
    }

    @Test
    void shouldCalculateGradeD() {
        Student student = createStudent(55, 52, 54, 56, 53);

        assertEquals("D", GradeCalculator.calculateGrade(student));
    }

    @Test
    void shouldCalculateGradeF() {
        Student student = createStudent(35, 42, 44, 46, 33);

        assertEquals("F", GradeCalculator.calculateGrade(student));
    }

    @Test
    void shouldRejectNullStudentForTotal() {
        assertThrows(
                IllegalArgumentException.class,
                () -> GradeCalculator.calculateTotal(null)
        );
    }

    @Test
    void shouldRejectNullStudentForPercentage() {
        assertThrows(
                IllegalArgumentException.class,
                () -> GradeCalculator.calculatePercentage(null)
        );
    }

    @Test
    void shouldRejectNullStudentForGrade() {
        assertThrows(
                IllegalArgumentException.class,
                () -> GradeCalculator.calculateGrade(null)
        );
    }

    @Test
    void shouldRejectIncompleteMarks() {
        Student student = createStudent(85, 90, 75);

        assertThrows(
                IllegalArgumentException.class,
                () -> GradeCalculator.calculateTotal(student)
        );
    }
}
