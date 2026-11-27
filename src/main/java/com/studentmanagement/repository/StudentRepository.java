package com.studentmanagement.repository;

import com.studentmanagement.model.Student;

import java.util.Arrays;

public class StudentRepository {

    private static final int INITIAL_CAPACITY = 10;

    private Student[] students = new Student[INITIAL_CAPACITY];
    private int studentCount;

    public StudentRepository() {

    }

    //Add student
    public void addStudent(Student student) {

        if(student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }

        for(int i = 0; i < studentCount; i++) {
            if(student.getStudentId() == students[i].getStudentId()) {
                throw new IllegalArgumentException("Student ID already exists");
            }
        }

        ensureCapacity();

        students[studentCount] = student;
        studentCount++;
    }

    //find student by id
    public Student findById(long studentId) {
        for(int i = 0; i < studentCount; i++) {
            if(studentId == students[i].getStudentId()) {
                return students[i];
            }
        }
        return null;
    }

    //get all students
    public Student[] getAllStudents() {
        return Arrays.copyOf(students,studentCount);
    }

    //update student
    public void updateStudent(Student student) {
        if(student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }

        Student existingUser = findById(student.getStudentId());

        if(existingUser == null) {
            throw new IllegalArgumentException("Student does not exist");
        }

        existingUser.updateProfile(student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getAge());
    }

    //delete student by id
    public void deleteById(long studentId) {

        int index = findIndexById(studentId);

        if(index == -1) {
            throw new IllegalArgumentException("Student not found!");
        }

        for(int i = index; i < studentCount - 1; i++) {
            students[i] = students[i + 1];
        }

        students[studentCount - 1] = null;
        studentCount--;
    }

    //get student count
    public int getStudentCount() {
        return studentCount;
    }

    //find index by id
    private int findIndexById(long studentId) {

        for(int i = 0; i < studentCount; i++) {
            if(studentId == students[i].getStudentId()) {
                return i;
            }
        }
        return -1;
    }

    //check and manage array capacity
    private void ensureCapacity() {
        if(studentCount == students.length) {
            students = Arrays.copyOf(students, students.length * 2);
        }
    }
}
