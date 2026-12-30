package java_arrays.level2;
import java.util.Scanner;
public class ZaraEmployeeBonus
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int totalEmployees = 10;
        double[] salaries = new double[totalEmployees];
        double[] yearsOfService = new double[totalEmployees];
        double[] newSalaries = new double[totalEmployees];
        double[] bonuses = new double[totalEmployees];
        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;
        for (int i = 0; i < totalEmployees; i++)
        {
            System.out.print("Enter salary for employee " + (i + 1) + ": ");
            double salary = input.nextDouble();
            System.out.print("Enter years of service for employee " + (i + 1) + ": ");
            double years = input.nextDouble();

            if (salary <= 0 || years < 0)
            {
                System.out.println("Invalid input. Salary must be positive and years non-negative. Enter again.");
                i--;
                continue;
            }
            salaries[i] = salary;
            yearsOfService[i] = years;
        }
        for (int i = 0; i < totalEmployees; i++)
        {
            double bonusPercent = (yearsOfService[i] > 5) ? 0.05 : 0.02;
            bonuses[i] = salaries[i] * bonusPercent;
            newSalaries[i] = salaries[i] + bonuses[i];
            totalBonus += bonuses[i];
            totalOldSalary += salaries[i];
            totalNewSalary += newSalaries[i];
        }
        System.out.println("Total Old Salary: " + totalOldSalary);
        System.out.println("Total Bonus Payout: " + totalBonus);
        System.out.println("Total New Salary: " + totalNewSalary);
        input.close();
    }
}