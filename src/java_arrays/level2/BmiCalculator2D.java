package java_arrays.level2;
import java.util.Scanner;
public class BmiCalculator2D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.err.println("Invalid number of persons.");
            input.close();
            System.exit(0);
        }

        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        for (int i = 0; i < number; i++) {
            System.out.print("Enter weight (kg) for person " + (i + 1) + ": ");
            double weight = input.nextDouble();
            System.out.print("Enter height (m) for person " + (i + 1) + ": ");
            double height = input.nextDouble();

            if (weight <= 0 || height <= 0) {
                System.out.println("Invalid input. Enter positive values.");
                i--;
                continue;
            }

            personData[i][0] = weight;
            personData[i][1] = height;
            personData[i][2] = weight / (height * height);

            if (personData[i][2] <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (personData[i][2] <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (personData[i][2] <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        for (int i = 0; i < number; i++) {
            System.out.println("Person " + (i + 1) + " - Weight: " + personData[i][0] +
                    " kg, Height: " + personData[i][1] + " m, BMI: " + personData[i][2] +
                    ", Status: " + weightStatus[i]);
        }

        input.close();
    }
}