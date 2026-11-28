package com.studentmanagement.service;

import com.studentmanagement.model.Student;
import com.studentmanagement.repository.StudentRepository;

public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {

        if(repository == null) {
            throw new IllegalArgumentException("Repository cannot be null");
        }
        this.repository = repository;
    }

    public Student registerStudent(
            long studentId,
            String firstName,
            String lastName,
            String email,
            int age
    ) {
        Student student = new Student(studentId, firstName, lastName, email, age);
        repository.addStudent(student);
        return student;
    }

    public Student getStudentById(long studentId) {

        Student student = repository.findById(studentId);

        if(student == null) {
            throw new IllegalArgumentException("Student not found!");
        }
        return student;
    }

    public Student[] getAllStudents() {
        return repository.getAllStudents();
    }

    public void updateStudent(
            long studentId,
            String firstName,
            String lastName,
            String email,
            int age
    ) {
        Student updatedStudent = getStudentById(studentId);
        updatedStudent.updateProfile(firstName, lastName, email, age);
    }

    public void deleteStudent(long studentId) {

        repository.deleteById(studentId);
    }

    public void addMark(long studentId, int mark) {

        Student student = getStudentById(studentId);
        student.addMark(mark);
    }

    public int getStudentCount() {

        return repository.getStudentCount();
    }
}
