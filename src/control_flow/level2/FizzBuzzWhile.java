package control_flow.level2;
import java.util.Scanner;
// Class to print FizzBuzz sequence from 0 to a positive integer using a while loop
public class FizzBuzzWhile {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read the upper limit from the user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check if the input is a positive integer
        if (number > 0) {
            // Initialize loop counter at 0
            int counter = 0;

            // Iterate using while loop from 0 to number
            while (counter <= number) {
                if (counter % 3 == 0 && counter % 5 == 0) {
                    System.out.println("FizzBuzz");
                } else if (counter % 3 == 0) {
                    System.out.println("Fizz");
                } else if (counter % 5 == 0) {
                    System.out.println("Buzz");
                } else {
                    System.out.println(counter);
                }
                // Increment counter
                counter++;
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close the Scanner object
        input.close();
    }
}