package java_arrays.level2;

import java.util.Scanner;

public class StudentGrades1D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.err.println("Invalid number of students.");
            input.close();
            System.exit(0);
        }

        double[] physics = new double[number];
        double[] chemistry = new double[number];
        double[] maths = new double[number];
        double[] percentages = new double[number];
        String[] grades = new String[number];

        for (int i = 0; i < number; i++) {
            System.out.print("Enter Physics marks for student " + (i + 1) + ": ");
            double p = input.nextDouble();
            System.out.print("Enter Chemistry marks for student " + (i + 1) + ": ");
            double c = input.nextDouble();
            System.out.print("Enter Maths marks for student " + (i + 1) + ": ");
            double m = input.nextDouble();

            if (p < 0 || c < 0 || m < 0) {
                System.out.println("Marks cannot be negative. Enter again.");
                i--;
                continue;
            }

            physics[i] = p;
            chemistry[i] = c;
            maths[i] = m;
            percentages[i] = (p + c + m) / 3.0;

            if (percentages[i] >= 80) {
                grades[i] = "A";
            } else if (percentages[i] >= 70) {
                grades[i] = "B";
            } else if (percentages[i] >= 60) {
                grades[i] = "C";
            } else if (percentages[i] >= 50) {
                grades[i] = "D";
            } else if (percentages[i] >= 40) {
                grades[i] = "E";
            } else {
                grades[i] = "R";
            }
        }

        for (int i = 0; i < number; i++) {
            System.out.println("Student " + (i + 1) + " - Physics: " + physics[i] +
                    ", Chemistry: " + chemistry[i] + ", Maths: " + maths[i] +
                    ", Percentage: " + percentages[i] + "%, Grade: " + grades[i]);
        }

        input.close();
    }
}