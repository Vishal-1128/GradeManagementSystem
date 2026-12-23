package grademanagementsystem;

public class ReportGenerator {

    public static void generateReport(StudentGrade[] students, int studentCount) {

        System.out.println("\n========== PERFORMANCE REPORT ==========");

        if (studentCount == 0) {
            System.out.println("No student records available.");
            return;
        }

        for (int i = 0; i < studentCount; i++) {

            StudentGrade student = students[i];

            double[] marks = student.getMarks();

            double average = GradeCalculator.calculateAverage(marks);

            double highest = GradeCalculator.findHighest(marks);

            double lowest = GradeCalculator.findLowest(marks);

            String grade = GradeCalculator.calculateGrade(average);

            System.out.println("\nStudent Name: " + student.getStudentName());
            System.out.println("Average Marks: " + average);
            System.out.println("Highest Marks: " + highest);
            System.out.println("Lowest Marks: " + lowest);
            System.out.println("Grade: " + grade);
        }
        double totalAverage = 0;

        StudentGrade topStudent = students[0];
        StudentGrade lowestStudent = students[0];

        double highestAverage = GradeCalculator.calculateAverage(topStudent.getMarks());
        double lowestAverage = highestAverage;

        for (int i = 0; i < studentCount; i++) {
            double average = GradeCalculator.calculateAverage(students[i].getMarks());

            totalAverage += average;

            if (average > highestAverage) {
                highestAverage = average;
                topStudent = students[i];
            }

            if (average < lowestAverage) {
                lowestAverage = average;
                lowestStudent = students[i];
            }
        }

        double classAverage = totalAverage / studentCount;

        System.out.println("\n===== CLASS PERFORMANCE SUMMARY =====");
        System.out.println("Total Students: " + studentCount);
        System.out.println("Class Average: " + classAverage);
        System.out.println("Top Performer: " + topStudent.getStudentName());
        System.out.println("Highest Average: " + highestAverage);
        System.out.println("Lowest Performer: " + lowestStudent.getStudentName());
        System.out.println("Lowest Average: " + lowestAverage);

        System.out.println("\n=========================================");
    }
}