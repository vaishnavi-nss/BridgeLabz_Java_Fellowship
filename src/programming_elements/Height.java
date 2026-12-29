package programming_elements;
import java.util.Scanner;
public class Height
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        double cmPerInch = 2.54;
        int inchesPerFoot = 12;
        System.out.print("Enter your height in cm: ");
        double heightInCm = sc.nextDouble();
        double totalInches = heightInCm / cmPerInch;
        int feet = (int) (totalInches / inchesPerFoot);
        double inches = totalInches % inchesPerFoot;
        System.out.println("Your Height in cm is " + heightInCm + " while in feet is " + feet + " and inches is " + inches);
        sc.close();
    }
}