package programming_elements;
import java.util.Scanner;
public class FeetYardMile
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        double feetPerYard = 3;
        double yardsPerMile = 1760;
        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();
        double distanceInYards = distanceInFeet / feetPerYard;
        double distanceInMiles = distanceInYards / yardsPerMile;
        System.out.println("The distance in yards is " + distanceInYards + " while the distance in miles is " + distanceInMiles);
        input.close();
    }
}