package methods.level1;

import java.util.Scanner;

public class TriangularParkRounds {
    public static double calculateRounds(double side1, double side2, double side3, double totalDistanceInMeters) {
        double perimeter = side1 + side2 + side3;
        return totalDistanceInMeters / perimeter;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double totalDistanceInMeters = 5000.0;

        System.out.print("Enter side1 (in meters): ");
        double side1 = input.nextDouble();

        System.out.print("Enter side2 (in meters): ");
        double side2 = input.nextDouble();

        System.out.print("Enter side3 (in meters): ");
        double side3 = input.nextDouble();

        double rounds = calculateRounds(side1, side2, side3, totalDistanceInMeters);

        System.out.println("The total number of rounds the athlete must complete for a 5 km run is " + rounds);

        input.close();
    }
}