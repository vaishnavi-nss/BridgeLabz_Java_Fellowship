package control_flow.level2;
import java.util.Scanner;
// Class to compute the power of a number using a for loop
public class PowerOfNumber {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read base number and exponent power
        System.out.print("Enter the base number: ");
        int number = input.nextInt();

        System.out.print("Enter the power: ");
        int power = input.nextInt();

        // Initialize result variable to 1
        long result = 1;

        // Multiply result by number, power times
        for (int i = 1; i <= power; i++) {
            result = result * number;
        }

        // Print the final result
        System.out.println(number + " raised to the power " + power + " is " + result);

        // Close the Scanner object
        input.close();
    }
}