package strings.level1;

import java.util.Scanner;

public class StringToCharArray {
    public static char[] getCharacters(String text) {
        char[] chars = new char[text.length()];
        for (int i = 0; i < text.length(); i++) {
            chars[i] = text.charAt(i);
        }
        return chars;
    }

    public static boolean compareCharArrays(char[] first, char[] second) {
        if (first.length != second.length) {
            return false;
        }
        for (int i = 0; i < first.length; i++) {
            if (first[i] != second[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = input.next();

        char[] customChars = getCharacters(text);
        char[] builtInChars = text.toCharArray();
        boolean areEqual = compareCharArrays(customChars, builtInChars);

        System.out.println("Characters match: " + areEqual);

        input.close();
    }
}