package control_flow.level1;
import java.util.Scanner;
public class RocketLaunch
{
    public static void main(String[] args)
    {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter number:");
        int num=input.nextInt();
        while(num>=1)
        {
            System.out.println(num);
            num--;
        }
        input.close();
    }
}