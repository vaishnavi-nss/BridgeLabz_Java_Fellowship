package methods.level2;

import java.util.Scanner;

public class TeamBmiCalculator {
    public static void calculateBMI(double[][] data) {
        for (int i = 0; i < data.length; i++) {
            double weight = data[i][0];
            double heightInMeters = data[i][1] / 100.0;
            data[i][2] = weight / (heightInMeters * heightInMeters);
        }
    }

    public static String[] getBMIStatus(double[][] data) {
        String[] statuses = new String[data.length];
        for (int i = 0; i < data.length; i++) {
            double bmi = data[i][2];
            if (bmi <= 18.4) {
                statuses[i] = "Underweight";
            } else if (bmi <= 24.9) {
                statuses[i] = "Normal";
            } else if (bmi <= 39.9) {
                statuses[i] = "Overweight";
            } else {
                statuses[i] = "Obese";
            }
        }
        return statuses;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[][] personData = new double[10][3];

        for (int i = 0; i < personData.length; i++) {
            System.out.print("Enter weight (kg) for person " + (i + 1) + ": ");
            personData[i][0] = input.nextDouble();
            System.out.print("Enter height (cm) for person " + (i + 1) + ": ");
            personData[i][1] = input.nextDouble();
        }

        calculateBMI(personData);
        String[] statuses = getBMIStatus(personData);

        for (int i = 0; i < personData.length; i++) {
            System.out.println("Person " + (i + 1) + " - Weight: " + personData[i][0] +
                    " kg, Height: " + personData[i][1] + " cm, BMI: " + personData[i][2] +
                    ", Status: " + statuses[i]);
        }

        input.close();
    }
}