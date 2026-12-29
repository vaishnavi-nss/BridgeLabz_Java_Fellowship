package control_flow.level2;
import java.util.Scanner;
// Class to compute percentage, grade, and remarks for 3 subjects
public class StudentGradeCalculator {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);
        // Fixed number of subjects
        int totalSubjects = 3;
        // Read marks for Physics, Chemistry, and Maths
        System.out.print("Enter Physics marks (out of 100): ");
        double physicsMarks = input.nextDouble();
        System.out.print("Enter Chemistry marks (out of 100): ");
        double chemistryMarks = input.nextDouble();
        System.out.print("Enter Maths marks (out of 100): ");
        double mathsMarks = input.nextDouble();
        // Calculate average percentage mark
        double averageMark = (physicsMarks + chemistryMarks + mathsMarks) / totalSubjects;
        // Variables to store grade and remarks
        String grade;
        String remarks;
        // Determine grade and remarks based on percentage guidelines
        if (averageMark >= 80) {
            grade = "A";
            remarks = "(Level 4, above agency-normalized standards)";
        } else if (averageMark >= 70) {
            grade = "B";
            remarks = "(Level 3, at agency-normalized standards)";
        } else if (averageMark >= 60) {
            grade = "C";
            remarks = "(Level 2, below, but approaching agency-normalized standards)";
        } else if (averageMark >= 50) {
            grade = "D";
            remarks = "(Level 1, well below agency-normalized standards)";
        } else if (averageMark >= 40) {
            grade = "E";
            remarks = "(Level 1-, too below agency-normalized standards)";
        } else {
            grade = "R";
            remarks = "(Remedial standards)";
        }

        // Display average mark, grade, and remarks
        System.out.println("Average Mark: " + averageMark + "%");
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);

        // Close the Scanner object
        input.close();
    }
}