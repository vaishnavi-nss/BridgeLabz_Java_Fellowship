package control_flow.level1;
import java.util.Scanner;
public class EmployeeBonus
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        double bonusPercent = 5.0;
        int minYearsRequired = 5;
        System.out.print("Enter employee salary: ");
        double salary = input.nextDouble();
        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();
        double bonusAmount = 0.0;
        if (yearsOfService > minYearsRequired)
        {
            bonusAmount = (salary * bonusPercent) / 100.0;
        }
        System.out.println("The bonus amount is " + bonusAmount);
        input.close();
    }
}