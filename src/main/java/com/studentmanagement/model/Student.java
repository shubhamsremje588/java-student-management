package com.studentmanagement.model;

public class Student {

    private long studentId;
    private String firstName;
    private String lastName;
    private String email;
    private int age;

    public Student(
            long studentId,
            String firstName,
            String lastName,
            String email,
            int age
    ) {

        if (studentId <= 0) {
            throw new IllegalArgumentException("ID cannot be negative or zero");
        }
        this.studentId = studentId;

        if(firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("First name cannot be empty");
        }
        this.firstName = firstName.trim();

        if(lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Last name cannot be empty");
        }
        this.lastName = lastName.trim();

        if(email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }

        email = email.trim();

        if(!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("Invalid email format");
        }
        this.email = email.trim();

        if (age < 16 || age > 60) {
            throw new IllegalArgumentException("Student age must be between 16 and 60");
        }
        this.age = age;
    }
}
