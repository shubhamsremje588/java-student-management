
package com.studentmanagement.repository;

import com.studentmanagement.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentRepositoryTest {

    private StudentRepository repository;

    @BeforeEach
    void setUp() {
        repository = new StudentRepository();
    }

    private Student createStudent(long id, String firstName) {
        return new Student(
                id,
                firstName,
                "Sharma",
                firstName.toLowerCase() + "@gmail.com",
                20
        );
    }

    @Test
    void shouldAddStudent() {
        Student student = createStudent(101, "Rahul");

        repository.addStudent(student);

        assertEquals(1, repository.getStudentCount());
        assertEquals(student, repository.findById(101));
    }

    @Test
    void shouldRejectNullStudent() {
        assertThrows(IllegalArgumentException.class,
                () -> repository.addStudent(null));
    }

    @Test
    void shouldRejectDuplicateStudentId() {
        repository.addStudent(createStudent(101, "Rahul"));

        assertThrows(IllegalArgumentException.class,
                () -> repository.addStudent(createStudent(101, "Aman")));
    }

    @Test
    void shouldFindStudentById() {
        Student student = createStudent(101, "Rahul");
        repository.addStudent(student);

        assertEquals(student, repository.findById(101));
    }

    @Test
    void shouldReturnNullWhenStudentNotFound() {
        assertNull(repository.findById(999));
    }

    @Test
    void shouldReturnAllStudents() {
        Student first = createStudent(101, "Rahul");
        Student second = createStudent(102, "Aman");

        repository.addStudent(first);
        repository.addStudent(second);

        Student[] result = repository.getAllStudents();

        assertEquals(2, result.length);
        assertEquals(first, result[0]);
        assertEquals(second, result[1]);
    }

    @Test
    void shouldReturnDefensiveCopyOfStudentArray() {
        repository.addStudent(createStudent(101, "Rahul"));

        Student[] result = repository.getAllStudents();
        result[0] = null;

        assertNotNull(repository.findById(101));
    }

    @Test
    void shouldUpdateStudentProfile() {
        Student existing = createStudent(101, "Rahul");
        existing.addMark(85);

        repository.addStudent(existing);

        Student updated = createStudent(101, "Aman");

        repository.updateStudent(updated);

        Student result = repository.findById(101);

        assertEquals("Aman", result.getFirstName());
        assertEquals(1, result.getMarkCount());
        assertEquals(85, result.getMarks()[0]);
    }

    @Test
    void shouldRejectNullStudentDuringUpdate() {
        assertThrows(IllegalArgumentException.class,
                () -> repository.updateStudent(null));
    }

    @Test
    void shouldRejectUpdateForNonExistingStudent() {
        Student student = createStudent(999, "Rahul");

        assertThrows(IllegalArgumentException.class,
                () -> repository.updateStudent(student));
    }

    @Test
    void shouldDeleteStudent() {
        repository.addStudent(createStudent(101, "Rahul"));

        repository.deleteById(101);

        assertNull(repository.findById(101));
        assertEquals(0, repository.getStudentCount());
    }

    @Test
    void shouldShiftStudentsAfterDeletion() {
        Student first = createStudent(101, "Rahul");
        Student second = createStudent(102, "Aman");
        Student third = createStudent(103, "Vijay");

        repository.addStudent(first);
        repository.addStudent(second);
        repository.addStudent(third);

        repository.deleteById(102);

        Student[] result = repository.getAllStudents();

        assertEquals(2, result.length);
        assertEquals(first, result[0]);
        assertEquals(third, result[1]);
    }

    @Test
    void shouldRejectDeletionOfNonExistingStudent() {
        assertThrows(IllegalArgumentException.class,
                () -> repository.deleteById(999));
    }

    @Test
    void shouldExpandArrayWhenCapacityIsExceeded() {
        for (int i = 1; i <= 11; i++) {
            repository.addStudent(createStudent(i, "Student" + i));
        }

        assertEquals(11, repository.getStudentCount());
        assertNotNull(repository.findById(11));
    }

    @Test
    void shouldDeleteFirstStudent() {
        repository.addStudent(createStudent(101, "Rahul"));
        repository.addStudent(createStudent(102, "Aman"));

        repository.deleteById(101);

        assertEquals(102, repository.getAllStudents()[0].getStudentId());
    }

    @Test
    void shouldDeleteLastStudent() {
        repository.addStudent(createStudent(101, "Rahul"));
        repository.addStudent(createStudent(102, "Aman"));

        repository.deleteById(102);

        assertEquals(1, repository.getStudentCount());
        assertNotNull(repository.findById(101));
    }
}
