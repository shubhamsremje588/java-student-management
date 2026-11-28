package com.studentmanagement.util;

import com.studentmanagement.model.Student;

public class GradeCalculator {

    private static void validateStudent(Student student) {

        if(student == null) {
            throw new IllegalArgumentException("Student does not exist");
        }

        if(!student.hasAllMarks()) {
            throw new IllegalArgumentException("All five subject marks must be entered");
        }
    }

    public static int calculateTotal(Student student) {

        validateStudent(student);
        int[] marks = student.getMarks();
        int sum = 0;

        for (int mark : marks) {
            sum += mark;
        }
        return sum;
    }

    public static double calculatePercentage(Student student) {

        int total = calculateTotal(student);

        return (double) total / (5 * 100) * 100;
    }

    public static String calculateGrade(Student student) {

        double percentage = calculatePercentage(student);

        if(percentage  >= 90.0) {
            return "A+";
        }
        else if(percentage >= 80.0) {
            return "A";
        }
        else if(percentage >= 70.0) {
            return "B";
        }
        else if(percentage >= 60.0) {
            return "C";
        }
        else if(percentage >= 50.0) {
            return "D";
        }
        else {
            return "F";
        }
    }
}
