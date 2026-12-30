package strings.level3;

import java.util.Scanner;

public class AnagramCheck {
    public static boolean areAnagrams(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }

        int[] freq1 = new int[256];
        int[] freq2 = new int[256];

        for (int i = 0; i < first.length(); i++) {
            freq1[first.charAt(i)]++;
            freq2[second.charAt(i)]++;
        }

        for (int i = 0; i < 256; i++) {
            if (freq1[i] != freq2[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first text: ");
        String first = input.nextLine();

        System.out.print("Enter second text: ");
        String second = input.nextLine();

        System.out.println("Are Anagrams: " + areAnagrams(first, second));

        input.close();
    }
}