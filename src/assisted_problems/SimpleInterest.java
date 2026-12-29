package assisted_problems;
import java.util.Scanner;
public class SimpleInterest
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter principle: ");
        int p=sc.nextInt();
        System.out.print("Enter time: ");
        int t=sc.nextInt();
        System.out.print("Enter rate: ");
        int r=sc.nextInt();
        int si=(p*t*r)/100;
        System.out.println("Simple Interest is" + " " + si);
        sc.close();
    }
}