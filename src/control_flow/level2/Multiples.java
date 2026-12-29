package control_flow.level2;
import java.util.Scanner;
// Class to find all multiples of a given number below 100
public class Multiples {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer input for number
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Display heading
        System.out.println("Multiples of " + number + " below 100 are:");

        // Loop backward from 100 down to 1
        for (int i = 100; i >= 1; i--) {
            // Check if i is evenly divisible by number (making i a multiple of number)
            if (i % number == 0) {
                System.out.println(i);
                continue;
            }
        }

        // Close the Scanner object
        input.close();
    }
}