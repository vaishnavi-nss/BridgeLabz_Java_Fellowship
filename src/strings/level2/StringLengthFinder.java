package strings.level2;

import java.util.Scanner;

public class StringLengthFinder {
    public static int findLength(String text) {
        int count = 0;
        while (true) {
            try {
                text.charAt(count);
                count++;
            } catch (StringIndexOutOfBoundsException e) {
                break;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = input.next();

        int customLength = findLength(text);
        int builtInLength = text.length();

        System.out.println("Length without length(): " + customLength);
        System.out.println("Length using length(): " + builtInLength);

        input.close();
    }
}