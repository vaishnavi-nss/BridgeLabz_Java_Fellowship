package programming_elements;
import java.util.Scanner;
public class Triangle
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        double cmPerInch = 2.54;
        System.out.print("Enter base of triangle (in inches): ");
        double base = input.nextDouble();
        System.out.print("Enter height of triangle (in inches): ");
        double height = input.nextDouble();
        double areaInSqInches = 0.5 * base * height;
        double areaInSqCm = areaInSqInches * cmPerInch * cmPerInch;
        System.out.println("The Area of the triangle in sq in is " + areaInSqInches + " and sq cm is " + areaInSqCm);
        input.close();
    }
}