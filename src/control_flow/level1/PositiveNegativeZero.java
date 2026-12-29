package control_flow.level1;
import java.util.Scanner;
public class PositiveNegativeZero
{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number: ");
        int x = input.nextInt();
        if (x < 1)
        {
            System.out.println("Negative");
        }
        else if (x > 1)
        {
            System.out.println("Positive");
        }
        else
        {
            System.out.println("Zero");
        }
        input.close();
    }
}