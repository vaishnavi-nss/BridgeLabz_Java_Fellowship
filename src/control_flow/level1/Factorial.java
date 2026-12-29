package control_flow.level1;
import java.util.Scanner;
public class Factorial
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();
        if (number >= 1) {
            long factorial = 1;
            int counter = 1;
            while (counter <= number)
            {
                factorial *= counter;
                counter++;
            }
            System.out.println("Factorial of " + number + " is " + factorial);
        }
        else
        {
            System.out.println("The number " + number + " is not a positive integer");
        }
        input.close();
    }
}