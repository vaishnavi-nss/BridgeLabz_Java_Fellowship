package control_flow.level2;
import java.util.Scanner;
// Class to find and display all factors of a given number
public class FactorsOfNumber {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer input for number
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Display heading
        System.out.println("Factors of " + number + " are:");

        // Loop from 1 up to number - 1
        for (int i = 1; i < number; i++) {
            // Check if i divides number evenly
            if (number % i == 0) {
                System.out.println(i);
            }
        }

        // Close the Scanner object
        input.close();
    }
}