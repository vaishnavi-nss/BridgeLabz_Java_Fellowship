package programming_leveltwo;

import java.util.Scanner;

public class Weight {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double kgPerPound = 2.2;

        System.out.print("Enter weight in pounds: ");
        double weightInPounds = input.nextDouble();

        double weightInKg = weightInPounds / kgPerPound;

        System.out.println("The weight of the person in pound is " + weightInPounds +
                " and in kg is " + weightInKg);
        input.close();
    }
}