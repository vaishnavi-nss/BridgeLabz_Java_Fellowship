package programming_elements;
import java.util.Scanner;
public class DistanceTwo
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        double km;
        double kmPerMile = 1.6;
        System.out.print("Enter distance in km: ");
        km = sc.nextDouble();
        double miles = km / kmPerMile;
        System.out.println("The total miles is " + miles + " mile for the given " + km + " km");
        sc.close();
    }
}