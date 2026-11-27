package com.studentmanagement.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void shouldCreateStudentWithValidDetails() {

        assertDoesNotThrow(() -> {
            new Student(
                    1,
                    "Alex",
                    "Morgan",
                    "alex@example.com",
                    21
            );
        });
    }
}