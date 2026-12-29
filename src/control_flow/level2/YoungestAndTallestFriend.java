package control_flow.level2;
import java.util.Scanner;
// Class to find the youngest and tallest among Amar, Akbar, and Anthony
public class YoungestAndTallestFriend {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read age and height for Amar
        System.out.print("Enter Amar's age: ");
        int amarAge = input.nextInt();
        System.out.print("Enter Amar's height: ");
        double amarHeight = input.nextDouble();

        // Read age and height for Akbar
        System.out.print("Enter Akbar's age: ");
        int akbarAge = input.nextInt();
        System.out.print("Enter Akbar's height: ");
        double akbarHeight = input.nextDouble();

        // Read age and height for Anthony
        System.out.print("Enter Anthony's age: ");
        int anthonyAge = input.nextInt();
        System.out.print("Enter Anthony's height: ");
        double anthonyHeight = input.nextDouble();

        // Find the youngest friend (smallest age)
        String youngestFriend;
        int youngestAge;
        if (amarAge <= akbarAge && amarAge <= anthonyAge) {
            youngestFriend = "Amar";
            youngestAge = amarAge;
        } else if (akbarAge <= amarAge && akbarAge <= anthonyAge) {
            youngestFriend = "Akbar";
            youngestAge = akbarAge;
        } else {
            youngestFriend = "Anthony";
            youngestAge = anthonyAge;
        }

        // Find the tallest friend (largest height)
        String tallestFriend;
        double tallestHeight;
        if (amarHeight >= akbarHeight && amarHeight >= anthonyHeight) {
            tallestFriend = "Amar";
            tallestHeight = amarHeight;
        } else if (akbarHeight >= amarHeight && akbarHeight >= anthonyHeight) {
            tallestFriend = "Akbar";
            tallestHeight = akbarHeight;
        } else {
            tallestFriend = "Anthony";
            tallestHeight = anthonyHeight;
        }

        // Display the youngest and tallest friend
        System.out.println("Youngest friend is " + youngestFriend + " with age " + youngestAge);
        System.out.println("Tallest friend is " + tallestFriend + " with height " + tallestHeight);

        // Close the Scanner object
        input.close();
    }
}