package strings.level2;

import java.util.Scanner;

public class StudentVotingRandom {
    public static int[] generateAges(int count) {
        int[] ages = new int[count];
        for (int i = 0; i < count; i++) {
            ages[i] = (int) (Math.random() * 90) + 10;
        }
        return ages;
    }

    public static String[][] checkVotingEligibility(int[] ages) {
        String[][] table = new String[ages.length][2];
        for (int i = 0; i < ages.length; i++) {
            table[i][0] = String.valueOf(ages[i]);
            if (ages[i] < 0) {
                table[i][1] = "false";
            } else {
                table[i][1] = String.valueOf(ages[i] >= 18);
            }
        }
        return table;
    }

    public static void displayTable(String[][] table) {
        System.out.println("Student\tAge\tCan Vote");
        for (int i = 0; i < table.length; i++) {
            System.out.println((i + 1) + "\t" + table[i][0] + "\t" + table[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int count = input.nextInt();

        int[] ages = generateAges(count);
        String[][] resultTable = checkVotingEligibility(ages);
        displayTable(resultTable);

        input.close();
    }
}