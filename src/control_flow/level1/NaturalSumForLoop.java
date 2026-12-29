package control_flow.level1;
import java.util.Scanner;
public class NaturalSumForLoop
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();
        if (number >= 1)
        {
            int formulaSum = number * (number + 1) / 2;
            int forSum = 0;
            for (int i = 1; i <= number; i++)
            {
                forSum += i;
            }
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using for loop: " + forSum);
            System.out.println("Both results match: " + (formulaSum == forSum));
        }
        else
        {
            System.out.println("The number " + number + " is not a natural number");
        }
        input.close();
    }
}