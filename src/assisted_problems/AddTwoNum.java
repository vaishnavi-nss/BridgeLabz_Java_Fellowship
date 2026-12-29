package assisted_problems;
import java.util.Scanner;
public class AddTwoNum
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int y=sc.nextInt();
        System.out.println("Sum:" + (x+y));
        sc.close();
    }
}