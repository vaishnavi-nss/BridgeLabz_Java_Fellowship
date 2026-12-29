package control_flow.level1;
import java.util.Scanner;
public class NaturalNum
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number: ");
        int x = input.nextInt();
        int sum=0;
        if (x>=1)
        {
            sum=x*(x+1)/2;
            System.out.println("The sum of " + x + " natural numbers is " + sum);
        }
        else
        {
            System.out.println("The number" + x + "is not a natural number");
        }
        input.close();
    }
}