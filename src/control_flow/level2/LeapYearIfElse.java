package control_flow.level2;

import java.util.Scanner;

// Class to check if a given year is a Leap Year using multiple if-else statements
public class LeapYearIfElse {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Fixed Gregorian calendar start year
        int gregorianStartYear = 1582;

        // Read the year from the user
        System.out.print("Enter a year (>= 1582): ");
        int year = input.nextInt();

        // Check if the year is valid in the Gregorian calendar
        if (year < gregorianStartYear) {
            System.out.println("Year must be 1582 or later (Gregorian calendar).");
        } else {
            // Multiple if-else conditions for Leap Year rules
            if (year % 400 == 0) {
                System.out.println(year + " is a Leap Year.");
            } else if (year % 100 == 0) {
                System.out.println(year + " is not a Leap Year.");
            } else if (year % 4 == 0) {
                System.out.println(year + " is a Leap Year.");
            } else {
                System.out.println(year + " is not a Leap Year.");
            }
        }

        // Close the Scanner object
        input.close();
    }
}