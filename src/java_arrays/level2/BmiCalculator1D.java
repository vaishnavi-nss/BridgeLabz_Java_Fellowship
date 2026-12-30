package java_arrays.level2;
import java.util.Scanner;
public class BmiCalculator1D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.err.println("Invalid number of persons.");
            input.close();
            System.exit(0);
        }

        double[] weights = new double[number];
        double[] heights = new double[number];
        double[] bmis = new double[number];
        String[] statuses = new String[number];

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

            weights[i] = weight;
            heights[i] = height;
        }

        for (int i = 0; i < number; i++) {
            bmis[i] = weights[i] / (heights[i] * heights[i]);
            if (bmis[i] <= 18.4) {
                statuses[i] = "Underweight";
            } else if (bmis[i] <= 24.9) {
                statuses[i] = "Normal";
            } else if (bmis[i] <= 39.9) {
                statuses[i] = "Overweight";
            } else {
                statuses[i] = "Obese";
            }
        }

        for (int i = 0; i < number; i++) {
            System.out.println("Person " + (i + 1) + " - Height: " + heights[i] +
                    " m, Weight: " + weights[i] + " kg, BMI: " + bmis[i] +
                    ", Status: " + statuses[i]);
        }

        input.close();
    }
}