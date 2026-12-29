package programming_leveltwo;

import java.util.Scanner;

public class Travel
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter traveler name: ");
        String name = input.nextLine();

        System.out.print("Enter starting city: ");
        String fromCity = input.nextLine();

        System.out.print("Enter via city: ");
        String viaCity = input.nextLine();

        System.out.print("Enter destination city: ");
        String toCity = input.nextLine();

        System.out.print("Enter distance from " + fromCity + " to " + viaCity + " (in miles): ");
        double distanceFromToVia = input.nextDouble();

        System.out.print("Enter time taken from " + fromCity + " to " + viaCity + " (hours): ");
        int hoursFromToVia = input.nextInt();

        System.out.print("Enter time taken from " + fromCity + " to " + viaCity + " (minutes): ");
        int minsFromToVia = input.nextInt();

        System.out.print("Enter distance from " + viaCity + " to " + toCity + " (in miles): ");
        double distanceViaToFinalCity = input.nextDouble();

        System.out.print("Enter time taken from " + viaCity + " to " + toCity + " (hours): ");
        int hoursViaToFinalCity = input.nextInt();

        System.out.print("Enter time taken from " + viaCity + " to " + toCity + " (minutes): ");
        int minsViaToFinalCity = input.nextInt();

        int timeFromToVia = hoursFromToVia * 60 + minsFromToVia;
        int timeViaToFinalCity = hoursViaToFinalCity * 60 + minsViaToFinalCity;

        double totalDistance = distanceFromToVia + distanceViaToFinalCity;
        int totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.println("The Total Distance travelled by " + name + " from " +
                fromCity + " to " + toCity + " via " + viaCity +
                " is " + totalDistance + " miles and the Total Time taken is " +
                totalTime + " minutes");
        input.close();
    }
}