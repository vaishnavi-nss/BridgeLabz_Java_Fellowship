package methods.level1;

import java.util.Scanner;

public class SumOfNaturalNumbers {
    public static int findSumOfNaturalNumbers(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int n = input.nextInt();

        int sum = findSumOfNaturalNumbers(n);

        System.out.println("The sum of first " + n + " natural numbers is " + sum);

        input.close();
    }
}