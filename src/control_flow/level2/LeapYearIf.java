package control_flow.level2;
import java.util.Scanner;
public class LeapYearIf
{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int gregorianStartYear = 1582;
        System.out.print("Enter a year (>= 1582): ");
        int year = input.nextInt();
        if (year >= gregorianStartYear && ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))) {
            System.out.println(year + " is a Leap Year.");
        } else {
            System.out.println(year + " is not a Leap Year.");
        }
        input.close();
    }
}