package assisted_problems;
import java.util.Scanner;
public class powerCalc
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter power: ");
        double p=sc.nextDouble();
        System.out.print("Enter exponent: ");
        double e=sc.nextDouble();
        double pc=Math.pow(p,e);
        System.out.println("Result is" + " " + pc);
        sc.close();
    }
}