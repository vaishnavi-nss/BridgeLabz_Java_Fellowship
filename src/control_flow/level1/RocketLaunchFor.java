package control_flow.level1;
import java.util.Scanner;
public class RocketLaunchFor
{
    public static void main(String[] args)
    {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter number:");
        int num=input.nextInt();
        for(int i=num;i>=1;i--)
        {
            System.out.println(i);
        }
        input.close();
    }
}