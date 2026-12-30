package methods.level1;

import java.util.Scanner;

public class NumberSignCheck {
    public static int checkNumberSign(int number) {
        if (number > 0) {
            return 1;
        } else if (number < 0) {
            return -1;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        int result = checkNumberSign(number);

        System.out.println("Result: " + result);

        input.close();
    }
}