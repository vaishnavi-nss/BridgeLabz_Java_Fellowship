package control_flow.level2;
import java.util.Scanner;
// Class to find the greatest factor of a number beside itself
public class GreatestFactor {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer input for number
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Initialize greatestFactor variable to 1
        int greatestFactor = 1;

        // Loop backward from number - 1 down to 1
        for (int i = number - 1; i >= 1; i--) {
            // If i divides number evenly, it is the greatest factor beside itself
            if (number % i == 0) {
                greatestFactor = i;
                break;
            }
        }

        // Print the greatest factor
        System.out.println("The greatest factor of " + number + " beside itself is " + greatestFactor);

        // Close the Scanner object
        input.close();
    }
}