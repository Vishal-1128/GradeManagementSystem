
package grademanagementsystem;

import java.util.ArrayList;
import java.util.Scanner;

public class GradeManagementSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<StudentGrade> students = new ArrayList<>();

        int choice;

        do {
        	System.out.println("\n===== GRADE MANAGEMENT SYSTEM =====");
        	System.out.println("1. Add Student");
        	System.out.println("2. View Students");
        	System.out.println("3. Generate Student Report");
        	System.out.println("4. Search Student");
        	System.out.println("5. Exit");
        	System.out.print("Enter your choice: ");

            while (true) {
                if (scanner.hasNextInt()) {
                    choice = scanner.nextInt();
                    scanner.nextLine();

                    if (choice >= 1 && choice <= 5) {
                        break;
                    } else {
                        System.out.println("Invalid choice! Enter a number between 1 and 5.");
                    }
                } else {
                    System.out.println("Invalid input! Please enter a number.");
                    scanner.next();
                }
            }

            switch (choice) {

                case 1:
                	String name;

                	do {
                	    System.out.print("Enter student name: ");
                	    name = scanner.nextLine();

                	    if (name.trim().isEmpty()) {
                	        System.out.println("Student name cannot be empty!");
                	    } else if (!name.matches("[a-zA-Z ]+")) {
                	        System.out.println("Invalid name! Use letters only.");
                	        name = "";
                	    } else {
                	        boolean duplicate = false;

                	        for (StudentGrade existingStudent : students) {
                	            if (existingStudent.getStudentName().equalsIgnoreCase(name.trim())) {
                	                duplicate = true;
                	                break;
                	            }
                	        }

                	        if (duplicate) {
                	            System.out.println("Student already exists!");
                	            name = "";
                	        }
                	    }

                	} while (name.trim().isEmpty());

                    double[] marks = new double[5];

                    for (int i = 0; i < marks.length; i++) {
                        while (true) {
                            System.out.print("Enter marks for subject " + (i + 1) + ": ");

                            try {
                                double mark = Double.parseDouble(scanner.nextLine());

                                if (mark >= 0 && mark <= 100) {
                                    marks[i] = mark;
                                    break;
                                } else {
                                    System.out.println("Invalid marks! Enter marks between 0 and 100.");
                                }

                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input! Please enter a number.");
                            }
                        }
                    } 

                    scanner.nextLine();

                    StudentGrade student = new StudentGrade(name, marks);
                    students.add(student);

                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        for (StudentGrade s : students) {
                            System.out.println("Student Name: " + s.getStudentName());
                        }
                    }
                    break;

                case 3:
                    if (students.isEmpty()) {
                        System.out.println("No students available.");
                    } else {
                        ReportGenerator.generateReport(
                            students.toArray(new StudentGrade[0]),
                            students.size()
                        );
                    }
                    break;
                case 4:
                    System.out.print("Enter student name to search: ");
                    String searchName = scanner.nextLine();

                    boolean found = false;

                    for (StudentGrade searchedStudent : students) {
                        if (searchedStudent.getStudentName().equalsIgnoreCase(searchName)) {
                            System.out.println("\nStudent Found!");
                            System.out.println("Name: " + searchedStudent.getStudentName());

                            double[] studentMarks = searchedStudent.getMarks();

                            double total = 0;

                            for (double mark : studentMarks) {
                                total += mark;
                            }

                            double average = GradeCalculator.calculateAverage(studentMarks);
                            String grade = GradeCalculator.calculateGrade(average);

                            System.out.println("Total Marks: " + total);
                            System.out.println("Average Marks: " + average);
                            System.out.println("Grade: " + grade);

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found!");
                    }

                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        scanner.close();
    }
}
