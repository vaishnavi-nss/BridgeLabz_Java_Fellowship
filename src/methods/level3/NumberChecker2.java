package methods.level3;

import java.util.Scanner;

public class NumberChecker2 {
    public static int countDigits(int number) {
        if (number == 0) {
            return 1;
        }
        int count = 0;
        int temp = Math.abs(number);
        while (temp > 0) {
            count++;
            temp /= 10;
        }
        return count;
    }

    public static int[] getDigits(int number) {
        int count = countDigits(number);
        int[] digits = new int[count];
        int temp = Math.abs(number);
        for (int i = count - 1; i >= 0; i--) {
            digits[i] = temp % 10;
            temp /= 10;
        }
        return digits;
    }

    public static int findSumOfDigits(int[] digits) {
        int sum = 0;
        for (int i = 0; i < digits.length; i++) {
            sum += digits[i];
        }
        return sum;
    }

    public static double findSumOfSquares(int[] digits) {
        double sum = 0.0;
        for (int i = 0; i < digits.length; i++) {
            sum += Math.pow(digits[i], 2);
        }
        return sum;
    }

    public static boolean isHarshadNumber(int number, int[] digits) {
        int sum = findSumOfDigits(digits);
        return sum != 0 && number % sum == 0;
    }

    public static int[][] findDigitFrequency(int[] digits) {
        int[] counts = new int[10];
        for (int i = 0; i < digits.length; i++) {
            counts[digits[i]]++;
        }

        int uniqueCount = 0;
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] > 0) {
                uniqueCount++;
            }
        }

        int[][] frequency = new int[uniqueCount][2];
        int index = 0;
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] > 0) {
                frequency[index][0] = i;
                frequency[index][1] = counts[i];
                index++;
            }
        }
        return frequency;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        int[] digits = getDigits(number);
        int[][] frequency = findDigitFrequency(digits);

        System.out.println("Sum of digits: " + findSumOfDigits(digits));
        System.out.println("Sum of squares of digits: " + findSumOfSquares(digits));
        System.out.println("Is Harshad Number: " + isHarshadNumber(number, digits));
        System.out.println("Digit Frequencies:");
        for (int i = 0; i < frequency.length; i++) {
            System.out.println("Digit " + frequency[i][0] + " -> " + frequency[i][1]);
        }

        input.close();
    }
}