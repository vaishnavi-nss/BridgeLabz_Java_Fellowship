package programming_elements;
import java.util.Scanner;
public class Square
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int numberOfSides = 4;
        System.out.print("Enter perimeter of the square: ");
        double perimeter = input.nextDouble();
        double side = perimeter / numberOfSides;
        System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter);
        input.close();
    }
}