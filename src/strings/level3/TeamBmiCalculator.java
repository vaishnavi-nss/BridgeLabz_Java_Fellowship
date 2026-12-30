package strings.level3;

import java.util.Scanner;

public class TeamBmiCalculator {
    public static String[] calculateBmiAndStatus(double weightKg, double heightCm) {
        double heightMeters = heightCm / 100.0;
        double bmi = weightKg / (heightMeters * heightMeters);
        String status;
        if (bmi <= 18.4) {
            status = "Underweight";
        } else if (bmi <= 24.9) {
            status = "Normal";
        } else if (bmi <= 39.9) {
            status = "Overweight";
        } else {
            status = "Obese";
        }
        return new String[]{
                String.format("%.2f", heightCm),
                String.format("%.2f", weightKg),
                String.format("%.2f", bmi),
                status
        };
    }

    public static String[][] processTeamBmi(double[][] weightHeight) {
        String[][] results = new String[weightHeight.length][4];
        for (int i = 0; i < weightHeight.length; i++) {
            results[i] = calculateBmiAndStatus(weightHeight[i][0], weightHeight[i][1]);
        }
        return results;
    }

    public static void displayTable(String[][] results) {
        System.out.println("Person\tHeight(cm)\tWeight(kg)\tBMI\t\tStatus");
        for (int i = 0; i < results.length; i++) {
            System.out.println((i + 1) + "\t" + results[i][0] + "\t\t" +
                    results[i][1] + "\t\t" + results[i][2] + "\t\t" + results[i][3]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[][] weightHeight = new double[10][2];

        for (int i = 0; i < weightHeight.length; i++) {
            System.out.print("Enter weight (kg) for person " + (i + 1) + ": ");
            weightHeight[i][0] = input.nextDouble();
            System.out.print("Enter height (cm) for person " + (i + 1) + ": ");
            weightHeight[i][1] = input.nextDouble();
        }

        String[][] results = processTeamBmi(weightHeight);
        displayTable(results);

        input.close();
    }
}