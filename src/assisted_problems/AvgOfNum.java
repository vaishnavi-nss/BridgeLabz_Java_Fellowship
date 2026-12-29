package assisted_problems;
import java.util.Scanner;
public class AvgOfNum
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number1: ");
        int x=sc.nextInt();
        System.out.print("Enter number2: ");
        int y=sc.nextInt();
        System.out.print("Enter number3: ");
        int z=sc.nextInt();
        int average=(x+y+z)/3;
        System.out.println("Average of numbers is" + average);
        sc.close();
    }
}