package programming_leveltwo;
import java.util.Scanner;
public class Park {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double totalDistanceInMeters = 5000.0;

        System.out.print("Enter side1 (in meters): ");
        double side1 = input.nextDouble();

        System.out.print("Enter side2 (in meters): ");
        double side2 = input.nextDouble();

        System.out.print("Enter side3 (in meters): ");
        double side3 = input.nextDouble();

        double perimeter = side1 + side2 + side3;
        double rounds = totalDistanceInMeters / perimeter;

        System.out.println("The total number of rounds the athlete will run is " +
                rounds + " to complete 5 km");
        input.close();
    }
}