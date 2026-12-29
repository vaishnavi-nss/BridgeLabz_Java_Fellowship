package control_flow.level2;
import java.util.Scanner;
// Class to calculate BMI and determine weight status
public class BmiCalculator {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Fixed conversion factor from cm to meters
        double cmPerMeter = 100.0;

        // Read weight in kg and height in cm
        System.out.print("Enter weight (in kg): ");
        double weightInKg = input.nextDouble();

        System.out.print("Enter height (in cm): ");
        double heightInCm = input.nextDouble();

        // Convert height from cm to meters
        double heightInMeters = heightInCm / cmPerMeter;

        // Compute BMI using weight / (height * height)
        double bmi = weightInKg / (heightInMeters * heightInMeters);

        // Variable to store weight status
        String status;

        // Determine status based on the BMI table
        if (bmi <= 18.4) {
            status = "Underweight";
        } else if (bmi <= 24.9) {
            status = "Normal";
        } else if (bmi <= 39.9) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        // Display BMI and weight status
        System.out.println("BMI: " + bmi);
        System.out.println("Status: " + status);

        // Close the Scanner object
        input.close();
    }
}