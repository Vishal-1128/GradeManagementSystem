package grademanagementsystem;
public class StudentGrade {

    private String studentName;
    private double[] marks;

    public StudentGrade(String studentName, double[] marks) {
        this.studentName = studentName;
        this.marks = marks;
    }

    public String getStudentName() {
        return studentName;
    }

    public double[] getMarks() {
        return marks;
    }

    public void setMarks(double[] marks) {
        this.marks = marks;
    }
}