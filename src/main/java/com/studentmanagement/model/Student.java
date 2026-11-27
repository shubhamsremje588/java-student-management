package com.studentmanagement.model;

import java.util.Arrays;

public class Student {

    private static final int SUBJECT_COUNT = 5;

    private final long studentId;
    private String firstName;
    private String lastName;
    private String email;
    private int age;
    private int[] marks = new int[SUBJECT_COUNT];
    private int markCount = 0;

    public Student(
            long studentId,
            String firstName,
            String lastName,
            String email,
            int age
    ) {


        this.studentId = validateStudentId(studentId);

        this.firstName = validateName(firstName, "First name");

        this.lastName = validateName(lastName, "Last name");

        this.email = validateEmail(email);

        this.age = validateAge(age);
    }

    //Validation Methods
    private long validateStudentId(long studentId) {
        if (studentId <= 0) {
            throw new IllegalArgumentException("Student ID must be greater than zero");
        }
        return studentId;
    }

    private String validateName(String name, String fieldName) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
        return name.trim();
    }

    private String validateEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }

        email = email.trim();

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("Invalid email format");
        }
        return email;
    }

    private int validateAge(int age) {
        if (age < 16 || age > 60) {
            throw new IllegalArgumentException("Student age must be between 16 and 60");
        }
        return age;
    }

    //Getters

    public long getStudentId() {
        return studentId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    public int[] getMarks() {
        return Arrays.copyOf(marks, marks.length);
    }

    public int getMarkCount() {
        return markCount;
    }

    //Update profile
    public void updateProfile(
            String firstName,
            String lastName,
            String email,
            int age
    ) {
        String tempFirstName = validateName(firstName, "First name");
        String tempLastName = validateName(lastName, "Last name");
        String tempEmail = validateEmail(email);
        int tempAge = validateAge(age);

        this.firstName = tempFirstName;
        this.lastName = tempLastName;
        this.email = tempEmail;
        this.age = tempAge;
    }

    //Add marks
    public void addMark(int mark) {
        if(mark < 0 || mark > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        }

        if(markCount == marks.length) {
            throw new IllegalStateException("Only 5 marks can be added");
        }

        marks[markCount] = mark;
        markCount++;
    }

    public boolean hasAllMarks() {
        return markCount == SUBJECT_COUNT;
    }
}

