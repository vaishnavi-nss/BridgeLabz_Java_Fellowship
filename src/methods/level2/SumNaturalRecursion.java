package methods.level2;

import java.util.Scanner;

public class SumNaturalRecursion {
    public static int findSumRecursive(int n) {
        if (n <= 1) {
            return n;
        }
        return n + findSumRecursive(n - 1);
    }

    public static int findSumFormula(int n) {
        return n * (n + 1) / 2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.err.println("Not a natural number.");
            input.close();
            System.exit(0);
        }

        int recursiveSum = findSumRecursive(n);
        int formulaSum = findSumFormula(n);

        System.out.println("Sum using recursion: " + recursiveSum);
        System.out.println("Sum using formula: " + formulaSum);
        System.out.println("Both results match: " + (recursiveSum == formulaSum));

        input.close();
    }
}