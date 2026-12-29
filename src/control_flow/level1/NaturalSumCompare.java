package control_flow.level1;
import java.util.Scanner;
public class NaturalSumCompare
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();
        if (number >= 1)
        {
            int formulaSum = number * (number + 1) / 2;
            int whileSum = 0;
            int counter = 1;
            while (counter <= number)
            {
                whileSum += counter;
                counter++;
            }
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using while loop: " + whileSum);
            System.out.println("Both results match: " + (formulaSum == whileSum));
        }
        else
        {
            System.out.println("The number " + number + " is not a natural number");
        }
        input.close();
    }
}