package strings.level2;

import java.util.Scanner;

public class TrimStringCustom {
    public static int[] findTrimBounds(String text) {
        int start = 0;
        int end = text.length() - 1;

        while (start <= end && text.charAt(start) == ' ') {
            start++;
        }
        while (end >= start && text.charAt(end) == ' ') {
            end--;
        }
        return new int[]{start, end + 1};
    }

    public static String createSubstring(String text, int start, int end) {
        String result = "";
        for (int i = start; i < end; i++) {
            result += text.charAt(i);
        }
        return result;
    }

    public static boolean compareUsingCharAt(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }
        for (int i = 0; i < first.length(); i++) {
            if (first.charAt(i) != second.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter text with leading/trailing spaces: ");
        String text = input.nextLine();

        int[] bounds = findTrimBounds(text);
        String customTrimmed = createSubstring(text, bounds[0], bounds[1]);
        String builtInTrimmed = text.trim();
        boolean areEqual = compareUsingCharAt(customTrimmed, builtInTrimmed);

        System.out.println("Custom trimmed: '" + customTrimmed + "'");
        System.out.println("Built-in trimmed: '" + builtInTrimmed + "'");
        System.out.println("Both results match: " + areEqual);

        input.close();
    }
}