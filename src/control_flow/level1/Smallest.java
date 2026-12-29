package control_flow.level1;
import java.util.Scanner;
public class Smallest
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 3 numbers: ");
        int x= input.nextInt();
        int y= input.nextInt();
        int z= input.nextInt();
        boolean res = (x < y) && (x < z);
        System.out.println(res);
        input.close();
    }
}