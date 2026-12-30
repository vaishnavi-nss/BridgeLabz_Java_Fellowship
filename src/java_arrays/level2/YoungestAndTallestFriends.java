package java_arrays.level2;
import java.util.Scanner;
public class YoungestAndTallestFriends
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[3];
        double[] heights = new double[3];
        for (int i = 0; i < names.length; i++)
        {
            System.out.print("Enter age of " + names[i] + ": ");
            int age = input.nextInt();
            System.out.print("Enter height of " + names[i] + ": ");
            double height = input.nextDouble();
            if (age < 0 || height <= 0)
            {
                System.out.println("Invalid input. Enter positive values.");
                i--;
                continue;
            }
            ages[i] = age;
            heights[i] = height;
        }
        int youngestIndex = 0;
        int tallestIndex = 0;
        for (int i = 1; i < names.length; i++)
        {
            if (ages[i] < ages[youngestIndex])
            {
                youngestIndex = i;
            }
            if (heights[i] > heights[tallestIndex])
            {
                tallestIndex = i;
            }
        }
        System.out.println("Youngest friend: " + names[youngestIndex] + " (Age: " + ages[youngestIndex] + ")");
        System.out.println("Tallest friend: " + names[tallestIndex] + " (Height: " + heights[tallestIndex] + ")");
        input.close();
    }
}