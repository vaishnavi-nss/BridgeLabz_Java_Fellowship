package strings.level2;

import java.util.Scanner;

public class ShortestAndLongestWord {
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

    public static String[] customSplit(String text) {
        int length = findLength(text);
        int spaceCount = 0;
        for (int i = 0; i < length; i++) {
            if (text.charAt(i) == ' ') {
                spaceCount++;
            }
        }

        int wordCount = spaceCount + 1;
        String[] words = new String[wordCount];
        int start = 0;
        int wordIndex = 0;

        for (int i = 0; i <= length; i++) {
            if (i == length || text.charAt(i) == ' ') {
                String word = "";
                for (int j = start; j < i; j++) {
                    word += text.charAt(j);
                }
                words[wordIndex] = word;
                wordIndex++;
                start = i + 1;
            }
        }
        return words;
    }

    public static String[][] getWordsAndLengths(String[] words) {
        String[][] result = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }
        return result;
    }

    public static int[] findShortestAndLongestIndexes(String[][] wordsTable) {
        int shortestIndex = 0;
        int longestIndex = 0;
        int shortestLen = Integer.parseInt(wordsTable[0][1]);
        int longestLen = Integer.parseInt(wordsTable[0][1]);

        for (int i = 1; i < wordsTable.length; i++) {
            int len = Integer.parseInt(wordsTable[i][1]);
            if (len < shortestLen) {
                shortestLen = len;
                shortestIndex = i;
            }
            if (len > longestLen) {
                longestLen = len;
                longestIndex = i;
            }
        }
        return new int[]{shortestIndex, longestIndex};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a line of text: ");
        String text = input.nextLine();

        String[] words = customSplit(text);
        String[][] wordsTable = getWordsAndLengths(words);
        int[] indexes = findShortestAndLongestIndexes(wordsTable);

        System.out.println("Shortest word: " + wordsTable[indexes[0]][0] + " (Length: " + wordsTable[indexes[0]][1] + ")");
        System.out.println("Longest word: " + wordsTable[indexes[1]][0] + " (Length: " + wordsTable[indexes[1]][1] + ")");

        input.close();
    }
}