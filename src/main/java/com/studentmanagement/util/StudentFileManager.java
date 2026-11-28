
package com.studentmanagement.util;

import com.studentmanagement.model.Student;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class StudentFileManager {

    public void saveStudents(Student[] students, String filePath) throws IOException {

        if (students == null || filePath == null || filePath.isBlank()) {
            throw new IllegalArgumentException("Invalid student data or file path");
        }

        Path path = Path.of(filePath);
        Path parent = path.getParent();

        if (parent != null) {
            Files.createDirectories(parent);
        }

        try (DataOutputStream output = new DataOutputStream(
                new FileOutputStream(path.toFile()))) {

            output.writeInt(students.length);

            for (Student student : students) {
                output.writeLong(student.getStudentId());
                output.writeUTF(student.getFirstName());
                output.writeUTF(student.getLastName());
                output.writeUTF(student.getEmail());
                output.writeInt(student.getAge());

                output.writeInt(student.getMarkCount());

                int[] marks = student.getMarks();

                for (int i = 0; i < student.getMarkCount(); i++) {
                    output.writeInt(marks[i]);
                }
            }
        }
    }

    public Student[] loadStudents(String filePath) throws IOException {

        if (filePath == null || filePath.isBlank()) {
            throw new IllegalArgumentException("Invalid file path");
        }

        Path path = Path.of(filePath);

        if (!Files.exists(path)) {
            return new Student[0];
        }

        try (DataInputStream input = new DataInputStream(
                new FileInputStream(path.toFile()))) {

            int studentCount = input.readInt();

            if (studentCount < 0 || studentCount > 100000) {
                throw new IOException("Invalid student count in file");
            }

            Student[] students = new Student[studentCount];

            for (int i = 0; i < studentCount; i++) {

                long studentId = input.readLong();
                String firstName = input.readUTF();
                String lastName = input.readUTF();
                String email = input.readUTF();
                int age = input.readInt();

                Student student = new Student(
                        studentId, firstName, lastName, email, age
                );

                int markCount = input.readInt();

                if (markCount < 0 || markCount > 5) {
                    throw new IOException("Invalid mark count in file");
                }

                for (int j = 0; j < markCount; j++) {
                    student.addMark(input.readInt());
                }

                students[i] = student;
            }

            return students;

        } catch (IllegalArgumentException e) {
            throw new IOException("Invalid student data in file", e);
        }
    }
}
