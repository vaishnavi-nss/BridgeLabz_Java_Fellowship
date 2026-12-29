package control_flow.level2;
import java.util.Scanner;
// Class to check if a given number is a prime number
public class PrimeNumber {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read the number to check
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Boolean flag to store prime status
        boolean isPrime = true;

        // Prime numbers are strictly greater than 1
        if (number <= 1) {
            isPrime = false;
        } else {
            // Loop from 2 to number - 1 to check for exact divisors
            for (int i = 2; i < number; i++) {
                // If divisible by any number other than 1 and itself, it is not prime
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        // Print the result
        if (isPrime) {
            System.out.println(number + " is a Prime Number.");
        } else {
            System.out.println(number + " is not a Prime Number.");
        }

        // Close the Scanner object
        input.close();
    }
}